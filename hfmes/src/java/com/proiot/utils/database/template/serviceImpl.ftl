package ${moduleBase}.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import ${moduleBase}.dao.${className}Dao;
import ${moduleBase}.domain.${className};
import ${moduleBase}.service.${className}Service;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ${className}ServiceImpl implements ${className}Service{
	@Autowired
	private ${className}Dao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ${className}  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ${className} getById(int id){
		return dao.get(id);
	}

		
	public Result update${className}(${className} ${entityName}){
		dao.update(${entityName});
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result add${className}(${className} ${entityName}){
		if(dao.getByPropertyEq("code",${entityName}.getCode())!=null){
			Result result = new Result();
			result.setResultCode("${entityName}.exists");
			return result;
		}
		dao.add(${entityName});
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result delete${className}(int id){
		${className} ${entityName} = dao.get(id);
		dao.delete(${entityName});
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
	
	public Result validateUpdate(${className} ${entityName}) {
		${className} searchObj=dao.getByPropertyEq("code", ${entityName}.getCode());
		if(searchObj!=null && searchObj.getId()!=${entityName}.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
