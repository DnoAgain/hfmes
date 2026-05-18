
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
 

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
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
 select.form-control {
    height: auto !important;
}
 </style>
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 
 $(document).ready(function(){
   $(':checkbox').icheck({
     checkboxClass: 'icheckbox_minimal',
     radioClass: 'iradio_minimal',
     increaseArea: '20%' // optional
   });
 });
 
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#product_menu_group').addClass('open');
	 $('#product_menu_group').addClass('active');
 	 $('#productplanlist_menu').addClass('active');
 }); 
 
 var fullscreen=false
 function setFullScreen(){
	 
	 if(fullscreen){
		 fullscreen=false;
		 $("#screenchoice").text("隐藏菜单栏");
		 $("#sidebar").removeClass("hide");
		 $("#mainContentDiv").css({"margin-left":"190px"});
	 }else{
		 fullscreen=true;
		 $("#screenchoice").text("显示菜单栏");
		 $("#sidebar").addClass("hide");
		 $("#mainContentDiv").css({"margin-left":"0px"});
		 
	 }
	
	 
 } 
$(function(){
	 
	 fullscreen=true;
	 $("#screenchoice").text("显示菜单栏");
	 $("#sidebar").addClass("hide");
	 $("#mainContentDiv").css({"margin-left":"0px"});
 });
 </script>
