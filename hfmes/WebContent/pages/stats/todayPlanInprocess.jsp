<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

    
    <!-- icheck  -->

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  

<!-- jqgrid -->

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/plugins/jqgrid/css/ui.jqgrid.css" />


<link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css">  

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 

 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 <style type="text/css" media="screen">
    th.ui-th-column div{
        white-space:normal !important;
        height:auto !important;
        padding:0px;
    }
    .ui-jqgrid tr.jqgrow td {
      white-space: normal !important;
      height:auto !important;
      vertical-align:text-top;
      padding-top:2px;
 }
 </style>
<script type="text/javascript">
$(function(){
	getSummary();
	setInterval("getMonitor()",60000); //120秒刷新一次
});

function getMonitor(){
	reloadDataGrid();
}
function getSummary(){
	var  formdata = new FormData(); 
	  
	  var actionUrl= "<%=request.getContextPath()%>/demo/getCurrentMonthPlan.tv";
    jQuery.ajax( {  
		type:"POST",
      url : actionUrl,  
      data : formdata , /*formdata,*/  
      user : "json",  
      cache : false,  
      processData : false,
      contentType : false,  
      error : function() {  				              
          
      },  
      success : function(data) {
      	mp=JSON.parse(data);
      	//Message.showWarning(mp.year+"-"+mp.month+","+mp.planQty+","+mp.actualQty);
      	//$("#summaryDiv").html("&nbsp;&nbsp;&nbsp;&nbsp;本月计划产量(台):  "+   mp.planQty+ " &nbsp; &nbsp;&nbsp;&nbsp;已完成(台)："+mp.actualQty);
      	$("#monthPlanQtyId").html("&nbsp;&nbsp;&nbsp;&nbsp;本月计划产量(台):  "+   mp.planQty);
      	
      	$("#monthQctualQtyId").html( " &nbsp; &nbsp;&nbsp;&nbsp;已完成(台)："+mp.actualQty);
      	
      	$("#commpletePercentId").text("完成比例:"+(mp.actualQty/mp.planQty*100).toFixed(2)+"%");
      }  
  });  
}
</script>
</head>

