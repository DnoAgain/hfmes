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
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#breakerqc_group').addClass('open');
	 $('#breakerqc_group').addClass('active');
 	 $('#CharactersTest_menu').addClass('active');
 }); 
 </script>
</head>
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
		  <div class="container-fluid nopadding"  id="mainContentDiv">
		        <!-- 步骤 -->
		          <%@include file="breakerCharactersTestListHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		             <!-- <div class="page-header">
							<h1>
								质量检测
								<small>
									<i class="icon-double-angle-right"></i>
									特性测试
								</small>
							</h1>
						</div> -->
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						        <%@include file="breakerCharactersTestSearch.jsp"%> 
						    </div>
						    <div class="col-xs-12">
						           <!-- -开始填写页面 -->
						             <table id="grid-table"></table>

								    <div id="grid-pager"></div>
								   
						           <!-- 填写页面结束 -->
						    </div>
						  
						</div>
						
						  <div id='test'>
						                <div id='dialoglist'>
						                         <%-- <form id='exportForm'>                                                
                                               
                                                   <input type='hidden' name='breakerCharactersTestCode' id='breakerCharactersTestCode_1' >
                                                   <input type='hidden' name='breakerCharactersTestNameEn' id='breakerCharactersTestNameEn_1'>
                                                   <input type='hidden' name='breakerCharactersTestNameCn' id='breakerCharactersTestNameCn_1'> 
                                                   <input type='hidden' name='rowsPerPage' id='rowsPerPage_1'>
                                                   <input type='hidden' name='startIndex' id='startIndex_1'>
                                                   <input type='hidden' name='orderProperty' id='orderProperty_1'>
                                                   <input type='hidden' name='orderAsc' id='orderAsc_1'>                                                                                                     
                                                   <button   id="exportAllDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.all.excel'/></button>
                                                   <button   id="exportCuurentPageDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.current.excel'/></button>
                                                   <button   id="exportAllDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.all.PDF'/></button>
                                                   <button   id="exportCuurentPageDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.current.PDF'/></button>
                                                   <button   id="uploadFromExcelFile" class="btn btn-purple btn-sm"><spring:message code='import.from.excel'/></button>
                                                 </form> --%>
						                          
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
                                                <div id="edit_breakerCharactersTest_dialog" class="hide" >
                                                <div id="jpgViewDialog" class="hide"></div>
										        </div><!-- #edit dialog-message -->
										         <div id="delete_breakerCharactersTest_dialog" class="hide  " >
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
												     									
													
										        </div><!-- #edit dialog-message -->
                                                
                                              
                                         </div>   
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
				var pager_selector = "#grid-pager";
			
				jQuery(grid_selector).jqGrid({
					//url :"<%=request.getContextPath()%>/qc/ajaxSearchBreakerCharactersTestList.ef",
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:['<spring:message code='Label.Edit'/>',
					          '<spring:message code='Label.code'/>',
					          '通过',	
					          '合闸动作电流(A)',
					          '合闸同期性',
					          '合闸动作时间A',
					          '合闸速度A',
					          '合闸行程A',
					          '合闸超行程A',
					          '合闸开距',
					          '合闸弹跳',
					          '分闸动作电流',
					          '分闸同期',
					          '分闸动作时间',
					          '分闸速度A1',
					          '合闸行程A',
					          '合闸超行程A',
					          '分闸开距',
					          '分闸反弹',
					          '分闸过冲',
					          '开始时间',
					          '结束时间'],
					colModel:[
						
						
						{name:'id',index:'id', hidden:false, width:20, height:60,key:false,editable:false,formatter:quickLink},
						{name:'code',index:'code', width:40, height:60,sorttype:"int", editable: false,edittype:'text',formatter:jpgViewLink},
						{name:'result',index:'result', width:15, height:60,sortable:false,sorttype:"int", editable: false,edittype:'text',formatter:formatResult},
						{name:'actionCurrent',index:'actionCurrent',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'correspondingPeriod',index:'correspondingPeriod',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'actionTimeA',index:'actionTimeA',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'speedA',index:'speedA',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'distanceA',index:'distanceA',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'superDistanceA',index:'superDistanceA',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'clearanceA',index:'clearanceA',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'boundA',index:'boundA',width:20, height:60, editable:false,edittype:'text'},
						{name:'actionCurrent1',index:'actionCurrent1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'correspondingPeriod1',index:'correspondingPeriod1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'actionTimeA1',index:'actionTimeA1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'speedA1',index:'speedA1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'distanceA1',index:'distanceA1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'superDistanceA1',index:'superDistanceA1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'clearanceA1',index:'clearanceA1',width:20, height:60, sortable:false,editable:false,edittype:'text'},
						{name:'ricochetA1',index:'ricochetA1',width:20, height:60,sortable:false, editable:false,edittype:'text'},
						{name:'overshootA1',index:'overshootA1',width:20, height:60,sortable:false, editable:false,edittype:'text'},
						{name:'startTime',index:'startTime', width:40, height:60,sortable:false,
							   editable: false,				   
							   sorttype:"date",
							    editoptions:{
							        size:"30",maxlength:"30",
							          dataInit: function (element) {
		                                $('#element').datepicker({
		                                	changeMonth: true,  
		                                    changeYear: true,  
		                                    dateFormat: "yy-mm-dd hh:mm:ss"  
		                                    
		                                }); 
		                            }	 
						        },
						        unformat:pickDate},
						        
						 {name:'endTime',index:'endTime', width:40, height:60,
									   editable: false,				   
									   sorttype:"date",
									    editoptions:{
									        size:"30",maxlength:"30",
									          dataInit: function (element) {
				                                $('#element').datepicker({
				                                	changeMonth: true,  
				                                    changeYear: true,  
				                                    dateFormat: "yy-mm-dd hh:mm:ss"  
				                                    
				                                }); 
				                            }	 
								        },
								        unformat:pickDate}
					], 
				
			
					viewrecords : true,
					rowNum:10,
					rowList:[10,20,30],
					pager : pager_selector,					
					//pgbuttons:false,
					altRows: true,
					//toppager: true,
					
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
					},
					/***form edit 时，提交给后台的url,不是编辑页面***/
					editurl:"<%=request.getContextPath()%>/qc/ajaxUpdateBreakerCharactersTest.ef",
			        cellEdit:true, /***单元格可以编辑***/
			        /***单元格编辑时，提交的URL，不是编辑页面*/
			        cellurl:"<%=request.getContextPath()%>/qc/ajaxUpdateBreakerCharactersTestCell.ef",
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
								    code:$("#breakerCharactersTestCodeId").val().toUpperCase(),
		                 	    	orderCode:$("#orderCodeId").val().toUpperCase(),
		                 	    	result: $("#resultId").val(),
		                     	    startIndex:0,
		                     	    orderProperty:index,
		                     	    orderAsc	:sortorder,   
		                     	    rowsPerPage: rowNum
		                  	     }});   
		                	  $("#grid-table").jqGrid("setGridParam", {
		                		url : "<%=request.getContextPath()%>/qc/ajaxSearchBreakerCharactersTestList.ef",  
		              			datatype : "json",
		              			search : true,
		              			mtype : "post"
		              		     }).trigger("reloadGrid");
							  return false;
			            },
			            
			            beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
							  //Message.showWarning('before submit cell :'+rowid);
							  var newurl =  "<%=request.getContextPath()%>/basdict/ajaxUpdateBreakerCharactersTestCell.ef?property="+cellname;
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
                    	  code:$("#breakerCharactersTestCodeId").val().toUpperCase(),
               	    	  orderCode:$("#orderCodeId").val().toUpperCase(),
               	    	   result: $("#resultId").val(),
                     	    startIndex:recordIndexToSearch,
                     	    rowsPerPage: rowNum,
                     	    orderProperty:sortname,
                    	    orderAsc	:sortorder   
                  	     }});   
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchBreakerCharactersTestList.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		     }).trigger("reloadGrid");
                	    return false;
                     /***end trigger***/
                        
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
			
			  /****配置翻页行显示****/
			  /***** jQuery("#grid_id").navGrid('#gridpager',{parameters},prmEdit, prmAdd, prmDel, prmSearch, prmView);   **/
				//navButtons
				jQuery(grid_selector).jqGrid('navGrid',pager_selector,
					{ 	//navbar options
					    add: true,
					    addtext:'新增',
					    addtitle:'新增',
					    addicon : 'icon-plus-sign purple',
					    addfunc:addEditDialog,
					    
						edit: true,
						edittitle:'编辑', /**光标经过时的显示**/
						edittext:'编辑',/***图标上文字*/						 
						editicon : 'icon-pencil blue',
						editfunc:openEditDialog,
						
						
						
						view: false,
						viewicon : 'icon-zoom-in grey',
						viewtext:'查看',
						
						del: true,
						delicon : 'icon-trash red',
						deltext:'删除',
						search: false,
						searchtext:'查找',
						searchicon : 'icon-search orange',
						refresh: false,
						refreshtext:'刷新',
						refreshicon : 'icon-refresh green',
						delfunc:openDeleteDialog /***删除时调用函数,可以用***/
						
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
						  url:"<%=request.getContextPath()%>/qc/ajaxDeleteBreakerCharactersTestes.ef",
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
			            	  return { id: postdata.id, oper: postdata.oper, breakerCharactersTestId:Ids };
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
				)
			
			
				
				function style_edit_form(form) {
			
			
					//update buttons classes
					var buttons = form.next().find('.EditButton .fm-button');
					buttons.addClass('btn btn-sm').find('[class*="-icon"]').remove();//ui-icon, s-icon
					buttons.eq(0).addClass('btn-primary').prepend('<i class="icon-ok"></i>');
					buttons.eq(1).prepend('<i class="icon-remove"></i>')
					
					buttons = form.next().find('.navButton a');
					buttons.find('.ui-icon').remove();
					buttons.eq(0).append('<i class="icon-chevron-left"></i>');
					buttons.eq(1).append('<i class="icon-chevron-right"></i>');		
				}
			
				function style_delete_form(form) {
					var buttons = form.next().find('.EditButton .fm-button');
					buttons.addClass('btn btn-sm').find('[class*="-icon"]').remove();//ui-icon, s-icon
					buttons.eq(0).addClass('btn-danger').prepend('<i class="icon-trash"></i>');
					buttons.eq(1).prepend('<i class="icon-remove"></i>')
				}
				
				function style_search_filters(form) {
					form.find('.delete-rule').val('X');
					form.find('.add-rule').addClass('btn btn-xs btn-primary');
					form.find('.add-group').addClass('btn btn-xs btn-success');
					form.find('.delete-group').addClass('btn btn-xs btn-danger');
				}
				function style_search_form(form) {
					var dialog = form.closest('.ui-jqdialog');
					var buttons = dialog.find('.EditTable')
					buttons.find('.EditButton a[id*="_reset"]').addClass('btn btn-sm btn-info').find('.ui-icon').attr('class', 'icon-retweet');
					buttons.find('.EditButton a[id*="_query"]').addClass('btn btn-sm btn-inverse').find('.ui-icon').attr('class', 'icon-comment-alt');
					buttons.find('.EditButton a[id*="_search"]').addClass('btn btn-sm btn-purple').find('.ui-icon').attr('class', 'icon-search');
				}
				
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
				        	Message.showNotify("成功删除",1000);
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
	
			 var dialog = $( "#edit_breakerCharactersTest_dialog" ).removeClass('hide').dialog({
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
		 var currentRowNum =10;
	     var currentSortname;
		 var currentSortorder;
		 var currentCurpagenum=0 ;
	     function reloadDataGrid(){	    	 
	    	 startIndex=(currentCurpagenum-1)*currentRowNum;
				dataTableList.jqGrid('setGridParam', { postData: {
					orderProperty:currentSortname,
	      	    	orderAsc	: currentSortorder,
	          	   startIndex:startIndex,
	          	    rowsPerPage:currentRowNum
	       	     }});   
		    	 dataTableList.jqGrid("setGridParam", {
	     		url : "<%=request.getContextPath()%>/qc/ajaxSearchBreakerCharactersTestList.ef",  
	   			datatype : "json",
	   			search : true,
	   			mtype : "post"
	   		     }).trigger("reloadGrid");
	     }
	     function formatResult(cellvalue, options, rowObject){
				if(cellvalue==1){
					return "是";
				}else{
					return "否";
				}
			}
	     function  jpgViewLink(cellvalue, options, rowObject){
	    	 
	    	 var func="onclick=openViewJpgDialog('"+rowObject.code+"')";
		        
		        return "<div><a href='#'  title='合分闸图形'  "+func+ "  id=cust_jpg_link"+cellvalue+"  class='glyphicon glyphicon-picture' >"+rowObject.code+"</a></div>";
		    
	    	 
	     }
	     var jpgViewDialog;
	     function openViewJpgDialog(productCode){
	    	 jpgViewDialog = $( "#jpgViewDialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: "合分闸图形",
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 800,maxWidth:2000,minHeight:800,minWidth:1000,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								jpgViewDialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
					},
				   beforeClose: function( event, ui ){
					   //Message.showWarning('before exit');//关闭前 
					   //reloadDataGrid();
				   }
				}); 
	           $( "#jpgViewDialog" ).load('<%=request.getContextPath()%>/qc/breakerCharactersTestViewJpg.ef',{productCode:productCode}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	     }
		 function quickLink(cellvalue, options, rowObject){
				//Message.showWarning(rowObject.userId)
		        //return "<a href = '" + url_pre +  rowObject['query_link']+"'>" + cellvalue + "</a>";
		        //var func="Message.showWarning('click me')";
		        var func="onclick=openCustEditDialog("+rowObject.id+")";
		        var deletefunc="onclick=openCustDeleteDialog("+rowObject.id+")";
		        return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
		    }
		    var edit_dialog; 
		    function openEditDialog(){
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				openCustEditDialog(gr);
		    }
		    function addEditDialog(){
				openCustEditDialog();
		    }
		    var edit_breakerCharactersTest_dialog;
			function openCustEditDialog(cellvalue){
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				
				edit_breakerCharactersTest_dialog = $( "#edit_breakerCharactersTest_dialog" ).removeClass('hide').dialog({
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
								//$("#edit_user_dialog").dialog( "close" );
								//$(this).dialog( "destroy" );
								edit_breakerCharactersTest_dialog.dialog('close');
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
	           $( "#edit_breakerCharactersTest_dialog" ).load('<%=request.getContextPath()%>/qc/breakerCharactersTestEdit.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	         
				
			}
			var delete_breakerCharactersTest_dialog;
			function openDeleteDialog(){
				/***单选**/
				//var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				/***多选**/
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selarrrow');
				//Message.showWarning("reday to delete :"+gr);
				openCustDeleteDialog(gr);
			}
			function openCustDeleteDialog(cellvalue){
				$('#id_to_delete').val(cellvalue);
				delete_breakerCharactersTest_dialog = $( "#delete_breakerCharactersTest_dialog" ).removeClass('hide').dialog({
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
								delete_breakerCharactersTest_dialog.dialog("close");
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
				$('#delete_confirm_btn').click(function(){
					//Message.showWarning('to delete:'+$('#id_to_delete').val());
					deleteBreakerCharactersTest($('#id_to_delete').val());
					
				});
				$('#delete_cancel_btn').click(function(){
					//$('#delete_user_dialog').addClass('hide');
					//$(".ui-dialog-title").addClass("hide");
					delete_breakerCharactersTest_dialog.dialog('close') ;
					//$('div[aria-describedby=delete_user_dialog]').dilaog('close');
					 
				});
			    
			});
			
			function deleteBreakerCharactersTest(breakerCharactersTestId){
				
				var actionUrl = "<%=request.getContextPath()%>/qc/ajaxDeleteBreakerCharactersTestes.ef";
				var params = {  
				        "breakerCharactersTestId" : breakerCharactersTestId  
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
			        	Message.showNotify("成功删除",1000);
			        	 jQuery("#grid-table").delRowData(selRow); /***在页面删除***/
			        }  
			    });  
			};

		</script>
		<script   type="text/javascript">
		 jQuery(function($){
				$("#exportAllDataToexcel").on('click', function(e){
					$('#breakerCharactersTestCode_1').val($("#breakerCharactersTestCodeId").val());
					$("#breakerCharactersTestNameEn_1").val($("#breakerCharactersTestNameEnId").val());
					$("#breakerCharactersTestNameCn_1").val($("#breakerCharactersTestNameCnId").val());				
					var actionUrl= "<%=request.getContextPath()%>/qc/exportBreakerCharactersTestListToExcel.ef";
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
						
						$('#breakerCharactersTestCode_1').val($("#breakerCharactersTestCodeId").val());
						$("#breakerCharactersTestNameEn_1").val($("#breakerCharactersTestNameEnId").val());
						$("#breakerCharactersTestNameCn_1").val($("#breakerCharactersTestNameCnId").val());					
						var actionUrl= "<%=request.getContextPath()%>/qc/exportBreakerCharactersTestListToPDF.ef";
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
					$('#breakerCharactersTestCode_1').val($("#breakerCharactersTestCodeId").val());
					$("#breakerCharactersTestNameEn_1").val($("#breakerCharactersTestNameEnId").val());
					$("#breakerCharactersTestNameCn_1").val($("#breakerCharactersTestNameCnId").val());				
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/qc/exportBreakerCharactersTestCurrentListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					$('#exportForm').submit();					
				});
			});
			
			
			
			jQuery(function($){
				$("#exportCuurentPageDataToPDF").on('click', function(e){
					
					$('#breakerCharactersTestCode_1').val($("#breakerCharactersTestCodeId").val());
					$("#breakerCharactersTestNameEn_1").val($("#breakerCharactersTestNameEnId").val());
					$("#breakerCharactersTestNameCn_1").val($("#breakerCharactersTestNameCnId").val());		
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/qc/exportBreakerCharactersTestCurrentListToPDF.ef";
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
					 var actionUrl= "<%=request.getContextPath()%>/qc/ajaxUploadBreakerCharactersTestList.ef";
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
					if(filetype.indexOf('excel')<0){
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
</body>
</html>