</head>
<div id="planDetailListDialog" class="hide" >
 
    <IFRAME  ID="planDetailListWindow" Name="departUserFrame"   width="100%"  height="600px">
                             </IFRAME>
  </div>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 
 <div class="container-fluid nopadding" id="main-container">
     <script type="text/javascript">
				try{ace.settings.check('main-container' , 'fixed')}catch(e){}
	</script>
	<div class="container-fluid nopadding">
	     <a class="menu-toggler" id="menu-toggler" href="#">
					<span class="menu-text"></span>
		</a>
		  <!-- 左边菜单 -->
		  <%@include file="/common/leftMenu.jsp"%>  
		  <div class="container-fluid nopadding" id="mainContentDiv">
		        <!-- 步骤 -->
		          <%@include file="productPlanListHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		             <!-- <div class="page-header">
							<h1>
								生产管理
								<small>
									<i class="icon-double-angle-right"></i>
									生产计划
								</small>
							</h1>
						</div> -->
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						        <%@include file="productPlanSearch.jsp"%> 
						    </div>
						    <div class="col-xs-12">
						           <!-- -开始填写页面 -->
						             <table id="grid-table"></table>

								    <div id="grid-pager" ></div>
								   
						           <!-- 填写页面结束 -->
						    </div>
						  
						</div>
						
						  <div id='test'>
						                <div id='dialoglist'>
						                          <form id='exportForm'>                                                
                                               
                                                   <input type='hidden' name='productPlanCode' id='productPlanCode_1' >
                                                   <input type='hidden' name='productPlanNameEn' id='productPlanNameEn_1'>
                                                   <input type='hidden' name='productPlanNameCn' id='productPlanNameCn_1'> 
                                                   <input type='hidden' name='rowsPerPage' id='rowsPerPage_1'>
                                                   <input type='hidden' name='startIndex' id='startIndex_1'>
                                                   <input type='hidden' name='orderProperty' id='orderProperty_1'>
                                                   <input type='hidden' name='orderAsc' id='orderAsc_1'>                                                                                                     
                                                   <%-- <button   id="exportAllDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.all.excel'/></button>
                                                   <button   id="exportCuurentPageDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.current.excel'/></button>
                                                   <button   id="exportAllDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.all.PDF'/></button>
                                                   <button   id="exportCuurentPageDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.current.PDF'/></button>
                                                   --%>
                                                    <button   id="uploadFromExcelFile" class="btn btn-purple btn-sm"><spring:message code='import.from.excel'/></button>
                                                    <button   id='getBomBtn' class="btn btn-purple btn-sm">重新获取BOM</button>
                                                 </form> 
						                          
                                                 <div   id="upload_dialog"  class="hide" >
                                                       <!-- <form id=‘uploadform' method="post"  enctype="multipart/form-data">-->
                                                          <!--  <input   type="file" id='uploadfile' name="file"  />-->                                                           
                                                          <!--  <input type='submit' id='uploadFileBtn' value='上传'  class='btn btn-purple btn-sm' /> -->
                                                          <span class="btn btn-success">
                                                              <i class="glyphicon glyphicon-plus"></i>
                                                                  <span><spring:message code='add.file.btn'/></span>
                                                               <input type="file" id='nextAddFiles' name="file"  multiple="multiple"  class='ems-fileinput-button' >
                                                           </span>                                                           
                                                           <button id='uploadFileBtn'   class='btn btn-primary' ><i class="glyphicon glyphicon-upload"></i><spring:message code="upload.title"/></button>
                                                           <div>
                                                           <span><spring:message code='files.toupload'/> </span>
                                                           <select class="form-control" id="selectedFileList" multiple>																																
															</select>
                                                           </div>
                                                           <div>
                                                           <span><spring:message code='files.uploaded'/> </span>
                                                             <select class="form-control" id="uploadedFileList" multiple>																																
															</select>
															<span><spring:message code='files.uploadFailed'/> </span>
                                                             <select class="form-control" id="uploadFailedFileList" multiple>																																
															</select>
                                                           </div>
                                                           
                                                      <!-- </form>-->
                                                  </div>
                                                <div id="edit_productPlan_dialog" class="hide" >
										        </div><!-- #edit dialog-message -->
										        
										         
										         <div id="edit_productPlanDetailRing_dialog" class="hide" >
										        </div><!-- #edit dialog-message -->
										         <div id="delete_productPlan_dialog" class="hide  " >
										               <div class="space-6"></div>
                                                       <div class='form-group has-warning'>
                                                            <span >&nbsp;&nbsp;<spring:message code='msg.confirm.delete'/></span>
                                                       </div>
                                                       <div class="space-4"><input type='hidden' id='id_to_delete'/></div>

                                                        
													    <div    style='text-align:center'>
													       
														    <button type="button"   class=" btn btn-sm btn-primary" id="delete_confirm_btn">
																		<spring:message code="Button.confirmed"/>
																		<i class="icon-ok "></i>
															</button>		
			                                                  &nbsp;&nbsp;&nbsp;&nbsp;
														     
														     <button type="reset" class="btn btn-sm" id="delete_cancel_btn">
																		<spring:message code='Button.cancel'/>															
																		<i class="icon-undo"></i>
															</button>
													      </div>
												     									
													
										        </div>
										        
										       
										        <!-- #edit dialog-message -->
                                                
                                              
                                         </div>   
						    </div>
		       </div>
		  </div>
	</div>
 </div>
 
 
 <script type="text/javascript">
           var $path_base = "";
           /****计划单Grid table ***/
           var dataTableList= $("#grid-table");
           /****点击明细，计划单状态　***/
           var planToExpandStatus="";
			jQuery(function($) {
				var grid_selector = "#grid-table";
				var pager_selector = "#grid-pager";
			
				jQuery(grid_selector).jqGrid({
					url :"<%=request.getContextPath()%>/product/ajaxSearchProductPlanList2.ef",
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:[ '操作',
					          '计划单号',	
					          '客户订单',
					          '产品明细',
					          '断路器',
					          '开始安装',
					          '安装结束',
					          '状态',
					          '工厂编码',
					          '生产线编码',
					          '气箱计划数量(台)',
					          '气箱完成数量(台)',
					          '断路器计划数(台)',
					          '断路器完成数(台)',
					          '环网柜计划数(台)',
					          '环网柜完成数(台)',
					          '完成比例(%)',
					          '正在加工(台)',
					          '计划开始时间',
					          '计划结束时间'
					          ],
					colModel:[
						{name:'id',index:'id', hidden:false, width:80, height:60,key:false,editable:false,formatter:quickLink,align: 'center'},
						{name:'code',index:'code', width:200, height:60,sorttype:"int", editable: false,edittype:'text',align: 'center'},
						{name:'customerOrder',index:'customerOrder', width:200, height:60,sorttype:"int", editable: false,edittype:'text',align: 'center'},
						{name:'id',index:'id',width:50, height:60, editable:false,edittype:'text',formatter:planDetailSwitchGearLink,align: 'center'},
						{name:'id',index:'id',width:50, height:60, editable:false,edittype:'text',formatter:planDetailBreakerLink,align: 'center'},
						{name:'actualStartTime',index:'actualStartTime',width:150, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'actualEndTime',index:'actualEndTime',width:150, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'status',index:'status',width:80, height:60, editable:false,edittype:'text',formatter:displayStatus,align: 'center'},
						{name:'factoryCode',index:'factoryCode',hidden:true,width:60, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'productlineCode',index:'productlineCode',hidden:true, width:60, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'planQty',index:'planQty',width:70, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'completeQty',index:'completeQty',width:70, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'breakerQty',index:'breakerQty',width:70, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'breakerCompleteQty',index:'breakerCompleteQty',width:70, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'routerQty',index:'breakerQty',width:240, height:60, hidden:true,editable:false,edittype:'text',align: 'center'},
						{name:'routerCompleteQty',index:'breakerCompleteQty',width:240, height:60, hidden:true,editable:false,edittype:'text',align: 'center'},
						{name:'id',index:'id',width:100, height:80, sortable:false,editable:false,edittype:'text',formatter:completePercent,align: 'center'},
						{name:'workingQty',index:'workingQty',width:80, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'planStartTime',index:'planStartTime',width:150, height:60, editable:false,edittype:'text',align: 'center'},
						{name:'planEndTime',index:'planEndTime',width:150, height:60, editable:false,edittype:'text',align: 'center'},
					], 
			
					viewrecords : true,
					rowNum:20,
					rowList:[10,20,30],
					pager : pager_selector,					
					//pgbuttons:false,
					altRows: true,
					//toppager: true,
					//shrinkToFit:false, 
					
					
					
					multiselect: true,
					//multikey: "ctrlKey", /***需要ctrl键按下，选择才有效***/
			        multiboxonly: true,
			
					loadComplete : function() {
						var table = this;
						setTimeout(function(){
							styleCheckbox(table);							
							updateActionIcons(table);
							updatePagerIcons(table);
							enableTooltips(table);
						}, 0);
						 $("#grid-table_subgrid").html("<font size='2' color='green'>明细</font>"); 
						
						 /*$(':checkbox').icheck({
						     checkboxClass: 'icheckbox_minimal',
						     radioClass: 'iradio_minimal',
						     increaseArea: '20%' // optional
						   });*/
					},
					/***form edit 时，提交给后台的url,不是编辑页面***/
					editurl:"<%=request.getContextPath()%>/product/ajaxUpdateProductPlan.ef",
			        cellEdit:true, /***单元格可以编辑***/
			        /***单元格编辑时，提交的URL，不是编辑页面*/
			        cellurl:"<%=request.getContextPath()%>/product/ajaxUpdateProductPlanCell.ef",
			        cellsubmit:"remote",
					caption: "查询列表",		
			
					 autowidth: true,
					 jsonReader : {
						 root: "items",
					     page: "currentPageNo",
					     total: "totalPages",
					     records: "totalCount",
					     repeatitems: true,
					     cell: "cell",
					     id: "id"			    
					   },					   
					  
						onSortCol :function(index, colindex, sortorder)
			            {
							  //Message.showWarning('sorting:' + index +','+colindex +','+sortorder);
							 
							  
							  var rowNum= $("#grid-table").getGridParam('rowNum');
							  $("#grid-table").jqGrid('setGridParam', { postData: {
								    code:$("#productPlanCodeId").val(),
		                     	    startIndex:0,
		                     	    orderProperty:index,
		                     	    orderAsc	:sortorder,   
		                     	    rowsPerPage: rowNum
		                  	     }});   
		                	  $("#grid-table").jqGrid("setGridParam", {
		                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanList2.ef",  
		              			datatype : "json",
		              			search : true,
		              			mtype : "post"
		              		     }).trigger("reloadGrid");
							  return false;
			            },
			            
			            beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
							  //Message.showWarning('before submit cell :'+rowid);
							  var newurl =  "<%=request.getContextPath()%>/basdict/ajaxUpdateProductPlanCell.ef?property="+cellname;
							  $("#grid-table").jqGrid("setGridParam", {cellurl:newurl});
							
							        
						   },
						   
			            
					   onPaging: function(pgButton) {  
						  
                     
                     var recordIndexToSearch=0;
                     var currentPage=$("#grid-table").getGridParam('page');                    
                     var totalrecords= $("#grid-table").getGridParam('records');
                     var lastpage=   $("#grid-table").getGridParam('lastpage');
                     var rowNum= $("#grid-table").getGridParam('rowNum');
                    // if( rowNum==0) rowNum=10;
                     /****更改每页条数***/
                     if(pgButton=='records'){
                    	 //Message.showWarning('change records of pages');
                    	 var rowSelect = $(".ui-pg-selbox");
                    	 var rowNum_new =rowSelect.val();                    	 
                    	 if(rowNum!= rowNum_new){
                    		// Message.showWarning('should change row number');
                    		 rowNum= rowNum_new;
                    	 }
                    	 recordIndexToSearch=0;
                     }
                     /**直接到用户输入页**/
                     if(pgButton=='user'){                      	
                    	 var toPage = $(".ui-pg-input").val();
                    	 recordIndexToSearch= (toPage-1)*rowNum;
                     }
                    
                     
                     
                      if(pgButton=='next_grid-pager'){
                    	  recordIndexToSearch=currentPage*rowNum;
                    	 // Message.showWarning("next_grid-page:"+recordIndexToSearch+",rowNum:"+rowNum);
                    	  
                    	  //recordIndexToSearch=10;
                      }
                      if(pgButton=='last_grid-pager'){                    	                  	  
                    	  
                    	  //recordIndexToSearch = (Math.ceil(totalrecords /10))*10;
                    	  recordIndexToSearch = (Math.floor(totalrecords /rowNum))*rowNum;
                    	 
                    	
                      }
                      if(pgButton=='prev_grid-pager'){                    	 
                    	  if(currentPage>1){
                    		  recordIndexToSearch=(currentPage-2)*rowNum;
                    	  }else{
                    		  recordIndexToSearch=0;
                    	  }
                      }
                      if(pgButton=='first_grid-pager'){                    	 
                    	  recordIndexToSearch=0;
                      }
                      /***获取当前的排序***/
                      var sortname= $("#grid-table").getGridParam('sortname');
					  var sortorder= $("#grid-table").getGridParam('sortorder');
					
					 // Message.showWarning('sortname:'+sortname+',sortorder:'+sortorder);
                      $("#grid-table").jqGrid('setGridParam', { postData: {
                    	  code:$("#productPlanCodeId").val(),
                     	    startIndex:recordIndexToSearch,
                     	    rowsPerPage: rowNum,
                     	    orderProperty:sortname,
                    	    orderAsc	:sortorder   
                  	     }});   
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanList2.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		     }).trigger("reloadGrid");
                	    return false;
                     /***end trigger***/
                        
                      },
                      /*****end on paged **/
                      /***start subgrid **/
					    subGrid: false,
			                subGridWidth:30,
			                subGridOptions:{
			                	plusicon :"ems_center glyphicon glyphicon-chevron-down",
			                 	minusicon: "glyphicon glyphicon-chevron-up",
			                    openicon: "ui-icon-carat-1-sw",
			                 	expandOnLoad: false,
			                 	selectOnExpand : false,
			                 	reloadOnExpand : true
			                 },
			                 //begin
			                 subGridBeforeExpand:function(subgrid_id, row_id){
			                	// Message.showWarning("first subgrid_id:"+subgrid_id+","+row_id);
			                	 var rowDatas = $("#grid-table").jqGrid('getRowData', row_id);
			                	 var planCount=rowDatas['planQty'];
			                	  planToExpandStatus = rowDatas['status'];
			                	 /*****to check plan count >0 ,to wait ***/
		                         if(planCount>-1){
		                        	 return true;
		                         }else{
		                        	 return false;
		                         }
			                 },
			                 subGridRowExpanded: function(subgrid_id, row_id) { 
			                	 // (2)子表格容器的id和需要展开子表格的行id，将传入此事件函数 
			                	 expandFirstSubGrid(subgrid_id, row_id);
			                        
			                    }  //
					 /**end subgrid ***/
					
			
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
			
			  /****配置翻页行显示****/
			  /***** jQuery("#grid_id").navGrid('#gridpager',{parameters},prmEdit, prmAdd, prmDel, prmSearch, prmView);   **/
				//navButtons
				jQuery(grid_selector).jqGrid('navGrid',pager_selector,
					{ 	//navbar options
					    add: true,
					    addtext:'',
					    addtitle:'新增',
					    addicon : 'icon-plus-sign purple',
					    addfunc:addEditDialog,
					    
						edit: false,
						edittitle:'编辑', /**光标经过时的显示**/
						edittext:'',/***图标上文字*/						 
						editicon : 'icon-pencil blue',
						editfunc:openEditDialog,
						
						search: true,
						searchtext:'',
						searchtitle:'复制',
						searchicon : 'icon-copy purple',
						searchfunc:openCopyDialog,
												
						view: false,
						viewicon : 'icon-zoom-in grey',
						viewtext:'查看',
						
						del: false,
						delicon : 'icon-trash red',
						deltitle:'删除',
						/* search: false,
						searchtext:'查找',
						searchicon : 'icon-search orange', */
						refresh: false,
						refreshtext:'刷新',
						refreshicon : 'icon-refresh green',
						delfunc:openDeleteDialog, /***删除时调用函数,可以用***/
																		
					},
					{
						//edit record form
						//closeAfterEdit: true,
						recreateForm: true,					
						beforeShowForm : function(e) {
							var form = $(e[0]);
							form.closest('.ui-jqdialog').find('.ui-jqdialog-titlebar').wrapInner('<div class="widget-header" />')
							style_edit_form(form);
						},
						/***绑定日历**/
						afterShowForm : function(e) {						
							var form = $(e[0]);
							var dateInput= form.next().find('#updateDateTime');
							//var buttons = form.next().find('.EditButton .fm-button');
							 dateInput.datepicker({
                             	 changeMonth: true,  
                                 changeYear: true,  
                                 dateFormat: "yy-mm-dd"  
                                 
                             });
						}
					},
					{
						//new record form
						closeAfterAdd: true,
						recreateForm: true,
						viewPagerButtons: false,
						beforeShowForm : function(e) {
							var form = $(e[0]);
							form.closest('.ui-jqdialog').find('.ui-jqdialog-titlebar').wrapInner('<div class="widget-header" />')
							style_edit_form(form);
						}
					},
					{
						//delete record form
						//caption:'删除记录......',
						//recreateForm: true,
						//msg:'你确认删除所选择记录?',
						//bSubmit: "Delete",
						bCancel: "No",
						beforeShowForm : function(e) {											
							var form = $(e[0]);
							if(form.data('styled')) return false;
							form.closest('.ui-jqdialog').find('.ui-jqdialog-titlebar').wrapInner('<div class="widget-header" />')
							style_delete_form(form);							
							form.data('styled', true);
						},
						  url:"<%=request.getContextPath()%>/product/ajaxDeleteProductPlanes.ef",
			              mtype: 'post',
			              serializeDelData: function (postdata) {
			            	  var selr= postdata.id.split(",");
			            	  var Ids='';
			            	  if(selr.length) {
			            		  for(var i=0;i<selr.length;i++)
			            		  {	
			            		     if(Ids.length>0){ Ids= Ids+",";}
			            		     Ids= Ids + selr[i]; 
			            		    Message.showWarning(Ids);
			            		  }
			            	  }
			            	  return { id: postdata.id, oper: postdata.oper, productPlanId:Ids };
			              } 
					
					},
					{
						//search form
						recreateForm: true,
						afterShowSearch: function(e){
							var form = $(e[0]);
							form.closest('.ui-jqdialog').find('.ui-jqdialog-title').wrap('<div class="widget-header" />')
							style_search_form(form);
						},
						afterRedraw: function(){
							style_search_filters($(this));
						}
						,
						multipleSearch: true,
						/**
						multipleGroup:true,
						showQuery: true
						*/
					},
					{
						//view record form
						recreateForm: true,
						beforeShowForm: function(e){
							var form = $(e[0]);
							form.closest('.ui-jqdialog').find('.ui-jqdialog-title').wrap('<div class="widget-header" />')
						}
					}
				);
				
			
			    jQuery(grid_selector).jqGrid('navButtonAdd', "#grid-pager", { 
			    	    caption: "&nbsp;&nbsp;",
			    	    title:"下发",
			    	    buttonicon:'icon-download green',
			    	    onClickButton: function() 
			    	    { 		
			    	    	var rowIdSelected =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
			    	    	if(rowIdSelected==null){
			    	    		Message.showWarning("请选择计划单!");
			    	    		return;
			    	    	}
			    	    	
			    	     	//var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,7);
			    	     	var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,"status");
			    	     	
			    	    	if(celldata=='<div>已终止</div>'||celldata=='<div>已完成</div>'){
			    	    		Message.showWarning("已终止或已完成不可下发！");
			    	    		Message.showWarning(celldata2);
			    	    	}
			    	    	var formdata2 = new FormData();
			    	    	/*****增加明细，列表右移动***/
			    	    	
			    	    	var planCode=dataTableList.jqGrid('getCell',rowIdSelected,'code');
			    	    	
			    	    	
			    	    	formdata2.append('planCode',planCode);
			    	    	var actionUrl2= "<%=request.getContextPath()%>/switch/checkPlanDetailZeroUnderPlancode.ef";
			    	    	  jQuery.ajax( {  
									type:"POST",
							        url : actionUrl2,  
							        data : formdata2 , /*formdata,*/  
							        user : "json",  
							        cache : false,  
							        processData : false,
							        contentType : false,  
							        error : function() {  				              
							            Message.showWarning("操作不成功！");
							        },  
							        success : function(data) {
                                    // data=JSON.parse(data);
                                        if(data==0){
                                        	Message.showWarning("明细为空或计划数量为0,不能下发！");
                                        	
                                        }else{
                                        	
                                        	var  formdata = new FormData();
               			    	    	 formdata.append('cellvalue',rowIdSelected );
               			    	    	 formdata.append('status','1');
               			    	    	var actionUrl= "<%=request.getContextPath()%>/product/updateStatus.ef";
               			                  jQuery.ajax( {  
               								type:"POST",
               						        url : actionUrl,  
               						        data : formdata , /*formdata,*/  
               						        user : "json",  
               						        cache : false,  
               						        processData : false,
               						        contentType : false,  
               						        error : function() {  				              
               						            Message.showWarning("下发不成功！");
               						        },  
               						        success : function(data) {						
               						        	Message.showWarning("下发成功！") ;
               						        	reloadDataGrid();
               						        }  
               						    });  
               			                  
               			                  
               			                  
               			                  
               			                  
                                        }
							        }  
							    });  
			    	    	
			    	    	 
			    	    	
			    	    }
			    });
			    
			    jQuery(grid_selector).jqGrid('navButtonAdd', "#grid-pager", { 
		    	    caption: "",
		    	    title:'取消下发',
		    	    buttonicon:'icon-rotate-left red',
		    	    onClickButton: function() 
		    	    {
		    	    	var rowIdSelected=  dataTableList.jqGrid('getGridParam','selrow');
		    	    	if(rowIdSelected==null){
		    	    		Message.showWarning("请选择计划单!");
		    	    		return;
		    	    	}
		    	    	
		    	    	//var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,9);
		    	    	var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,"status");
		    	    	if(celldata!='<div>已下发</div>'){
		    	    		Message.showWarning("只有已经下发状态下可以取消下发！");
		    	    	}else{
		    	    		
		    	    	

		    	    	var  formdata = new FormData();
		    	    	 formdata.append('cellvalue',rowIdSelected);
		    	    	 formdata.append('status','0');
		    	    	var actionUrl= "<%=request.getContextPath()%>/product/updateStatus.ef";
		                  jQuery.ajax( {  
							type:"POST",
					        url : actionUrl,  
					        data : formdata , /*formdata,*/  
					        user : "json",  
					        cache : false,  
					        processData : false,
					        contentType : false,  
					        error : function() {  				              
					            Message.showWarning("取消下发不成功！");
					        },  
					        success : function(data) {						
					        	Message.showWarning("已经取消下发！") ;
					        	reloadDataGrid();
					        }  
					    }); 
		    	    	}
		    	   	} 
		    });
			    
			    
			    
	    	    jQuery(grid_selector).jqGrid('navButtonAdd', "#grid-pager", { 
	    	    	title: "暂停生产",
	    	    	caption:"",
		    	    buttonicon:'icon-pause yellow',
		    	    onClickButton: function() 
		    	    {
		    	    	var rowIdSelected=  dataTableList.jqGrid('getGridParam','selrow');
		    	    	if(rowIdSelected==null){
		    	    		Message.showWarning("请选择计划单!");
		    	    		return;
		    	    	}
		    	    	if(rowIdSelected==null){
		    	    		Message.showWarning("请选择计划单!");
		    	    		return;
		    	    	}
		    	    	
		    	    	
		    	    	//var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,9);
		    	    	var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,"status");
		    	    	if(celldata!='<div>开始生产</div>'){
		    	    		Message.showWarning("只有已经开始生产状态下需要暂停生产!");
		    	    	}else{
		    	    		
		    	    	

		    	    	var  formdata = new FormData();
		    	    	 formdata.append('cellvalue',rowIdSelected);
		    	    	 formdata.append('status','5');
		    	    	var actionUrl= "<%=request.getContextPath()%>/product/updateStatus.ef";
		                  jQuery.ajax( {  
							type:"POST",
					        url : actionUrl,  
					        data : formdata , /*formdata,*/  
					        user : "json",  
					        cache : false,  
					        processData : false,
					        contentType : false,  
					        error : function() {  				              
					            Message.showWarning("暂停不成功！");
					        },  
					        success : function(data) {						
					        	Message.showWarning("已经暂停计划生产！") ;
					        	reloadDataGrid();
					        }  
					    }); 
		    	    	}
		    	   	} 
		    });
	    	    jQuery(grid_selector).jqGrid('navButtonAdd', "#grid-pager", { 
	    	    	caption: "",
	    	    	title:"继续生产",
		    	    buttonicon:'icon-play green',
		    	    onClickButton: function() 
		    	    {
		    	    	var rowIdSelected=  dataTableList.jqGrid('getGridParam','selrow');
		    	    	if(rowIdSelected==null){
		    	    		Message.showWarning("请选择计划单!");
		    	    		return;
		    	    	}
		    	    	
		    	    	//var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,9);
		    	    	var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,"status");
		    	    	if(celldata!='<div>已暂停生产</div>'){
		    	    		Message.showWarning("只有已暂停生产状态下需重启生产!");
		    	    	}else{
		    	    		
		    	    	

		    	    	var  formdata = new FormData();
		    	    	 formdata.append('cellvalue',rowIdSelected);
		    	    	 formdata.append('status','2');
		    	    	var actionUrl= "<%=request.getContextPath()%>/product/updateStatus.ef";
		                  jQuery.ajax( {  
							type:"POST",
					        url : actionUrl,  
					        data : formdata , /*formdata,*/  
					        user : "json",  
					        cache : false,  
					        processData : false,
					        contentType : false,  
					        error : function() {  				              
					            Message.showWarning("重启生产不成功！");
					        },  
					        success : function(data) {						
					        	Message.showWarning("已经重新启动生产！") ;
					        	reloadDataGrid();
					        }  
					    }); 
		    	    	}
		    	   	} 
		    });
	    	    
				 jQuery(grid_selector).jqGrid('navButtonAdd', "#grid-pager", { 
			    	    caption: "",
			    	    title:"终止",
			    	    buttonicon:'icon-stop red',
			    	    onClickButton: function() 
			    	    {
			    	    	var rowIdSelected=  dataTableList.jqGrid('getGridParam','selrow');
			    	    	
			    	    	//var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,9);
			    	    	var celldata=$("#grid-table").jqGrid('getCell',rowIdSelected,"status");
			    	    	if(celldata!='<div>开始生产</div>'   ){
			    	    		Message.showWarning("只有开始产的计划单才需要终止！");
			    	    	}else{
			    	    		
			    	    	

			    	    	var  formdata = new FormData();
			    	    	 formdata.append('cellvalue',rowIdSelected);
			    	    	 formdata.append('status','4');
			    	    	var actionUrl= "<%=request.getContextPath()%>/product/updateStatus.ef";
			                  jQuery.ajax( {  
								type:"POST",
						        url : actionUrl,  
						        data : formdata , /*formdata,*/  
						        user : "json",  
						        cache : false,  
						        processData : false,
						        contentType : false,  
						        error : function() {  				              
						            Message.showWarning("终止不成功！");
						        },  
						        success : function(data) {						
						        	Message.showWarning("终止成功！") ;
						        	reloadDataGrid();
						        }  
						    }); 
			    	    	}
			    	   	} 
			    });
				 
				
				
				function beforeDeleteCallback(e) {
					var form = $(e[0]);	
					//Message.showWarning(form.data);
					if(form.data('styled')) return false;
					form.closest('.ui-jqdialog').find('.ui-jqdialog-titlebar').wrapInner('<div class="widget-header" />')
					style_delete_form(form);
					form.data('styled', true);
				}
				
				function beforeEditCallback(e) {
					var form = $(e[0]);
					form.closest('.ui-jqdialog').find('.ui-jqdialog-titlebar').wrapInner('<div class="widget-header" />')
					style_edit_form(form);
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
				function updateActionIcons(table) {
					/**
					var replacement = 
					{
						'ui-icon-pencil' : 'icon-pencil blue',
						'ui-icon-trash' : 'icon-trash red',
						'ui-icon-disk' : 'icon-ok green',
						'ui-icon-cancel' : 'icon-remove red'
					};
					$(table).find('.ui-pg-div span.ui-icon').each(function(){
						var icon = $(this);
						var $class = $.trim(icon.attr('class').replace('ui-icon', ''));
						if($class in replacement) icon.attr('class', 'ui-icon '+replacement[$class]);
					})
					*/
				}
				
				//replace icons with FontAwesome icons like above
				function updatePagerIcons(table) {
					 var replacement = 
					{
						'ui-icon-seek-first' : 'icon-double-angle-left bigger-160',
						'ui-icon-seek-prev' : 'icon-angle-left bigger-160',
						'ui-icon-seek-next' : 'icon-angle-right bigger-160',
						'ui-icon-seek-end' : 'icon-double-angle-right bigger-160'
					};
					$('.ui-pg-table:not(.navtable) > tbody > tr > .ui-pg-button > .ui-icon').each(function(){
						var icon = $(this);
						var $class = $.trim(icon.attr('class').replace('ui-icon', ''));
						
						if($class in replacement) icon.attr('class', 'ui-icon '+replacement[$class]);
					})
				}
			
				function enableTooltips(table) {
					$('.navtable .ui-pg-button').tooltip({container:'body'});
					$(table).find('.ui-pg-div').tooltip({container:'body'});
				}
			
				//var selr = jQuery(grid_selector).jqGrid('getGridParam','selrow');
				
				function  openDialog4Deleting () { 
					Message.showWarning('test');
					var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
					Message.showWarning(gr);
				       if( gr != null ){ 
				        if(confirm("确认删除该条记录?")){ 
				        	 var typeid =  jQuery("#grid-table").getCell(gr,3);
				        	 Message.showWarning(typeid);
				        	 deleteRow(typeid,gr);				        	
				        }
				       }else{
				        info_dialog("删除","选择要删除的数据","确定"); 
				       }
				}  
				
				function deleteRow(userId,selRow){
					//Message.showWarning("start delete row in datalist.jsp");
					var actionUrl = "<%=request.getContextPath()%>/security/ajaxDeleteUsers.ef";
					//Message.showWarning(actionUrl);
					var params = {  
					        "userId" : userId  
					    };  
					jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : params,  
				        user : "json",  
				        cache : false,  
				        error : function() {  
				            //Message.showWarning("系统ajax交互错误: " + textStatus);  
				            Message.showWarning("操作不成功！");
				        },  
				        success : function() {  
				        	 Message.showWarning("成功删除！");
				        	 delete_productPlan_dialog.dialog("close");
				        	 jQuery("#grid-table").delRowData(selRow); /***在页面删除***/
				        	 
				        }  
				    });  
				};
				
				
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
           $( "#edit_user_dialog" ).load('<%=request.getContextPath()%>/security/userEdit.ef',{id:5}, function(){
				 
			 });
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
					orderProperty:currentSortname,
	      	    	orderAsc	: currentSortorder,
	          	    startIndex:startIndex,
	          	    rowsPerPage:currentRowNum	          	 
	       	     }});   
	    	 dataTableList.jqGrid("setGridParam", {
	     		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanList2.ef",  
	   			datatype : "json",
	   			search : true,
	   			mtype : "post"
	   		     }).trigger("reloadGrid");
		    	 return false; 
     	  
     	  
	     }
		 function quickLink(cellvalue, options, rowObject){
				//Message.showWarning(rowObject.userId)
		        //return "<a href = '" + url_pre +  rowObject['query_link']+"'>" + cellvalue + "</a>";
		        //var func="Message.showWarning('click me')";
		        var status=rowObject['status'];
		        if(status==0){
		        var func="onclick=openCustEditDialog("+rowObject.id+")";
		        var deletefunc="onclick=openCustDeleteDialog("+rowObject.id+")";
		        return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
		    
		        }else{
		        	return  "";
		        }
		 }
		    var edit_dialog; 
		    function openEditDialog(){
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				openCustEditDialog(gr);
		    }
		    function addEditDialog(){
				openCustEditDialog();
		    }
		    var edit_productPlan_dialog;
			function openCustEditDialog(cellvalue){
				
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				if(isNaN(cellvalue)) titleText='新增';
				else titleText='编辑';
				edit_productPlan_dialog = $( "#edit_productPlan_dialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: titleText,
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 800,maxWidth:1200,minHeight:800,minWidth:1000,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								//$("#edit_user_dialog").dialog( "close" );
								//$(this).dialog( "destroy" );
								edit_productPlan_dialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
						//Message.showWarning('will exit'); 关闭前
					},
				   beforeClose: function( event, ui ){
					   //Message.showWarning('before exit');//关闭前 
					   //reloadDataGrid();
				   }
				}); 
	           $( "#edit_productPlan_dialog" ).load('<%=request.getContextPath()%>/product/productPlanEdit.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	         
				
			}
			
			function openCopyDialog(){
				var rowIdSelected =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				if(rowIdSelected==null){
    	    		Message.showWarning("请选择计划单!");
    	    		return;
    	    	}
				openCustCopyDialog(rowIdSelected);
			}
			function openCustCopyDialog(cellvalue){
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				edit_productPlan_dialog = $( "#edit_productPlan_dialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: "编辑",
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 800,maxWidth:1200,minHeight:800,minWidth:1000,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								edit_productPlan_dialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
					},
				   beforeClose: function( event, ui ){

				   }
				}); 
	           $( "#edit_productPlan_dialog" ).load('<%=request.getContextPath()%>/product/productPlanCopy.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
			}
			
		function displayStatus(cellvalue, options, rowObject){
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
		function planDetailLink(cellvalue, options, rowObject){
		         var func="onclick=openPlanDetailListDialog('"+rowObject.code+"')";
		         
		        return "<div align='center'><a href='#'  title='edit'  "+func+ "  id='cust_eidt_link"+cellvalue+"' >明细</a></div>";
		      
		}
		function planDetailRingLink(cellvalue, options, rowObject){
	         var func="onclick=openPlanDetailRingListDialog('"+rowObject.code+"')";
	         
	        return "<div align='center'><a href='#'  title='edit'  "+func+ "  id='cust_eidt_ringlink"+cellvalue+"' >明细</a></div>";
	      
	  }
		
		function planDetailSwitchGearLink(cellvalue, options, rowObject){
			
	         var func="onclick=openPlanDetailSwitchListDialog('"+rowObject.code+"')";
	         
	        return "<div align='center'><a href='#'  rel='external'  "+func+ "  id='cust_eidt_ringlink"+cellvalue+"' >明细</a></div>";
	      
	}
        function completePercent(cellvalue, options, rowObject){  
        	if(rowObject.planQty==0){
        		return "<div>\\</div>"
        	}else {
        		return "<div>"+(rowObject.completeQty/rowObject.planQty*100).toFixed(2)+"%</div>"
        	}
        }
		
		 var  planDetailListDialog; 
		 function openPlanDetailListDialog(cellvalue){
			currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    currentSortname=dataTableList.jqGrid('getGridParam','sortname');
			currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
			currentCurpagenum = dataTableList.jqGrid('getGridParam','page'); 
			planDetailListDialog = $( "#planDetailListDialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: "断路器明细("+cellvalue+")",
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					buttons: [ 
								
								{
									text: "<spring:message code='Button.Close'/>",
									"class" : "btn btn-primary btn-xs",
									click: function() {
										//$("#edit_user_dialog").dialog( "close" );
										//$(this).dialog( "destroy" );
										planDetailListDialog.dialog('close');
										reloadDataGrid();
									} 
								}
							],
					
					 maxHeight: 800,maxWidth:900,minHeight:600,minWidth:900 ,
					 close: function(event, ui){
						 planDetailListDialog.dialog('close');
							reloadDataGrid();
							
						},
				}); 

               $("#planDetailListWindow").attr("src","<%=request.getContextPath()%>/product/getProductPlanDetailBycode.ef?planCode="+cellvalue); 
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");

        }
		 
		 function openPlanDetailRingListDialog(cellvalue){
				
		           
		           
		           var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
		            url="<%=request.getContextPath()%>/ring/getProductPlanDetailBycode.ef?planCode="+cellvalue;
		       		window.open( url, '环网柜明细', sFeatures );
		       		return false;
		       

	       }
		 
		 function openPlanDetailSwitchListDialog(cellvalue){
				
	           
	           
	           //var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            url="<%=request.getContextPath()%>/switch/getProductPlanDetailByWbs.ef?planCode="+cellvalue;
	       		//window.open( url, '开关柜明细', sFeatures );
	       		window.open( url, '开关柜明细' );
	       		return false;
	       

      }
		
			
			
			var delete_productPlan_dialog;
			function openDeleteDialog(){
				/***单选**/
				//var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				/***多选**/
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selarrrow');
				//Message.showWarning("reday to delete :"+gr);
				openCustDeleteDialog(gr);
			}
			var delete_productPlan_dialog;
			function openCustDeleteDialog(cellvalue){
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				$('#id_to_delete').val(cellvalue);
				delete_productPlan_dialog = $( "#delete_productPlan_dialog" ).removeClass('hide').dialog({
					modal: true,
					title: "",
					title_html: true,
					closeOnEscape:true,
					maxHeight: 400,maxWidth:500,minHeight:200,minWidth:500,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								//$(  "#delete_user_dialog" ).dialog( "close" );
								delete_productPlan_dialog.dialog("close");
							} 
						}
					],
					close: function(event, ui){
						delete_productPlan_dialog.dialog("close");
						reloadDataGrid();
					},
				}); 
				$(".ui-dialog-title").addClass("ems-dialog-title");
				$(".ui-dialog-title").append("<i class='icon-warning-sign red' />删除提示");
	           
			}
			jQuery(function($){
				$('#delete_confirm_btn').click(function(){
					//Message.showWarning('to delete:'+$('#id_to_delete').val());
					deleteProductPlan($('#id_to_delete').val());
					
				});
				$('#delete_cancel_btn').click(function(){
					//$('#delete_user_dialog').addClass('hide');
					//$(".ui-dialog-title").addClass("hide");
					delete_productPlan_dialog.dialog('close') ;
					//$('div[aria-describedby=delete_user_dialog]').dilaog('close');
					 
				});
			    
			});
			
			function deleteProductPlan(productPlanId){
				alert("to delete plan id="+productPlanId);
				var rowid =$("#grid-table").getGridParam("selrow");
				var plancode=dataTableList.jqGrid('getCell',rowid,4);	
				var actionUrl = "<%=request.getContextPath()%>/product/ajaxDeleteProductPlanes.ef";
				var params = {  
				        "productPlanId" : productPlanId  ,
				        "plancode":plancode
				    };  
				jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : params,  
			        user : "json",  
			        cache : false,  
			        error : function() {  
			            //Message.showWarning("系统ajax交互错误: " + textStatus);  
			            Message.showWarning("删除操作不成功！");
			        },  
			        success : function() {  
			        	 Message.showWarning("成功删除！");
			        	 delete_productPlan_dialog.dialog("close");
			        	// jQuery("#grid-table").delRowData(selRow); /***在页面删除***/
			        	 
			        }  
			    });  
			};

		</script>
		<script   type="text/javascript">
		 jQuery(function($){
				$("#exportAllDataToexcel").on('click', function(e){
					$('#productPlanCode_1').val($("#productPlanCodeId").val());
					$("#productPlanNameEn_1").val($("#productPlanNameEnId").val());
					$("#productPlanNameCn_1").val($("#productPlanNameCnId").val());				
					var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					//Message.showWarning('sort name='+sortname+",sortoder="+sortorder);
					$('#exportForm').submit();					
				});
			}); 
			
			 jQuery(function($){
					$("#exportAllDataToPDF").on('click', function(e){
						
						$('#productPlanCode_1').val($("#productPlanCodeId").val());
						$("#productPlanNameEn_1").val($("#productPlanNameEnId").val());
						$("#productPlanNameCn_1").val($("#productPlanNameCnId").val());					
						var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanListToPDF.ef";
						$('#exportForm').attr("action",actionUrl);
						
						var sortname = $('#grid-table').getGridParam('sortname');
						var sortorder = $('#grid-table').getGridParam('sortorder');
						$('#orderProperty_1').val(sortname);
						$('#orderAsc_1').val(sortorder);
						//Message.showWarning('sort name='+sortname+",sortoder="+sortorder);
						$('#exportForm').submit();					
					});
				}); 
				
		
			
			jQuery(function($){
				$("#exportCuurentPageDataToexcel").on('click', function(e){
					$('#productPlanCode_1').val($("#productPlanCodeId").val());
					$("#productPlanNameEn_1").val($("#productPlanNameEnId").val());
					$("#productPlanNameCn_1").val($("#productPlanNameCnId").val());				
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanCurrentListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					$('#exportForm').submit();					
				});
			});
			
			
			
			jQuery(function($){
				$("#exportCuurentPageDataToPDF").on('click', function(e){
					
					$('#productPlanCode_1').val($("#productPlanCodeId").val());
					$("#productPlanNameEn_1").val($("#productPlanNameEnId").val());
					$("#productPlanNameCn_1").val($("#productPlanNameCnId").val());		
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanCurrentListToPDF.ef";
					$('#exportForm').attr("action",actionUrl);
					$('#exportForm').submit();					
				});
			});
			
			
			$( "#uploadFromExcelFile" ).on('click', function(e) {
				e.preventDefault();	
				$('#selectedFileList').empty();
				$('#uploadFailedFileList').empty();
				$('#uploadedFileList').empty();
				uploadformdata = new FormData();
				
				var dialog = $( "#upload_dialog" ).removeClass('hide').dialog({
					modal: true,
					maxHeight: 800,maxWidth:800,minHeight:500,minWidth:600,
					title: "<div class='widget-header widget-header-small'><h4 class='smaller'><i class='icon-ok'></i>"+"<spring:message code='upload.title'/>"+"</h4></div>",
					title_html: true,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								$( this ).dialog( "close" ); 
							} 
						}
					]
				});
		
				
			  });
			
			var  uploadformdata = new FormData();
			jQuery(function($){
				$("#uploadFileBtn").on('click', function(e){				
					//$('#uploadform').submit();
					// var sampleFile = document.getElementById("uploadfile").files[0];
					// var sampleFile = document.getElementById("nextAddFiles").files[0];
					// Message.showWarning(document.getElementById("nextAddFiles").files.length);
					 //var formdata = new FormData();
					 //formdata.append("file", sampleFile);
					 var actionUrl= "<%=request.getContextPath()%>/product/ajaxUploadProductPlanList.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : uploadformdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            Message.showWarning("上传操作不成功！");
				        },  
				        success : function(data) {
				        	 
				        	 $(data.failedUploadList).each(function(index,element){
				        		 //Message.showWarning(element);				        		
				        		 $('#uploadFailedFileList').append($("<option>").val(element).text(element));
				        	 });
				        	 $(data.successUploadList).each(function(index,element){
				        		 $('#uploadedFileList').append($("<option>").val(element).text(element));
				        	 });
				        	
				        }  
				    });  
                       //end 
					
					
				});
			});
			
			
			jQuery(function($){
				$("#nextAddFiles").on('change', function(e){	
					var sampleFile = document.getElementById("nextAddFiles").files[0];
					//Message.showWarning(sampleFile.name);
					//Message.showWarning(sampleFile.type); 
					//Message.showWarning(sampleFile.size);
					if(sampleFile.size>1048576){
						Message.showWarning("<spring:message code='upload.size.exceed'/>");
						return;
					}
					var filetype=sampleFile.type;
					
					if(filetype.indexOf('vnd.openxmlformats-officedocument.spreadsheetml.sheet')<0){
                       
						Message.showWarning("<spring:message code='upload.filetype.wrong'/>");
						return;
				   }
					//文件大于一定大小，禁止上传
					/***解决多文件上传****/
					 var sampleFile = document.getElementById("nextAddFiles").files[0];
					uploadformdata.append("file", sampleFile);					
					//Message.showWarning(sampleFile.lastModifiedDate);
					$('#selectedFileList').append($("<option>").val(sampleFile.name).text(sampleFile.name));
					
				});
			});
		
			
		</script>
		<script>
		function   expandFirstSubGrid(subgrid_id, row_id) {  // (2)子表格容器的id和需要展开子表格的行id，将传入此事件函数  
            var subgrid_table_id; 
	        
            subgrid_table_id = subgrid_id + "_t";   // (3)根据subgrid_id定义对应的子表格的table的id  
            var subgrid_pager_id;  
            subgrid_pager_id = subgrid_id + "_pgr"  // (4)根据subgrid_id定义对应的子表格的pager的id                              
            // (5)动态添加子报表的table和pager  
            //$("#" + subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+subgrid_pager_id+"' class='scroll'></div>");  
            /***删去翻页****/
            var rowDatas = $("#grid-table").jqGrid('getRowData', row_id);
            var planCode=rowDatas['code'];
          
            
            url="<%=request.getContextPath()%>/ring/ajaxSearchProductPlanDetailRingList.ef?orderProperty=seq&orderAsc=ASC&planCode="+rowDatas['code'];
            

            $("#" + subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll table-striped'></table><div id='"+subgrid_pager_id+"' class='scroll'></div>"); 
            subgridAction= url;
           
            $("#" + subgrid_table_id).jqGrid({  
           	    url:subgridAction,
           	    caption:'计划单明细',
                datatype: "json", 
                multiselect: true,
                colNames:['<spring:message code='Label.Edit'/>',
				          '合同',
				          '客户',
				          '计划单号',
				          '计划数(台)',
				          '在加工(台)',
				          '完成数(台)',
				          '绝缘气体',
				          '组合类型',
				          '额定电压(kV)',
				          'C/V额定电流(A)',
				          'F额定电流(A)',
				          '额定短时耐受电流(kA)',
				          '额定操作电源(V)'
				          ],
				colModel:[
					{name:'id',index:'id', jsonmap:'id', hidden:false, width:60, height:60,key:false,editable:false,formatter:quickRingDetailLink},
					{name:'orderNo',index:'orderNo',width:60, height:60, editable:false,sortable:false},
					{name:'customerNameCn',index:'customerNameCn',width:120, height:60, editable:false,sortable:false},
					{name:'planCode',index:'planCode',jsonmap:"planCode",width:120, height:60, editable:false,sortable:false},
					{name:'qty',index:'qty',width:90, height:40, editable:false,sortable:false},
					{name:'workingQty',index:'workingQty',width:90, height:40, editable:false,sortable:false},
					{name:'completeQty',index:'completeQty',width:40, height:60, editable:false,sortable:false},
					{name:'serialType',index:'serialType',width:60, height:60, editable:false, formatter:formatSerialType,sortable:false},
					{name:'combindUnits',index:'combindUnits',width:300, height:60, editable:false,sortable:false,formatter:displayCombindUnits},
					{name:'ratedVoltage',index:'ratedVolotage',width:40, height:60, editable:false,sortable:false,formatter:zeroIgnoreDisplay},
					{name:'ratedCurrentc',index:'ratedCurrentc',width:40, height:60, editable:false,sortable:false,formatter:zeroIgnoreDisplay},
					{name:'ratedCurrentf',index:'ratedCurrentf',width:40, height:60, editable:false,sortable:false,formatter:zeroIgnoreDisplay},
					{name:'ratedShorttimeWithstandCurrentc',index:'ratedShorttimeWithstandCurrentc',width:40, height:60, editable:false,sortable:false,formatter:zeroIgnoreDisplay},
					{name:'ratedOperatePower',index:'ratedOperatePower',width:80, height:60, editable:false,sortable:false,formatter:zeroIgnoreDisplay}
				], 
                /***form edit 时，提交给后台的url,不是编辑页面***/
					
                jsonReader: {   // (8)针对子表格的jsonReader设置  
              	    root: "items",  
                    records: "totalCount",  
                    
                    repeatitems : false  
                 },   
               
                onSortCol :function(index, colindex, sortorder)
		            { 
	                	  
						  return false;
		            },
		          loadComplete : function() {
						
						
						/* $(':checkbox').icheck({
						     checkboxClass: 'icheckbox_minimal',
						     radioClass: 'iradio_minimal',
						     increaseArea: '20%' // optional
						   });*/
					},     
                prmNames: {search: "search"},  
                pager: subgrid_pager_id,
                pginput:false,
                pgbuttons:false,
                /*pager: subgrid_pager_id, *//*不要页码和总数 */ 
                viewrecords: true,  
                width:"1213",
                height: "100%",  
                rowNum: 100 ,
                rownumbers : true
                
           }); 
            /***set ring actions **/
            setRingListActions("#" + subgrid_table_id,"#"+subgrid_pager_id,planCode);
            /**end actions*/
       } 
		function setRingListActions(grid_selector,pager_selector,planCode){
			//Message.showWarning("setringactions:"+planCode);
			var editEnable =false;
			/*** #grid_table_298_t,from 298 is plan id **/
			planId=grid_selector.substr(12);
			planId=planId.substr(0,planId.indexOf("_"));
			planStatus=jQuery("#grid-table").jqGrid('getCell',planId,'status');
			if(planStatus=="<div>新建</div>" || planStatus=="<div>已暂停生产</div>"){
				editEnable=true;
				
			}
					
			jQuery(grid_selector).jqGrid('navGrid',pager_selector,
					{ 	//navbar options
					    add: editEnable,
					    addtext:'新增明细',
					    addtitle:'新增',
					    addicon : 'icon-plus-sign purple',
					    addfunc:addRingEditDialog,
					    addParam:planCode,
					    
						edit: false,
						
						search: editEnable,
						searchtext:'复制',
						searchtitle:'复制',
						searchicon : 'icon-copy purple',
						searchfunc:openCopyRingDialog,
						searchParam:grid_selector,
												
						view: false,
						
						
						del: false,
						
						refresh: false,
						
																		
					},
					{
						/***edit form **/
					},
					{
						//new record form
						
					},
					{
						/***delete form ***/
					
					},
					{
						//search form
						recreateForm: true,
						afterShowSearch: function(e){
							var form = $(e[0]);
							form.closest('.ui-jqdialog').find('.ui-jqdialog-title').wrap('<div class="widget-header" />')
							style_search_form(form);
						},
						afterRedraw: function(){
							style_search_filters($(this));
						}
						,
						multipleSearch: true,
						/**
						multipleGroup:true,
						showQuery: true
						*/
					},
					{
						/****/
					}
				);
		}
		function formatSerialType(cellvalue, options, rowObject){
	    	 if(cellvalue==0){
	    		 return "六氟化硫气体绝缘";
	    	 }else if(cellvalue==1){
	    		 return "环保气体绝缘";
	    	 }
	    	 
	     }
		function zeroIgnoreDisplay(cellvalue, options, rowObject){
			if(cellvalue==0){
				return "/";
			}else{
				return cellvalue;
			}
			
		}
		function displayCombindUnits(cellvalue, options, rowObject){
			var temp= '<div class="btn-group btn-corner" >';
			if(cellvalue=="Sl"){
				temp =temp+'<button  class="button ringunit">Sl</button>' ;
				temp= temp+"</div>";
				return temp;
			}
			if(cellvalue=="SvBr"){
				temp =temp+'<button  class="button ringunit">SvBr</button>' ;
				temp= temp+"</div>";
				return temp;
			}
			for(i=0;i<cellvalue.length;i++){
				temp= temp+'<button  class="button ringunit">'+cellvalue.charAt(i)+'</button>' ;
			}
			temp= temp+"</div>";
			return temp ;
			
		}
		function searchPlanToExpandStatus(planCode){
			/****当前页面真实的记录条数***/
			var recCount= jQuery("#grid-table").jqGrid("getGridParam","reccount"); 
			var editEnable= false;
			var obj = $("#grid-table").jqGrid("getRowData");
            
            jQuery(obj).each(function(){
               //alert(this.code);
               if(planCode==this.code){
            	   if(this.status=="<div>新建</div>"){
            		   editEnable= true;
            		  
            	   }
               }
            });
			
			return editEnable;
			
		}
		function quickRingDetailLink(cellvalue, options, rowObject){
			
	        
	        var planCode=rowObject["planCode"];
			
			//alert(planToExpandStatus);
			var editEnable=searchPlanToExpandStatus(planCode);
			/*if(planToExpandStatus=="<div>新建</div>"){*/
			if(editEnable==true){
				var func="onclick=openCustEditRingDialog("+rowObject.id+",'"+planCode+"')";
		        var deletefunc="onclick=openCustDeleteRingDialog("+rowObject.id+")";
		        
		        return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
		   
			}else{
				return "";
			}
	       
	      }
		function addRingEditDialog(addParam){
			
			openCustEditRingDialog('',addParam);
	    }
		
		function openCustEditRingDialog(cellvalue,planCode){
			currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
	    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
			currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
			currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
			edit_productPlanDetailRing_dialog = $( "#edit_productPlanDetailRing_dialog" ).removeClass('hide').dialog({
				modal: true,		
				autoOpen:true,
				title: "编辑",
				title_html: true,
				closeOnEscape:true, /**esc key for exit **/
				closeText: '<spring:message code='Button.quit'/>',
				maxHeight: 600,maxWidth:800,minHeight:600,minWidth:800,
				buttons: [ 
					
					{
						text: "<spring:message code='Button.Close'/>",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							edit_productPlanDetailRing_dialog.dialog('close');
						} 
					}
				],
				close: function(event, ui){
					reloadDataGrid();
					//Message.showWarning('will exit'); 关闭前
				},
			   beforeClose: function( event, ui ){
				   //Message.showWarning('before exit');//关闭前 
				   //reloadDataGrid();
			   }
			}); 
           $( "#edit_productPlanDetailRing_dialog" ).load('<%=request.getContextPath()%>/ring/productPlanDetailRingEdit.ef',{id:cellvalue,planCode:planCode,status:status}, function(){
				 
			 });
           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
         
			
		}
		var delete_productPlanDetailRing_dialog;
		
		function openCustDeleteRingDialog(cellvalue){
			$('#id_to_delete').val(cellvalue);
			delete_productPlanDetailRing_dialog = $( "#delete_productPlanDetailRing_dialog" ).removeClass('hide').dialog({
				modal: true,
				title: "",
				title_html: true,
				closeOnEscape:true,
				maxHeight: 400,maxWidth:500,minHeight:200,minWidth:500,
				buttons: [ 
					
					{
						text: "<spring:message code='Button.Close'/>",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							//$(  "#delete_user_dialog" ).dialog( "close" );
							delete_productPlanDetailRing_dialog.dialog("close");
						} 
					}
				],
				close: function(event, ui){
					reloadDataGrid();
				},
			}); 
			$(".ui-dialog-title").addClass("ems-dialog-title");
			$(".ui-dialog-title").append("<i class='icon-warning-sign red' />删除提示");
           
		}
		jQuery(function($){
			$('#delete_ring_confirm_btn').click(function(){
				//Message.showWarning('to delete:'+$('#id_to_delete').val());
				deleteProductPlanDetailRing($('#id_to_delete').val());
				
			});
			$('#delete_ring_cancel_btn').click(function(){
				//$('#delete_user_dialog').addClass('hide');
				//$(".ui-dialog-title").addClass("hide");
				delete_productPlanDetailRing_dialog.dialog('close') ;
				//$('div[aria-describedby=delete_user_dialog]').dilaog('close');
				 
			});
		    
		});
		
		function deleteProductPlanDetailRing(productPlanDetailRingId){
			
			var actionUrl = "<%=request.getContextPath()%>/ring/ajaxDeleteProductPlanDetailRinges.ef";
			var params = {  
			        "productPlanDetailRingId" : productPlanDetailRingId  
			    };  
			jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : params,  
		        user : "json",  
		        cache : false,  
		        error : function() {  
		            //Message.showWarning("系统ajax交互错误: " + textStatus);  
		            Message.showWarning("删除操作不成功！");
		        },  
		        success : function(data) {  
		        	 //Message.showWarning("成功删除！");
		        	 //delete_productPlanDetailRing_dialog.dialog("close");
		        	 //jQuery("#grid-table").delRowData(selRow); /***在页面删除***/
		        	 data=JSON.parse(data);
		        	if(data.resultCode.localeCompare("success")!=0){
		        		errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
		        		errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>"+data.message+"</td></tr>";
		        		//if(typeof(data.baseErrors)!="undefined")
		        		if(data.baseErrors)
		        		for(i=0 ;i< data.baseErrors.length;i++){
		        			ferror= data.baseErrors[i];	
		        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
	        			   
	        		    }
		        		errstr=errstr+"</table>";
		        		 $('#deleteWarningMessage').html(errstr);
		        	}else{
		        	   
		        	   //$('#messageDiv').html('保存成功');
		        	   Message.showNotify("删除操作成功！",1000);
		        	   delete_productPlanDetailRing_dialog.dialog("close");
		        	   //jQuery("#grid-table").delRowData(selRow);
		          }  
		        	 
		        	 /***add new method ***/
		        }  
		    });  
		};
		
		
		function openCopyRingDialog(e,subgrid){
			
			
			//Message.showWarning(subgrid);
			//Message.showTip(subgrid);
			
			var rowIdSelected =  jQuery(subgrid).jqGrid('getGridParam','selrow');
			//Message.showWarning(rowIdSelected);
			if(rowIdSelected==null){
				Message.showWarning("请选择计划单明细!");
	    		return;
	    	}
			openCustCopyRingDialog(rowIdSelected);
		}
		function openCustCopyRingDialog(cellvalue){
			currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
	    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
			currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
			currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
			edit_productPlanDetailRing_dialog = $( "#edit_productPlanDetailRing_dialog" ).removeClass('hide').dialog({
				modal: true,		
				autoOpen:true,
				title: "复制编辑",
				title_html: true,
				closeOnEscape:true, /**esc key for exit **/
				closeText: '<spring:message code='Button.quit'/>',
				maxHeight: 600,maxWidth:800,minHeight:600,minWidth:800,
				buttons: [ 
					
					{
						text: "<spring:message code='Button.Close'/>",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							edit_productPlanDetailRing_dialog.dialog('close');
						} 
					}
				],
				close: function(event, ui){
					reloadDataGrid();
				},
			   beforeClose: function( event, ui ){

			   }
			}); 
           $( "#edit_productPlanDetailRing_dialog" ).load('<%=request.getContextPath()%>/ring/productPlanDetailRingCopy.ef',{id:cellvalue}, function(){
				 
			 });
           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
		}
		
		function planDetailBreakerLink(cellvalue, options, rowObject){
	         var func="onclick=openPlanDetailBreakerListDialog('"+rowObject.code+"')";
	         
	        return "<div align='center'><a href='#'  title='edit'  "+func+ "  id='cust_eidt_ringlink"+cellvalue+"' >明细</a></div>";
	      
	}
		function openPlanDetailBreakerListDialog(cellvalue){
			
	           
	           
	           //var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            url="<%=request.getContextPath()%>/switch/getProductBreakerDetailByWbs.ef?planCode="+cellvalue;
	       		
	       		window.open( url, '断路器明细' );
	       		return false;
	       

         }
		
		/*$(function() { 
		$('td[id^="add_grid-table"]').click(function(e){
			Message.showWarning(e);
		});
		});*/
		</script>
