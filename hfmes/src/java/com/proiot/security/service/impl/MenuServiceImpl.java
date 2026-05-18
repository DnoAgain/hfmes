package com.proiot.security.service.impl;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;






import com.alibaba.fastjson.JSON;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.security.dao.MenuDao;
import com.proiot.security.domain.Depart;
import com.proiot.security.domain.Menu;
import com.proiot.security.service.MenuService;
import com.proiot.util.constants.Exceptions;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MenuServiceImpl implements MenuService{
	@Autowired
	private MenuDao dao;
	@Autowired
	private SysRoleMenuServiceImpl sysRoleMenuService;

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Menu  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	

	
	
	public Menu getById(int id){
		return dao.get(id);
	}

		
	public Result updateMenu(Menu menu){
		
		
		String nameCn= menu.getNameCn();
		String nameEn= menu.getNameEn();
		String updateBy= menu.getUpdateBy();
		String code= menu.getCode();
		String murl=menu.getMurl();
		String screenid= menu.getScreenid();
		int seqindex= menu.getSeqindex();
		System.out.println("service update menu code="+code);
		Menu menu1=dao.findByCode(menu.getCode());
		if(menu1!=null && menu1.getId()!=menu.getId()){
			/***重复菜单代码，无法增加**/
			return new Result(Exceptions.CodeExists);
		}
		if(menu1==null){
			/***按照编码找不到，再按ID找**/
			menu1=dao.getById(menu.getId());
			
			if(menu1!=null && !menu1.getCode().equalsIgnoreCase(menu.getCode())){
				System.out.println("menu case 1111 service update menu old code="+menu1.getCode()+",new code="+menu.getCode()); 
				sysRoleMenuService.updateMenuCode(menu1.getCode(), menu.getCode());
			}
			if(menu1==null){
				/**新增**/
				dao.update(menu);	
			}else{
				   /**修改，包含菜单编码**/
				   menu1.setNameCn(nameCn);
				   menu1.setNameEn(nameEn);
				   menu1.setCode(code);
				   menu1.setUpdateBy(updateBy);
				   menu1.setMurl(murl);
				   menu1.setSeqindex(seqindex);
				   menu1.setScreenid(screenid);
				   dao.update(menu1);
				   sysRoleMenuService.updateMenuNamesByCode(nameCn, nameEn, menu1.getCode());
			}
			
		}else{
			/***编码找到下，进行修改**/
			   menu1.setNameCn(nameCn);
			   menu1.setNameEn(nameEn);
			   menu1.setCode(code);
			   menu1.setUpdateBy(updateBy);
			   menu1.setMurl(murl);
			   menu1.setSeqindex(seqindex);
			   menu1.setScreenid(screenid);
			   dao.update(menu1);
			   sysRoleMenuService.updateMenuNamesByCode(nameCn, nameEn, menu1.getCode());
		}
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMenu(Menu menu){
		
		
		if(dao.getByPropertyEq("code",menu.getCode())!=null){
			Result result = new Result(Exceptions.CodeExists);
			//result.setResultCode(Exceptions.CodeExists);
			
			return result;
		}
		dao.add(menu);
		Menu parentNode= findByCode(menu.getParentCode());
		parentNode.setHaschild(true);
		dao.update(parentNode);
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMenu(int id){
	
		
		Menu menu = dao.get(id);
		String parentCode= menu.getParentCode();
		List nodeList= getNodeChildren(menu.getCode());
        if(nodeList.size()>0){
			return new Result(Exceptions.HaveChild);
		}
        
        sysRoleMenuService.dropSysRoleMenuByMenu(menu.getCode());
		dao.delete(menu);
		
		 
		
		nodeList= getNodeChildren(parentCode);
		Menu parentNode= findByCode(parentCode);
		if(nodeList.size()==0){
			parentNode.setHaschild(false);
			parentNode.setUpdateDatetime(new Date());
			dao.update(parentNode);
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public List getNodeChildren(String parentCode){
		List list=dao.getNodeChildren(parentCode);
		
		return list;
	}
	
	public List getNodeChildren(String parentCode, String roleCode){
		List list=dao.getNodeChildren(parentCode,roleCode);
		
		return list;
	}
	/***取得菜单树，如果是checked，表示当前角色选中该菜单功能**/
	public Menu GetMenuFulltree(String roleCode) {
		Menu rootNode= findByCode("ROOT");
		rootNode.setOpen(true);
		rootNode= getSubMenu(rootNode,roleCode);
		return rootNode;

   	}
    
    private Menu getSubMenu(Menu menu, String roleCode){
    	if(!menu.getHaschild())return menu;
    	@SuppressWarnings("unchecked")
    	//List<Menu> childrens= getNodeChildren(menu.getCode());
    	List<Menu> childrens= getNodeChildren(menu.getCode(),roleCode);
        for(Menu subMenu:childrens){
   			subMenu= getSubMenu(subMenu,roleCode);   			
   			subMenu.setOpen(true);
   			//if(checkMenuInRole(subMenu.getCode(),roleCode)>0)subMenu.setChecked(true);
   		}
        menu.setChildren(childrens);
        return menu;
    }
    
    private int checkMenuInRole(String menuCode,String roleCode){
    	return dao.getMatchCount(menuCode,roleCode);
    }
    
    
    
}
