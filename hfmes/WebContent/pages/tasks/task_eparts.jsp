

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
$(function ()
		{ 
	
	        $(".ems-popover-operation").popover({title: '你可以进行下面的操作',
				 animation:false,
				 placement:'bottom',
				 trigger:'hover',
				 html:true,
				 delay: { show: 500, hide: 500 },
				 content: "<button type='button' class='btn btn-success btn-small'><span  class='glyphicon glyphicon-plus  badge badge-success' > 1 </span></button> &nbsp;&nbsp;<button type='button' class='btn btn-warning'><span  class='glyphicon glyphicon-minus  badge badge-warning' > 1</span></button>"
				 });
			/*$("#device1").popover(
					{title: '你可以进行下面的操作',
					 animation:false,
					 placement:'bottom',
					 trigger:'hover',
					 html:true,
					 delay: { show: 500, hide: 500 },
					 content: "<button type='button' class='btn btn-success btn-small'><span  class='glyphicon glyphicon-plus' > 增加 </span></button> &nbsp;&nbsp;<button type='button' class='btn btn-warning'><span  class='glyphicon glyphicon-minus' > 减少</span></button>"
					 }
					
					);
			*/
		
		});
</script>

 <div class="container-fluid  ">
  <div class='row'>
	 <div class="accordion" id="accordion-102">
	    <div class="accordion-group">  
	                  <div class="accordion-heading">
							 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-102" href="#search--eparts-according">查询</a>
						</div>
						
						<p  class='ems-line-blue'></p>
		                <div id="search--eparts-according" class="accordion-body in collapse">	
		                  <form class='form-inline'>			 
			          <div class='row  col-sm-10'>
			            
					        <div class="col-sm-3">
						       <div class="input-group">		 
									
								      <span class="input-group-text ems-input-label">配件分类</span>
								      <select  class="form-control">
							                  <option   value=''>请选择</option>
											  <option   selected="selected">机械</option>
											  <option>电动</option>
											  <option>气动</option>
							           </select> 
							     </div>  
						    </div> 
						     <div class="col-sm-3">
						       <div class="input-group">
								      <span class="input-group-text ems-input-label">配件编号</span>
								      <input type="text" class="form-control" placeholder=""  autocomplete="on" value='AC001'>
							     </div>  
							   </div> 
		     				 <div class="col-sm-3">
						       <div class="input-group">
								      <span class="input-group-text ems-input-label">配件名称</span>
								      <input type="text" class="form-control" placeholder=""  autocomplete="on" value=''>
							     </div>  
						    </div> 
		    
							     <div class="col-sm-3">
							             
									      <button type="button" class="btn btn-success  form-control"><span  class='glyphicon glyphicon-search' > 查询</span></button>
								    
							    </div> 
							  
	                 </div>
	              </form> 
	      </div> 
	 </div>
 </div>
 </div>
  <div class='row'>
    
       <p  class='ems-line-blue'></p>
  </div>
  <div class="row "> 
    <div class='col-sm-12 table-responsive"'>
   <table class='table   table-striped table-bordered table-hover'>
     <thead>
     <tr >
          <th  > <input type="checkbox"  class='ems-icheck'> </th>  
	     <th  >部件编号</th>
	     <th  >型号</th>
	     <th  >部件名称</th>	
	     <th >数量</th>  
	     <th >制造企业</th>    
     </tr>
     </thead>
     <tr>
       <td  > <input type="checkbox"  class='ems-icheck'> </td>   
       <td> AC001         
       </td>
       <td> 485-CAN
       </td>
       <td> 多功能通信模块
       </td>
       <td><a href="#" id="device1"  rel="popover" class='ems-popover-operation' ><span >3</span></a></td>
        <td> 西门子（上海)
       </td>
     </tr>
     <tr>
       <td  > <input type="checkbox"  class='ems-icheck'> </td>   
       <td> AC002         
       </td>
       <td> Mo-14-03c</span></a>
       </td>
       <td> 触摸屏面板
       </td>
       <td><a href="#" id="device2"  rel="popover" class='ems-popover-operation' ><span >1</span></a></td>
       <td> 西门子（上海)
       </td>
     </tr>
     
     <tr>
       <td  > <input type="checkbox"  class='ems-icheck'> </td>   
       <td> AC003         
       </td>
       <td> 512MBSD
       </td>
       <td> 可插拔数据卡
       </td>
       <td><a href="#" id="device3"  rel="popover" class='ems-popover-operation' ><span >2</span></a></td>
       <td> 西门子（上海)
       </td>
     </tr>
   </table>
   </div>
  </div> 
   
    
   <p class='ems-inner-line'> &nbsp;</p> 
    <p  class='ems-line-blue'></p>
   <div>
      
                
                 <button type="button" class="btn btn-success">
                    <i class="glyphicon glyphicon-plus"></i>
                    <span>添加配件</span>
                </button>
               
                <button type="button" class="btn btn-danger delete">
                    <i class="glyphicon glyphicon-trash"></i>
                    <span>删除配件</span>
                </button>
   </div>
   

       
 </div>
 

 
 
		   
  <p class='ems-inner-line'> &nbsp;</p> 
		
		
   <script>


$('.ems-icheck').iCheck({
    checkboxClass: 'icheckbox_minimal-red',
    radioClass: 'iradio_flat-red',
    increaseArea: '20%'
  });
/*$(document).ready(function(){
	$('#servieLevelSpan').grumble(
			{
				text: 'Ohh, blue...', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 2000
			}
		);
});*/
$('#screenHelpBtn').click(function(e){
	
	$('#servieLevelSpan').grumble(
			{
				text: '服务级别根据接到客服到客户现场时间间隔为准', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 3000
			}
		);
	$('#taskTypeSpan').grumble(
			{
				text: '任务类型有故障，定期保养，巡检，安装调试类', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 3000
			}
		);
	
}); 
</script>    

    
   
<!-- -测试代码开始，可以删除 -->
 
<!-- -测试代码结束，可以删除 -->
		