<script type="text/javascript">
$("#getBomBtn").on('click', function(e){
	e.preventDefault(); 
	getBomByPlan();
});
function getBomByPlan(){
	  
	 
	 var gr =  jQuery("#grid-table").jqGrid('getGridParam','selarrrow');
	 
	  console.log("get bom");
	  if(gr.length > 0){
		  var ids = "";
		    for(var i=0;i<gr.length;i++){
			    
			    if(ids != ""){
			       	ids = ids + "," + gr[i];
			    }else{
			    	   ids = gr[i];
			    }
			}
	 }
	  
	  
	  <%-- var actionUrl = "<%=request.getContextPath()%>/work/getBomByPlan.ef";
		var params = {  
		        "planids" : ids
		    };  
		
		jQuery.ajax( {  
			type:"POST",
	        url : actionUrl,  
	        data : params,  
	        user : "json",  
	        cache : false,  
	        error : function() {  
	            //alert("系统ajax交互错误: " + textStatus);  
	            alert("操作不成功！");
	        },  
	        success : function(data) {  
	       
	        	 data=JSON.parse(data);
	        	if(data.resultCode.localeCompare("success")!=0){
	        		
	        		Message.showNotify("获取BOM不成功！",1000);
	        	}else{
	        		
	        	   Message.showNotify("获取BOM成功",1000);
	        	  
	          }  
	        	
	        	 /***add new method ***/
	        }  
	        
	    });  --%>
 }
</script>
</body>
</html>