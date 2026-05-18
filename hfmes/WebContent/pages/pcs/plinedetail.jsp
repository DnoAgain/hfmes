<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<table width="98%">
    <tr><td width="100%">
          <div id="stationDiv">
            
             <table id="stationTable" class="table  table-striped">
                <tr><td>图上标号</td>
                    <td>名称</td>
                    <td>托盘号</td>
                    <td>产品编号</td>
                    <td>进站时间</td>
                    <td>登录人</td>
                    
                  </tr>
             </table>
          </div>
        </td>
       
    </tr>    
    
</table>
<script>
  function refreshStationsTable(list){
	  //$("#stationTable").append();
	  for(i=0;i<list.length;i++){
			
			var stcode=list[i].code;
			var pcode=list[i].platformCode;
			var sn=getProductSnDisplay(list[i].productSn);
			var staffName=list[i].staffName;
			var enterTime=list[i].enterTimeView;
			if(list[i].platformCode>0 && list[i].fullIndication){
				
				var s="<tr><td>"+list[i].macAddr+"</td><td><label id='t"+stcode+"'>"+list[i].wkNamecn+"</label>"+
				"<td><label id='platform"+stcode+"'>"+getPlatformDisplay(pcode)+"</label>" +
				"</td><td><label id='sn"+stcode+"'>"+getProductSnDisplay(list[i].productSn)+"</label>"+
				
				"</td><td><label id='enter"+stcode+"'>"+list[i].enterTimeView+"</label>"+
				"</td><td><label id='staff"+stcode+"'>"+list[i].staffCode+"<label></td></tr>";
				$("#stationTable").append(s);
			}
			if(list[i].platformCode<=0){
				var s="<tr><td>"+list[i].macAddr+"</td><td><label id='t"+stcode+"'>"+list[i].wkNamecn+"</label></td><td>"+
				getPlatformDisplay(list[i].platformCode)+"</td><td>"+
				"</td><td>"+
				"</td><td>"+"</td></tr>";
				$("#stationTable").append(s);
			}
			
			
		}
  }
  
  function getProductSnDisplay(sn){
	  if(sn==null)return "";
	  if(sn=='undefined'){
		  return "";
	  }
	  return  sn;
  }
  function getPlatformDisplay(platformCode){
	 if(platformCode==0)return "";
	  return platformCode;
	 
  }
  function getQcDisplay(qcStatus){
	  if(qcStatus==0){
		  return "";
	  }
	  if(qcStatus==1){
		  return "正在测试";
	  }
	  if(qcStatus==2){
		  return "测试合格";
	  }
	  if(qcStatus==3){
		  return "测试不合格";
	  }
	  if(qcStatus==4){
		  return "测试故障";
	  }
  }
 
</script>
