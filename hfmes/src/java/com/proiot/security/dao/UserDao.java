package com.proiot.security.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.Menu;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.util.security.EncryptUtil;
import com.proiot.utils.spring.PaginationSupport;

@Repository
public class UserDao extends BaseDao<User> {

	/*
	 * @Autowired private JdbcTemplate jdbcTemplate;
	 */

	/*
	 * @Autowired private HibernateTemplate hibernateTemplate;
	 */

	public int getMatchCount(String userCode, String password) {
		String sqlStr = "  select  count(*) FROM User "
				+ " WHERE userCode =?0 and password=?1 ";
		Long count = (Long) super
				.find(sqlStr, new String[] { userCode, password })
				.listIterator().next();
		return count.intValue();

	}

	public User getById(int id) {
		return get(id);
	}

	public User findUserByUserCode(final String userCode) {

		// return getByCode(userCode);
		return getByPropertyEq("userCode", userCode);
	}
	
	public boolean  checkUserCodeDuplicated(String userCode, int userId) {

		String sqlStr = "  select  userId FROM User "
				+ " WHERE userCode =?0 ";
		Integer count = (Integer) super
				.find(sqlStr, new String[] { userCode })
				.listIterator().next();
		if(count.intValue()!=userId){
			return true;
		}else{
			return false;
		}
	}

	public void updateUser(User user) {
		super.update(user);
	}

	public void udpatePassword(String plainPassword, String userCode) {
		String sqlStr = "update User  "
				+ " set  password =?0  where userCode=?1 ";
		
		System.out.println("update password="+sqlStr+":"+plainPassword+";"+userCode);
		super.updatePropertyQuery(sqlStr,
				EncryptUtil.encryptPassword(plainPassword), userCode);

	}

	public PaginationSupport findLikeCombindToPage(String userCode,
			String userNameCn, String userNameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(User.class);

		if (!StringUtils.isBlank(userCode)) {
			criteria.add(Restrictions.ilike("userCode", userCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(userNameCn)) {
			criteria.add(Restrictions.ilike("userNameCN", userNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(userNameEn)) {
			criteria.add(Restrictions.ilike("userNameEN", userNameEn,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}

	public List findAllDataList(String userCode, String userNameCn,
			String userNameEn, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(User.class);

		if (!StringUtils.isBlank(userCode)) {
			criteria.add(Restrictions.ilike("userCode", userCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(userNameCn)) {
			criteria.add(Restrictions.ilike("userNameCN", userNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(userNameEn)) {
			criteria.add(Restrictions.ilike("userNameEN", userNameEn,
					MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria, orderProperty,
				orderDirect);
		return list;
	}

	public List findUserFunctions(String userCode) {

		String query = "select code,name_cn ,murl ,parent_code, haschild ,screenid "
				+ " from sys_menu where parent_code='ROOT' and code in "
				+ "(select menu_code from sys_role_menu where role_code in "
				+ "(select role_code from sys_user_role where user_code='"
				+ userCode + "')) order  by seqindex ";

		List list = super.ExecuteLocalQuery(query);
		ArrayList<Menu> mlist = new ArrayList<Menu>();
		for (int i = 0; i < list.size(); i++) {
			Menu m = new Menu();

			Object[] object = (Object[]) list.get(i);

			String code = (String) (object[0]);
			String nameCn = (String) (object[1]);
			String murl = (String) (object[2]);
			String parentCode = (String) (object[3]);
			Boolean haschild = (Boolean) (object[4]);
			String screenid = (String) (object[5]);
			m.setCode(code);
			m.setNameCn(nameCn);
			if (haschild)
				m.setHaschild(true);
			m.setMurl(murl);
			m.setParentCode(parentCode);
			m.setScreenid(screenid);
			if(m.getHaschild()){
				m.setChildren(getSubMenus(code, userCode));
			}

			mlist.add(m);
		}

		return mlist;

	}

	private List<Menu> getSubMenus(String parentCode, String userCode) {
		String query = "select code,name_cn ,murl ,parent_code, haschild ,screenid "
				+ " from sys_menu where parent_code='"+parentCode+"' and code in "
				+ "(select menu_code from sys_role_menu where role_code in "
				+ "(select role_code from sys_user_role where user_code='"
				+ userCode + "')) order  by seqindex ";

		List list = super.ExecuteLocalQuery(query);
		ArrayList<Menu> mlist = new ArrayList<Menu>();
		for (int i = 0; i < list.size(); i++) {
			Menu m = new Menu();

			Object[] object = (Object[]) list.get(i);

			String code = (String) (object[0]);
			String nameCn = (String) (object[1]);
			String murl = (String) (object[2]);
			String parentCode1 = (String) (object[3]);
			Boolean haschild = (Boolean) (object[4]);
			String screenid = (String) (object[5]);
			m.setCode(code);
			m.setNameCn(nameCn);
			if (haschild)
				m.setHaschild(true);
			m.setMurl(murl);
			m.setParentCode(parentCode1);
			m.setScreenid(screenid);

			mlist.add(m);
		}

		return mlist;

	}

	public List findUserBottomFunctions(String userCode) {
		String query = "select code,name_cn ,murl ,parent_code, haschild ,screenid "
				+ " from sys_menu where parent_code !='ROOT' and code in "
				+ "(select menu_code from sys_role_menu where role_code in "
				+ "(select role_code from sys_user_role where user_code='"
				+ userCode + "')) order  by seqindex ";

		List list = super.ExecuteLocalQuery(query);
		ArrayList<String > fs =new ArrayList<String>();
		
		ArrayList<Menu> mlist = new ArrayList<Menu>();
		for (int i = 0; i < list.size(); i++) {
			Object[] object = (Object[]) list.get(i);
			/*Menu m = new Menu();

			String code = (String) (object[0]);
			String nameCn = (String) (object[1]);
			String murl = (String) (object[2]);
			String parentCode = (String) (object[3]);
			Boolean haschild = (Boolean) (object[4]);
			String screenid = (String) (object[5]);
			m.setCode(code);
			m.setNameCn(nameCn);
			
			m.setMurl(murl);
			m.setParentCode(parentCode);
			m.setScreenid(screenid);
			

			mlist.add(m);
			
			*/
			fs.add((String) (object[2]));
		}

		return fs;
	}

}
