<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
  <script type="text/javascript" >
		 $(close).click(function(){			
			history.go(0);
		 }) ;
 </script>   
 <%@include file="/common/bootstrapinit.jsp"%>
<div class="modal-dialog">
		    <div class="modal-content">
		      <div class="modal-header">
		        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
		        <h4 class="modal-title" id="myModalLabel">客服服务单-CS20140628001   简要概述</h4>
		      </div>
		      <div class="modal-body">
		      <table class='table  table-striped  table-hover'>
		         
		         <tr> 
		            <td>客户名称
		            </td>
		            <td>福建能源建设公司
		            </td>
		         </tr>
		          <tr> 
		            <td>服务级别
		            </td>
		            <td>4小时
		            </td>
		         </tr>
		          <tr> 
		            <td>服务类型
		            </td>
		            <td>故障处理
		            </td>
		         </tr>
		         
		         <tr> 
		            <td>故障地点
		            </td>
		            <td>矿山二号走廊琅邪段
		            </td>
		         </tr>
		         <tr> 
		            <td>故障发生时间
		            </td>
		            <td>2014年6月22日 15:00
		            </td>
		         </tr>
		         <tr> 
		            <td>预约服务时间
		            </td>
		            <td>2014年6月22日 20:00-23:00
		            </td>
		         </tr>
		         <tr> 
		            <td>预约工程师
		            </td>
		            <td>程东 （手机：15880278286）
		            </td>
		         </tr>
		         
		         <tr> 
		            <td>服务方式
		            </td>
		            <td>上门（现场）服务
		            </td>
		         </tr>
		         
		         
		      </table>
		      
		      <textarea class="form-control " rows="3" > 1号段皮带电机无法启动，释放皮带上的石灰石后，依然无法启动。需要在1天内紧急处理。</textarea>
			   
		    
		      </div>
		      <div class="modal-footer">
		        <button id='close' type="button" class="btn btn-default" data-dismiss="modal"> 关闭</button>		       
		      </div>
		    </div><!-- /.modal-content -->
		  </div><!-- /.modal-dialog -->