<body >
  <!-- 顶部条 -->
 <%@include file="/common/topbarForTV.jsp"%>  
          
           
                 <div >
                     <div  >
						  <div class="col-xs-12">
						             <table id="grid-table"  ></table>
						  </div>
						  <div class="col-sm-12">
						     <div class="ems_summary row" id='summaryDiv'>
						       <div class='col-sm-2' id='monthPlanQtyId'>
						         
						       </div>
						       <div class='col-sm-2' id='monthQctualQtyId'>
						       </div>
						        <div class='col-sm-2' >
						           <label  id='commpletePercentId'></label>
						       </div>
						  </div>
				      </div>
				 </div>     		
		     </div>
		     
		     
 <script type="text/javascript">
           var $path_base = "";
           var dataTableList= $("#grid-table");
			jQuery(function($) {
				var grid_selector = "#grid-table";
				
			
				jQuery(grid_selector).jqGrid({
					url :"<%=request.getContextPath()%>/demo/todayPlanInProcessData.tv",
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:[ 
					          '计划单号',
					          '客户',					        
					          '开始安装',
					          '安装结束',
					          '状态',
					          '工厂编码',
					          '生产线编码',
					          '计划数量',
					          '完成数量',
					          '完成比例',
					          '正在加工',
					          '计划开始时间',
					          '计划结束时间'
					          ],
					colModel:[
						
						{name:'code',index:'code', width:60, height:60,sorttype:"int", sortable:false, editable: false,edittype:'text'},
						{name:'customerCn',index:'customerCn', width:90, height:60, sortable:false,editable: false,edittype:'text'},
						{name:'actualStartTime',index:'actualStartTime',width:60, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'actualEndTime',index:'actualEndTime',hidden:true,width:60, height:60,sortable:false, editable:false,edittype:'text'},
						{name:'status',index:'status',width:60, height:60, editable:false,edittype:'text',sortable:false,formatter:dispalyStatus},
						{name:'factoryCode',index:'factoryCode',hidden:true,width:60, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'productlineCode',index:'productlineCode',hidden:true, width:60, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'planQty',index:'planQty',width:40, height:60, editable:false,sortable:false,edittype:'text'},
						{name:'completeQty',index:'completeQty',width:40, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'id',index:'id',width:50, height:60, sortable:false,sortable:false,editable:false,edittype:'text',formatter:completePercent},
						{name:'workingQty',index:'workingQty',width:40, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'planStartTime',index:'planStartTime',hidden:true,width:90, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'planEndTime',index:'planEndTime',hidden:true,width:90, height:60, sortable:false,editable:false,edittype:'text'},
					], 
			
					viewrecords : true,
					rowNum:10,
					rowList:[10,20,30],
					//pager : pager_selector,					
					//pgbuttons:false,
					altRows: true,
					//toppager: true,
					
					multiselect: false,
					//multikey: "ctrlKey", /***需要ctrl键按下，选择才有效***/
			        multiboxonly: true,
			
					loadComplete : function() {
						var table = this;
						
					},
					
			        cellsubmit:"remote",
					caption: "正在加工的计划单列表",		
			
					 autowidth: true,
					 jsonReader : {
						 root: "items",
					     page: "currentPageNo",
					     total: "totalPages",
					     records: "totalCount",
					     repeatitems: true,
					     cell: "cell",
					     id: "id"			    
					   }
				});
			    /***返回celldata***，准备提交**/
				function getData() {
				    var data;
				    var paramName = 'xxx' ;// 这里设置你的变量名
				    var paramValue = 'xvalue'; // 你的变量值
				    data[paramName] = paramValue;
				    return data;
				}
				  
				  
            
				function aceSwitch( cellvalue, options, cell ) {
					setTimeout(function(){
						$(cell) .find('input[type=checkbox]')
								.wrap('<label class="inline" />')
							.addClass('ace ace-switch ace-switch-5')
							.after('<span class="lbl"></span>');
					}, 0);
				}
				
				function pickDate( cellvalue, options, cell ) {
				
				}
			
			 
				
				
				
			
			
			
				function styleCheckbox(table) {
				/**
					$(table).find('input:checkbox').addClass('ace')
					.wrap('<label />')
					.after('<span class="lbl align-top" />')
			
			
					$('.ui-jqgrid-labels th[id*="_cb"]:first-child')
					.find('input.cbox[type=checkbox]').addClass('ace')
					.wrap('<label />').after('<span class="lbl align-top" />');
				*/
				}
				
			
				//unlike navButtons icons, action icons in rows seem to be hard-coded
				//you can change them like this in here if you want
				
				
				//replace icons with FontAwesome icons like above
				
			
				function enableTooltips(table) {
					$('.navtable .ui-pg-button').tooltip({container:'body'});
					$(table).find('.ui-pg-div').tooltip({container:'body'});
				}
			
				//var selr = jQuery(grid_selector).jqGrid('getGridParam','selrow');
				
				 
				
				
				
				
				function  loadSelectedRowData (selectedRowId) { // (9) 接受选中行的id为参数  
				    var params = {  
				        "contact.id" : selectedRowId  
				    };  
				    var actionUrl = "viewContact.action";  
				    // 从Server读取对应ID的JSON数据  
				    $.ajax( {  
				        url : actionUrl,  
				        data : params,  
				        dataType : "json",  
				        cache : false,  
				        error : function(textStatus, errorThrown) {  
				            Message.showWarning("系统ajax交互错误: " + textStatus);  
				        },  
				        success : function(data, textStatus) {  
				            // 如果读取结果成功，则将信息载入到对话框中                   
				            var rowData = data.contact;  
				            var consoleDlg = $("#consoleDlg");  
				            consoleDlg.find("#selectId").val(rowData.id);  
				            consoleDlg.find("#lastName").val(rowData.lastName);  
				            consoleDlg.find("#firstName").val(rowData.firstName);  
				            consoleDlg.find("#certificateNo").val(rowData.certificateNo);  
				            consoleDlg.find("#email").val(rowData.email);  
				            consoleDlg.find("#telNo").val(rowData.telNo);  
				            consoleDlg.find("#address").val(rowData.address);  
				            consoleDlg.find("#idCardNo").val(rowData.idCardNo);  
				            consoleDlg.find("#nationality").val(rowData.nationality);  
				              
				            // 根据新载入的数据将表格中的对应数据行一并刷新一下  
				            var dataRow = {  
				                    id : rowData.id,  
				                    lastName : rowData.lastName,  
				                    firstName : rowData.firstName,  
				                    email : rowData.email,  
				                    telNo : rowData.telNo  
				                };  
				              
				            $("#gridTable").jqGrid("setRowData", data.contact.id, dataRow);  
				                  
				            // 打开对话框  
				            consoleDlg.dialog("open");  
				        }  
				    });  
				}; 
				/***end loaddata***/
			});
		</script>
		
			<script  type="text/javascript">
			jQuery(function($){		
		$.widget("ui.dialog", $.extend({}, $.ui.dialog.prototype, {
				_title: function(title) {
					var $title = this.options.title || '&nbsp;'
					if( ("title_html" in this.options) && this.options.title_html == true )
						title.html($title);
					else title.text($title);
				}
			}));	
		$( "#id-btn-dialog1" ).on('click', function(e) {
			e.preventDefault();
	
			 var dialog = $( "#edit_productPlan_dialog" ).removeClass('hide').dialog({
				modal: true,
				title: "编辑",
				title_html: true,
				maxHeight: 800,maxWidth:1200,minHeight:800,minWidth:1000,
				buttons: [ 
					
					/*{
						text: "<spring:message code='Button.Close'/>",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							$("#edit_user_dialog"  ).dialog( "close" ); 
						} 
					}*/
				]
			}); 
          <%--  $( "#edit_user_dialog" ).load('<%=request.getContextPath()%>/security/userEdit.ef',{id:5}, function(){
				 
			 }); --%>
           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
		   //$('.ui-dialog-titlebar').addClass('ems-edit-dailog-titlebar');	
		  });
		});
		
		 var currentRowNum =10;//=$("#grid-table").jqGrid('getGridParam','rowNum');
	     var currentSortname;//=$("#grid-table").jqGrid('getGridParam','sortname');
		 var currentSortorder;//= $("#grid-table").jqGrid('getGridParam','sortorder');
		 var currentCurpagenum=0 ;//$("#grid-table").jqGrid('getGridParam','page');  
	     function reloadDataGrid(){	    	 
	    	 startIndex=(currentCurpagenum-1)*currentRowNum;				
	    	 dataTableList.jqGrid('setGridParam', { postData: {
					orderProperty:"code",
	      	    	orderAsc	: "ASC",
	          	    startIndex:0,
	          	    rowsPerPage:30	          	 
	       	     }});   
	    	 dataTableList.jqGrid("setGridParam", {
	     		url : "<%=request.getContextPath()%>/stats/todayPlanInProcessData.ef",
	   			datatype : "json",
	   			search : true,
	   			mtype : "post"
	   		     }).trigger("reloadGrid");
		    	 return false; 
     	  
     	  
	     }
		 
		   
			
		function dispalyStatus(cellvalue, options, rowObject){
			var temp="";
			//return  cellvalue;
			switch(cellvalue){
			case 0:
				temp="<div>新建</div>";
				break;
			case 1:
				temp="<div>已下发</div>";
				break;
			case 2:
				temp= "<div>开始生产</div>";
				break;
			case 3:
				temp="<div>已完成</div>";
				break;
			case 4:
				temp="<div>已终止</div>";
				break;
			case 5:
				temp="<div>已暂停生产</div>";
				break;
			default:
					break;
				
			}
			return temp;
		}	
		
        function completePercent(cellvalue, options, rowObject){  
        	if(rowObject.planQty==0){
        		return "<div>\\</div>"
        	}else {
        		return "<div>"+(rowObject.completeQty/rowObject.planQty*100).toFixed(2)+"%</div>"
        	}
        }
		
		 
			

		</script>
		
</body>
</html>