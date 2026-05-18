package com.proiot.qc.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcRecordDao;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.service.QcRecordService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcRecordServiceImpl implements QcRecordService{
	@Autowired
	private QcRecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcRecord  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcRecord getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcRecord(QcRecord qcRecord){
		dao.update(qcRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcRecord(QcRecord qcRecord){
		/*if(dao.getByPropertyEq("code",qcRecord.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qcRecord.exists");
			return result;
		}*/
		dao.add(qcRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcRecord(int id){
		QcRecord qcRecord = dao.get(id);
		dao.delete(qcRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage2(String sn, String wbs, String testType, String startDate, String endDate, String result,int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage2(sn,wbs, testType,startDate,endDate,result,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(QcRecord qcRecord) {
		QcRecord searchObj=dao.getByPropertyEq("code", qcRecord.getCode());
		if(searchObj!=null && searchObj.getId()!=qcRecord.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
   
	public QcRecord getByProductSN(String productSn, int testType) {
		String sql= "select * from qc_record where product_id='"+productSn+"' and station_code in (";
		switch(testType) {
		case QcRecord.Mohe:
			sql= sql +"'W61','W62','W63','W64','W65','W66','W67','W68')";
			break;
		case  QcRecord.JixieTexing :
			 sql= sql +" 'W35','W36','W37')";
			 break;
		case QcRecord.NaiYa:
			 sql=sql+"'90')";
			 break;
		
		case QcRecord.Zhongjian:
			sql=sql+"'W26','W27')";
			break;
		}
		sql =sql +" order by create_datetime desc limit 1";
	    List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}

	public QcRecord getBySNAndStationCode(String sn, String stationCode) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code  ='"+stationCode+"'";
		
		sql =sql +" order by create_datetime desc limit 1";
	    List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}

	public QcRecord getJixieCheck(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('15','65','115')  order by id desc limit 1";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}
	public int getFirstJixieCheck(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('15','65','115')  order by id desc limit 2";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if (list.isEmpty()) {
			System.err.println("There is no Jixie data");
			return 0;
		} else {
			if(list.size()>1) {
		    	 return  2;
		    }else {
		    	 return  1;
		    }
		}
	    
	}
	
	public QcRecord getHejian(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('41','42')  order by id desc limit 1";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}
	public int getFirstHejian(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('41','42')  order by id desc limit 2";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if (list.isEmpty()) {
			System.err.println("There is no Hejian data");
			return 0;
		}else {
			if(list.size()>1) {
		    	 return  2;
		    }else {
		    	 return  1;
		    }
		}
	    
	}
	
	public QcRecord getNaiya(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('90')  order by id desc limit 1";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}
	public int getFirstNaiya(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('90')  order by id desc limit 2";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if (list.isEmpty()) {
			System.err.println("There is no Naiya data");
			return 0;
		} else {
			if(list.size()>1) {
		    	 return 2;
		    }else {
		    	 return 1;
		    }
		}
	    
	}
	
	public QcRecord getSangongwei(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('34','35','84','85')  order by id desc limit 1";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
	    if(list.size()>0) {
	    	 return  (QcRecord)list.get(0);
	    }else {
	    	 return null;
	    }
	}
	public int getFirstSangongwei(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('34','35','84','85')  order by id desc limit 2";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if (list.isEmpty()) {
			System.err.println("There is no Sangongwei data");
			return 0;
		} else {
			if(list.size()>1) {
		    	 return  2;
		    }else {
		    	 return  1;
		    }
		}
	    
	}
	
	public int getFirstMohe(String sn) {
		String sql= "select * from qc_record where product_id='"+sn+"' and station_code   in ('11','12','13','14','111')  order by id desc limit 2";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if (list.isEmpty()) {
			System.err.println("There is no Mohe data");
			return 0;
		} else {
			if(list.size()>1) {
		    	 return  2;
		    }else {
		    	 return  1;
		    }
		}
	    
	}
	
	public List<QcRecord>  findByProductId(String productId) {
		return dao.findByProductId(productId);
	}
	//2024-1-25 获取自动检测设备的测试人以及结果
	public List<QcRecord>  findQcTestorAndResultByProductId(String productId) {
		String sql= "select * from qc_record where result = 1 and product_id='"+productId+"' ";
		List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
		if(list.size()>0) {
	    	 return  list;
	    }else {
	    	 return null;
	    }
	}
	
	//2024-12-13 下线检查是否有检测不合格产品
		public List<QcRecord>  findokMOHEqc(String productId) {
			String sql= "select * from qc_record where result = 1 and product_id='"+productId+"' and station_code in ('ST4','ST5','ST6')  order by id desc limit 1";
			List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
			if(list.size()>0) {
		    	 return  list;
		    }else {
		    	 return null;
		    }
		}
		
	
			
			public List<QcRecord>  findnoqc(String productId,String qcitem) {
				String sql= "select * from qc_record where result = 1 and product_id='"+productId+"' and station_code = '"+qcitem+"' order by id desc limit 1";
				List list= dao.ExecuteLocalQuery(sql, QcRecord.class);
				if(list.size()>0) {
			    	 return  list;
			    }else {
			    	 return null;
			    }
			}
	
	
//	public List<QcRecord> findDQSRunTestByProperty(String pruductId,String str1,String str2,String str3,String str4){
//    	return dao.findDQSRunTestByProperty(pruductId,str1,str2,str3,str4);
//	}
//	public List<QcRecord> findDQSMechanicalTestByProperty(String pruductId, String str1, String str2) {
//		return dao.findDQSMechanicalTestByProperty(pruductId, str1, str2);
//	}
//	public List<QcRecord> findDQCMechanicalTestByProperty(String pruductId, String str1) {
//		return dao.findDQCMechanicalTestByProperty(pruductId, str1);
//	}
//	public List<QcRecord> findDQCBreakerMechanicalByProperty(String pruductId, String str1) {
//		return dao.findDQCBreakerMechanicalByProperty(pruductId, str1);
//	}
//	public List<QcRecord> findDSCThreeStationTest(String pruductId,String str1,String str2,String str3,String str4){
//    	return dao.findDSCThreeStationTest(pruductId,str1,str2,str3,str4);
//	}
//	public List<QcRecord> findDQCBreakerStationTestByProperty(String pruductId, String str1) {
//		return dao.findDQCBreakerStationTestByProperty(pruductId, str1);
//	}//
//	public List<QcRecord> findHeliumTestByProperty(String pruductId,String str1,String str2){
//    	return dao.findHeliumTestByProperty(pruductId,str1,str2);
//	}
//	public List<QcRecord> findWithstandTestByProperty(String pruductId,String str1,String str2){
//    	return dao.findWithstandTestByProperty(pruductId,str1,str2);
//	}
	
}
