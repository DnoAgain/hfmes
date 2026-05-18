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
 	 $('#qc_category_menu').addClass('active');
 	 
 }); 
 </script>
</head>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 <%@include file="/common/screen.jsp"%> 
 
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
		          <%@include file="qcCategoryListHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		             <!--<div class="page-header">
							<h1>
								质量检测
								<small>
									<i class="icon-double-angle-right"></i>
								质检问题目录
								</small>
							</h1>
						</div>-->
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						        <%@include file="qcCategorySearch.jsp"%> 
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
                                               
                                                   <input type='hidden' name='qcCategoryCode'   id='qcCategoryCode_1' >
                                                   <input type='hidden' name='qcCategoryNameEn' id='qcCategoryNameEn_1'>
                                                   <input type='hidden' name='qcCategoryNameCn' id='qcCategoryNameCn_1'> 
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
                                                <div id="edit_qcCategory_dialog" class="hide" >
										        </div><!-- #edit dialog-message -->
										         <div id="delete_qcCategory_dialog" class="hide  " >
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
												     	  <div id='deleteWarningMessage'></div>								
													
										        </div><!-- #edit dialog-message -->
                                                
                                              
                                         </div>   
						    </div>
		       </div>
		  </div>
	</div>
 </div>
 
 
 <script type="text/javascript">
           var $path_base = "";
            var dataTableList;
			jQuery(function($) {
			    dataTableList= $("#grid-table");
				var grid_selector = "#grid-table";
				var pager_selector = "#grid-pager";
				jQuery(grid_selector).jqGrid({
					url :"<%=request.getContextPath()%>/qc/ajaxSearchQcCategoryList1.ef",
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:['<spring:message code='Label.Edit'/>',
					          '<spring:message code='Label.code'/>',
					          '显示顺序',
					          '中文说明',
					          '英文说明'],
					colModel:[
						{name:'id',index:'id', jsonmap:'id', hidden:false, width:10, height:60,key:false,editable:false,formatter:quickLink},
						{name:'code',index:'code', jsonmap:'code', width:20, height:60, sorttype:"int", editable: false,edittype:'text'},
						{name:'seqIndex',index:'seqIndex', jsonmap:'seqIndex', width:10, height:60, sorttype:"int", editable: false,edittype:'text'},
						
						{name:'nameCn',index:'nameCn',width:40, height:60, editable:false,edittype:'text'},
						{name:'nameEn',index:'nameEn',width:90, height:60, editable:false,edittype:'text'}
						
					], 
			
					viewrecords : true,
					rowNum:100,
					rowList:[100],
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
					editurl:"<%=request.getContextPath()%>/qc/ajaxUpdateQcCategory.ef",
			        cellEdit:true, /***单元格可以编辑***/
			        /***单元格编辑时，提交的URL，不是编辑页面*/
			        cellurl:"<%=request.getContextPath()%>/qc/ajaxUpdateQcCategoryCell.ef",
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
							  //alert('sorting:' + index +','+colindex +','+sortorder);
							 
							  
							  var rowNum= $("#grid-table").getGridParam('rowNum');
							  $("#grid-table").jqGrid('setGridParam', { postData: {
								    code:$("#qcCategoryCodeId").val(),
		                 	    	nameEn: $("#qcCategoryNameEnId").val(),
		                 	    	nameCn:$("#qcCategoryNameCnId").val(),
		                 	   	product:$("#airCategoryId").val(),
		                     	    startIndex:0,
		                     	    orderProperty:index,
		                     	    orderAsc	:sortorder,   
		                     	    rowsPerPage: rowNum
		                  	     }});   
		                	  $("#grid-table").jqGrid("setGridParam", {
		                		url : "<%=request.getContextPath()%>/qc/ajaxSearchQcCategoryList1.ef",  
		              			datatype : "json",
		              			search : true,
		              			mtype : "post"
		              		     }).trigger("reloadGrid");
							  return false;
			            },
			            
			            beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
							  //alert('before submit cell :'+rowid);
							  var newurl =  "<%=request.getContextPath()%>/basdict/ajaxUpdateQcCategoryCell.ef?property="+cellname;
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
                    	 //alert('change records of pages');
                    	 var rowSelect = $(".ui-pg-selbox");
                    	 var rowNum_new =rowSelect.val();                    	 
                    	 if(rowNum!= rowNum_new){
                    		// alert('should change row number');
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
                    	 // alert("next_grid-page:"+recordIndexToSearch+",rowNum:"+rowNum);
                    	  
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
					
					 // alert('sortname:'+sortname+',sortorder:'+sortorder);
                      $("#grid-table").jqGrid('setGridParam', { postData: {
                    	  code:$("#qcCategoryCodeId").val(),
               	    	  nameEn: $("#qcCategoryNameEnId").val(),
               	    	  nameCn:$("#qcCategoryNameCnId").val(),
               	   	product:$("#airCategoryId").val(),
                     	    startIndex:recordIndexToSearch,
                     	    rowsPerPage: rowNum,
                     	    orderProperty:sortname,
                    	    orderAsc	:sortorder   
                  	     }});   
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchQcCategoryList1.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		     }).trigger("reloadGrid");
                	    return false;
                     /***end trigger***/
                        
                      },
					/***add by clark 2022 **/
						   /***start subgrid **/
						    subGrid: true,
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
				                	    // var rowDatas = $("#grid-table").jqGrid('getRowData', row_id);
				                 },
				                	
				                 subGridRowExpanded: function(subgrid_id, row_id) { 
				                	
				                	       expandFirstSubGrid(subgrid_id, row_id);
				                        
				                    }  //
						 /**end subgrid ***/
					/***end by clark 2022 **/
			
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
						
						
						
						view: false ,
						
						search: true,
						searchtext:'复制',
						searchtitle:'复制',
						searchicon : 'icon-copy purple',
						searchfunc:openCopyDialog,
						
						del: true,
						delicon : 'icon-trash red',
						deltext:'删除',
						
						
						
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
						  url:"<%=request.getContextPath()%>/qc/ajaxDeleteQcCategoryes.ef",
			              mtype: 'post',
			              serializeDelData: function (postdata) {
			            	  var selr= postdata.id.split(",");
			            	  var Ids='';
			            	  if(selr.length) {
			            		  for(var i=0;i<selr.length;i++)
			            		  {	
			            		     if(Ids.length>0){ Ids= Ids+",";}
			            		     Ids= Ids + selr[i]; 
			            		    alert(Ids);
			            		  }
			            	  }
			            	  return { id: postdata.id, oper: postdata.oper, qcCategoryId:Ids };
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
		    	    { alert("test download");	}
			   });
			
			
				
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
					//alert(form.data);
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
					alert('test');
					var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
					alert(gr);
				       if( gr != null ){ 
				        if(confirm("确认删除该条记录?")){ 
				        	 var typeid =  jQuery("#grid-table").getCell(gr,3);
				        	 alert(typeid);
				        	 deleteRow(typeid,gr);				        	
				        }
				       }else{
				        info_dialog("删除","选择要删除的数据","确定"); 
				       }
				}  
				
				function deleteRow(userId,selRow){
					//alert("start delete row in datalist.jsp");
					var actionUrl = "<%=request.getContextPath()%>/security/ajaxDeleteUsers.ef";
					//alert(actionUrl);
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
				            //alert("系统ajax交互错误: " + textStatus);  
				            alert("操作不成功！");
				        },  
				        success : function() {  
				        	 alert("成功删除！");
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
				            alert("系统ajax交互错误: " + textStatus);  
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
	
			 var dialog = $( "#edit_qcCategory_dialog" ).removeClass('hide').dialog({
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
	    	 //document.location.reload();
	    	 
	    	startIndex=(currentCurpagenum-1)*currentRowNum;
			//alert("startindex="+startIndex);
			  
			dataTableList.jqGrid('setGridParam', { postData: {
      	    	code:$("#qcCategoryCodeId").val(),
                nameEn: $("#qcCategoryNameEnId").val(),
                nameCn:$("#qcCategoryNameCnId").val(),
      	    	orderProperty:currentSortname,
      	    	orderAsc	: currentSortorder,
          	    startIndex:startIndex,
          	    rowsPerPage:currentRowNum
       	     }});  
      	  
			dataTableList.jqGrid("setGridParam", {
     		   url : "<%=request.getContextPath()%>/qc/ajaxSearchQcCategoryList.ef",    
   			   datatype : "json",
   			   search : true,
   			   mtype : "post"
   		    }).trigger("reloadGrid");
     	    return false;
	     }
		 function quickLink(cellvalue, options, rowObject){
				//alert(rowObject.userId)
		        //return "<a href = '" + url_pre +  rowObject['query_link']+"'>" + cellvalue + "</a>";
		        //var func="alert('click me')";
		        var func="onclick=openCustEditDialog("+rowObject.id+")";
		        var deletefunc="onclick=openCustDeleteDialog("+rowObject.id+")";
		        return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
		    }
		    var edit_dialog; 
		    function openEditDialog(){
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				openCustEditDialog(gr);
		    }
		    function openCopyDialog(){
				var rowIdSelected =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				if(rowIdSelected==null){
    	    		alert("请选择!");
    	    		return;
    	    	}
				openCustCopyDialog(rowIdSelected);
			}
			function openCustCopyDialog(cellvalue){
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				edit_qcCategory_dialog = $( "#edit_qcCategory_dialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: "复制编辑",
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 800,maxWidth:1200,minHeight:800,minWidth:1000,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								edit_qcCategory_dialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
					},
				   beforeClose: function( event, ui ){

				   }
				}); 
	           $( "#edit_qcCategory_dialog" ).load('<%=request.getContextPath()%>/qc/qcCategoryCopy.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
			}
			
		    function addEditDialog(){
				openCustEditDialog();
		    }
			function openCustEditDialog(cellvalue){
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				edit_qcCategory_dialog = $( "#edit_qcCategory_dialog" ).removeClass('hide').dialog({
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
								edit_qcCategory_dialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
						//alert('will exit'); 关闭前
					},
				   beforeClose: function( event, ui ){
					   //alert('before exit');//关闭前 
					   //reloadDataGrid();
				   }
				}); 
	           $( "#edit_qcCategory_dialog" ).load('<%=request.getContextPath()%>/qc/qcCategoryEdit.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	         
				
			}
			var delete_qcCategory_dialog;
			function openDeleteDialog(){
				/***单选**/
				//var gr =  jQuery("#grid-table").jqGrid('getGridParam','selrow');
				/***多选**/
				var gr =  jQuery("#grid-table").jqGrid('getGridParam','selarrrow');
				//alert("reday to delete :"+gr);
				openCustDeleteDialog(gr);
			}
			function openCustDeleteDialog(cellvalue){
				$('#id_to_delete').val(cellvalue);
				delete_qcCategory_dialog = $( "#delete_qcCategory_dialog" ).removeClass('hide').dialog({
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
								delete_qcCategory_dialog.dialog("close");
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
					//alert('to delete:'+$('#id_to_delete').val());
					deleteQcCategory($('#id_to_delete').val());
					
				});
				$('#delete_cancel_btn').click(function(){
					//$('#delete_user_dialog').addClass('hide');
					//$(".ui-dialog-title").addClass("hide");
					delete_qcCategory_dialog.dialog('close') ;
					//$('div[aria-describedby=delete_user_dialog]').dilaog('close');
					 
				});
			    
			});
			
			function deleteQcCategory(qcCategoryId){
				
				var actionUrl = "<%=request.getContextPath()%>/qc/ajaxDeleteQcCategoryes.ef";
				var params = {  
				        "qcCategoryId" : qcCategoryId  
				    };  
				jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : params,  
			        user : "json",  
			        cache : false,  
			        error : function() {  
			            //alert("系统ajax交互错误: " + textStatus);  
			            alert("删除操作不成功！");
			        },  
			        success : function(data) {  
			        	 //alert("成功删除！");
			        	 //delete_qcCategory_dialog.dialog("close");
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
			        	   delete_qcCategory_dialog.dialog("close");
			        	   //jQuery("#grid-table").delRowData(selRow);
			          }  
			        	 
			        	 /***add new method ***/
			        }  
			    });  
			};

		</script>
		<script   type="text/javascript">
		 jQuery(function($){
				$("#exportAllDataToexcel").on('click', function(e){
					$('#qcCategoryCode_1').val($("#qcCategoryCodeId").val());
					$("#qcCategoryNameEn_1").val($("#qcCategoryNameEnId").val());
					$("#qcCategoryNameCn_1").val($("#qcCategoryNameCnId").val());				
					var actionUrl= "<%=request.getContextPath()%>/qc/exportQcCategoryListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					//alert('sort name='+sortname+",sortoder="+sortorder);
					$('#exportForm').submit();					
				});
			}); 
			
			 jQuery(function($){
					$("#exportAllDataToPDF").on('click', function(e){
						
						$('#qcCategoryCode_1').val($("#qcCategoryCodeId").val());
						$("#qcCategoryNameEn_1").val($("#qcCategoryNameEnId").val());
						$("#qcCategoryNameCn_1").val($("#qcCategoryNameCnId").val());					
						var actionUrl= "<%=request.getContextPath()%>/qc/exportQcCategoryListToPDF.ef";
						$('#exportForm').attr("action",actionUrl);
						
						var sortname = $('#grid-table').getGridParam('sortname');
						var sortorder = $('#grid-table').getGridParam('sortorder');
						$('#orderProperty_1').val(sortname);
						$('#orderAsc_1').val(sortorder);
						//alert('sort name='+sortname+",sortoder="+sortorder);
						$('#exportForm').submit();					
					});
				}); 
				
		
			
			jQuery(function($){
				$("#exportCuurentPageDataToexcel").on('click', function(e){
					$('#qcCategoryCode_1').val($("#qcCategoryCodeId").val());
					$("#qcCategoryNameEn_1").val($("#qcCategoryNameEnId").val());
					$("#qcCategoryNameCn_1").val($("#qcCategoryNameCnId").val());				
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/qc/exportQcCategoryCurrentListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					$('#exportForm').submit();					
				});
			});
			
			
			
			jQuery(function($){
				$("#exportCuurentPageDataToPDF").on('click', function(e){
					
					$('#qcCategoryCode_1').val($("#qcCategoryCodeId").val());
					$("#qcCategoryNameEn_1").val($("#qcCategoryNameEnId").val());
					$("#qcCategoryNameCn_1").val($("#qcCategoryNameCnId").val());		
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/qc/exportQcCategoryCurrentListToPDF.ef";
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
					// alert(document.getElementById("nextAddFiles").files.length);
					 //var formdata = new FormData();
					 //formdata.append("file", sampleFile);
					 var actionUrl= "<%=request.getContextPath()%>/qc/ajaxUploadQcCategoryList.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : uploadformdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            alert("上传操作不成功！");
				        },  
				        success : function(data) {
				        	 
				        	 $(data.failedUploadList).each(function(index,element){
				        		 //alert(element);				        		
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
					//alert(sampleFile.name);
					//alert(sampleFile.type); 
					//alert(sampleFile.size);
					if(sampleFile.size>1048576){
						alert("<spring:message code='upload.size.exceed'/>");
						return;
					}
					var filetype=sampleFile.type;
					if(filetype.indexOf('excel')<0){
						alert("<spring:message code='upload.filetype.wrong'/>");
						return;
				   }
					//文件大于一定大小，禁止上传
					/***解决多文件上传****/
					 var sampleFile = document.getElementById("nextAddFiles").files[0];
					uploadformdata.append("file", sampleFile);					
					//alert(sampleFile.lastModifiedDate);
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
            var categoryCode=rowDatas['code'];
          
            
            url="<%=request.getContextPath()%>/qc/searchQcItemListCategory.ef?categoryId="+row_id;
            

            $("#" + subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll table-striped'></table><div id='"+subgrid_pager_id+"' class='scroll'></div>"); 
            subgridAction= url;
           
            $("#" + subgrid_table_id).jqGrid({  
           	    url:subgridAction,
           	    caption:'子项目',
                datatype: "json", 
                multiselect: true,
                colNames:['<spring:message code='Label.Edit'/>',
			          '编码',
			          '显示顺序',
			          '中文描述',
			          '英文描述'
				          ],
				colModel:[{name:'id',index:'id', jsonmap:'id', hidden:false, width:20, height:60,key:false,editable:false,formatter:quickItemLink},
					{name:'code',index:'code', jsonmap:'code', width:25, height:60, sorttype:"int", editable: false,edittype:'text'},
					{name:'seqIndex',index:'seqIndex', jsonmap:'seqIndex', width:10, height:60, sorttype:"int", editable: false,edittype:'text'},
					{name:'nameCn',index:'nameCn',width:90, height:60, editable:false,edittype:'text'},
					{name:'nameEn',index:'nameEn',width:90, height:60, editable:false,edittype:'text'}
					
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
                rowNum: 200 ,
                rownumbers : true
                
           }); 
            /***set ring actions **/
            setQcItemListActions("#" + subgrid_table_id,"#"+subgrid_pager_id,row_id);
            /**end actions*/
       } 
		function setQcItemListActions(grid_selector,pager_selector,categoryId){
			//Message.showWarning("setringactions:"+planCode);
			var editEnable =true;
			/*** #grid_table_298_t,from 298 is plan id ** */
			planStatus=jQuery("#grid-table").jqGrid('getCell',categoryId,'status');
			
					
			jQuery(grid_selector).jqGrid('navGrid',pager_selector,
					{ 	//navbar options
					    add: editEnable,
					    addtext:'新增子项目',
					    addtitle:'新增',
					    addicon : 'icon-plus-sign purple',
					    addfunc:addQcItemEditDialog,
					    addParam:categoryId,
					    
						edit: false,
						
						search: false,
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
		
		function zeroIgnoreDisplay(cellvalue, options, rowObject){
			if(cellvalue==0){
				return "/";
			}else{
				return cellvalue;
			}
			
		}
		
		
		function quickItemLink(cellvalue, options, rowObject){
			
	        
	       
			/*if(planToExpandStatus=="<div>新建</div>"){*/
			
				var func="onclick=openCustEditQcItemDialog("+rowObject.id+")";
		        var deletefunc="onclick=openCustDeleteRingDialog("+rowObject.id+")";
		        
		        return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
		   
			
	       
	      }
		function addQcItemEditDialog(addParam){
			
			openCustEditQcItemDialog('',addParam);
	    }
		
		function openCustEditQcItemDialog(cellvalue,categoryId){
			currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
	    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
			currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
			currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
			edit_qcCategory_dialog = $( "#edit_qcCategory_dialog" ).removeClass('hide').dialog({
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
							edit_qcCategory_dialog.dialog('close');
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
           $( "#edit_qcCategory_dialog" ).load('<%=request.getContextPath()%>/qc/qcItemCategoryEdit.ef',{id:cellvalue,categoryId:categoryId}, function(){
				 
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
		/*$(function() { 
		$('td[id^="add_grid-table"]').click(function(e){
			Message.showWarning(e);
		});
		});*/
		</script>
</body>
</html>