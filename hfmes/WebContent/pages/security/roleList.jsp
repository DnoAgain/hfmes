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
 <script>
 $(document).ready(function(){
	 //$("#sidebar").hide();
	 $("#assignRoleMenu_Dialog").hide();
	 $( "#configuration_Dialog" ).hide();
	 $("#edit_productPlanDetail_dialog").hide();
	 $("#upload_dialog").hide();
	 $("#delete_productPlan_dialog").hide();
	 $("#otherPictureDialog").hide();
	 $("#GGDialog").hide();
	 $("#BWLDialog").hide();
	 $("#div_dadcode").hide();
	 $("#edit_role_dialog").hide();
	 $("#delete_role_dialog").hide();
	 $("#assignRoleMenu_Dialog").hide();
	 $("#dialog-message").hide();
 });
 
 $(function(){
	 $('#security_menu_group').addClass('open');
	 $('#security_menu_group').addClass('active');
 	 $('#roleMenuItem').addClass('active');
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
		         
		       <!-- 主画面 --> 
		          <div class="row" >
		             
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						       <%@include file="roleListHeader.jsp"%> 
						        <%@include file="roleSearch.jsp"%> 
						    </div>
						    <div class="col-xs-12">
						           <!-- -开始填写页面 -->
						             <table id="grid-table"></table>

								    <div id="grid-pager"></div>
								   
						           <!-- 填写页面结束 -->
						    </div>
						  
						 </div>
						  <div id="edit_role_dialog" class="hide" ></div>
						  <div id="assignRoleMenu_Dialog" class="hide" >
                          <IFRAME  ID="workflowFrame" Name="workflowFrame"   width="100%"  height="600px">
                          </IFRAME></div>
                          
                          <div id="delete_role_dialog" class="hide  " >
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
                         
                          
						  
						  <div id='test'>
						               <div>
                                                 <!-- <a href="#" id="id-btn-dialog1" class="btn btn-purple btn-sm">Modal Dialog</a> -->
                                                 <%-- <form id='exportForm'>                                                
                                               
                                                   <input type='hidden' name='roleCode' id='roleCode_1' >
                                                   <input type='hidden' name='roleNameEn' id='roleNameEn_1'>
                                                   <input type='hidden' name='roleNameCn' id='roleNameCn_1'> 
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
                                                  
                                                 
                                                  <div id="dialog-message" class="hide" >
													<p>
														这是错的吗？
													</p>
		
													<div class="hr hr-12 hr-double"></div>
		
													<p>
														模式对话框详细信息？
													</p>
										        </div><!-- #dialog-message -->
                                                
                                              
                                         </div>   
						    </div>
		       </div>
		  </div>
	</div>
 </div>
 
 
 <script type="text/javascript">
           var $path_base = "";
			jQuery(function($) {
				var grid_selector = "#grid-table";
				var pager_selector = "#grid-pager";
			
				jQuery(grid_selector).jqGrid({
					url :"<%=request.getContextPath()%>/security/ajaxSearchRoleList.ef",
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:[ '编辑',
					          '权限',
					          '<spring:message code='Label.code'/>',
					          '<spring:message code='Label.chineseName'/>',
					          '<spring:message code='Label.englishName'/>'],
					colModel:[
						
						
						{name:'roleId',index:'roleId', hidden:false, width:20, height:0,key:true, formatter:editOrDeleteLink},						
						{name:'roleCode',index:'roleCode', hidden:false, sortable:false, width:20, height:0,key:true,formatter:assignLink},
						{name:'roleCode',index:'roleCode', width:60, height:60,sorttype:"int", editable: false,edittype:'text'},
						{name:'roleNameCn',index:'roleNameCn',width:90, height:60, editable:false,edittype:'text'},
						{name:'roleNameEn',index:'roleNameEn', width:150, height:60,editable: false,edittype:'text',editoptions:{size:"20",maxlength:"30"}}
					], 
			
					viewrecords : true,
					rowNum:10,
					rowList:[10,20,30],
					pager : pager_selector,					
					//pgbuttons:false,
					altRows: true,
					//toppager: true,
					
					multiselect: false, /***禁止多选***/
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
					editurl:"<%=request.getContextPath()%>/security/ajaxUpdateRole.ef",
			        cellEdit:true, /***单元格可以编辑***/
			        /***单元格编辑时，提交的URL，不是编辑页面*/
			        cellurl:"<%=request.getContextPath()%>/basdict/ajaxUpdateDataTypeCell.ef",
			        cellsubmit:"remote",
					caption: "角色查询列表",		
			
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
								  roleCode:$("#roleCodeId").val(),
		                   		  roleNameEn: $("#roleNameEnId").val(),
		                   		  roleNameCn:$("#roleNameCnId").val(),
		                     	    startIndex:0,
		                     	    orderProperty:index,
		                     	    orderAsc	:sortorder,   
		                     	    rowsPerPage: rowNum
		                  	     }});   
		                	  $("#grid-table").jqGrid("setGridParam", {
		                		url : "<%=request.getContextPath()%>/security/ajaxSearchRoleList.ef",  
		              			datatype : "json",
		              			search : true,
		              			mtype : "post"
		              		     }).trigger("reloadGrid");
							  return false;
			            },
			            
			            beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
							  //alert('before submit cell :'+rowid);
							  var newurl =  "<%=request.getContextPath()%>/basdict/ajaxUpdateDataTypeCell.ef?property="+cellname;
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
                    	  roleCode:$("#roleCodeId").val(),
                   		  roleNameEn: $("#roleNameEnId").val(),
                   		  roleNameCn:$("#roleNameCnId").val(),
                     	    startIndex:recordIndexToSearch,
                     	    rowsPerPage: rowNum,
                     	    orderProperty:sortname,
                    	    orderAsc	:sortorder   
                  	     }});   
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/security/ajaxSearchRoleList.ef",  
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
				  
				  
             //列排序事件，向server传值，值为当前的页数
               //jQuery("#gridTable").jqGrid('setGridParam',{page:$('#XtoPage').val()});
          
				//switch element when editing inline
				function aceSwitch( cellvalue, options, cell ) {
					setTimeout(function(){
						$(cell) .find('input[type=checkbox]')
								.wrap('<label class="inline" />')
							.addClass('ace ace-switch ace-switch-5')
							.after('<span class="lbl"></span>');
					}, 0);
				}
				//enable datepicker
				/***返回数据到后台，比如显示货币带$，返回后台不用$' **/
				function pickDate( cellvalue, options, cell ) {
					//setTimeout(function(){
					//	$(cell) .find('input[type=text]').datepicker({format:'yyyy-mm-dd' , autoclose:true}); 
					//}, 0);
					/*setTimeout(function(){
						$(cell) .find('input[name=updateDatetime]').datepicker({format:'yyyy-mm-dd' , autoclose:true});
					},0);
					*/
				}
			
			  /****配置翻页行显示****/
			  /***** jQuery("#grid_id").navGrid('#gridpager',{parameters},prmEdit, prmAdd, prmDel, prmSearch, prmView);   **/
				//navButtons
				jQuery(grid_selector).jqGrid('navGrid',pager_selector,
					{ 	//navbar options
					    add: true,
					    addtext:'新增',
					    addtitle:'新增角色',
					    addicon : 'icon-plus-sign purple',
					    addfunc:addEditDialog,
					    
						edit: false,
						edittitle:'编辑角色', /**光标经过时的显示**/
						edittext:'编辑',/***图标上文字*/						 
						editicon : 'icon-pencil blue',
						
						
						
						view: false,
						viewicon : 'icon-zoom-in grey',
						viewtext:'查看',
						
						del: false,
						delicon : 'icon-trash red',
						deltext:'删除',
						
						search: false,
						searchtext:'查找',
						searchtitle:'复杂查询',
						searchicon : 'icon-search orange',
						refresh: false,
						refreshtext:'刷新',
						refreshicon : 'icon-refresh green'
						//delfunc:openDialog4Deleting /***删除时调用函数,可以用***/
						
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
						 url:"<%=request.getContextPath()%>/security/ajaxDeleteRoles.ef",
			              mtype: 'post',
			              serializeDelData: function (postdata) {		
			            	  /****直接从选择行里得到****/
			            	  //var selr = jQuery('#grid-table').jqGrid('getGridParam','selarrrow');
			            	  /****也可以从postdata中获取***/
			            	  var selr= postdata.id.split(",");			            	  
			            	  var Ids='';
			            	  if(selr.length) {
			            		  for(var i=0;i<selr.length;i++)
			            		  {			            		  
			            		     var myrow = jQuery('#grid-table').jqGrid('getRowData',selr[i]);
			            		     if(Ids.length>0){ Ids= Ids+",";}
			            		     Ids= Ids + myrow.roleId; 
			            		    // alert("'rowid:"+myrow.rowid);
			            		  }
			            	  }
			                 
			               
			            	  return { id: postdata.id, oper: postdata.oper, roleId:Ids };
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
					//enable datepicker on "sdate" field and switches for "stock" field
			        /*form.find('input[name=updateDatetime]').datepicker({format:'yyyy-mm-dd' , autoclose:true})
						.end().find('input[name=stock]')
							  .addClass('ace ace-switch ace-switch-5').wrap('<label class="inline" />').after('<span class="lbl"></span>'); */
			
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
			
			
			
				//it causes some flicker when reloading or navigating grid
				//it may be possible to have some custom formatter to do this as the grid is being created to prevent this
				//or go back to default browser checkbox styles for the grid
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
				
				
				
				function assignLink(cellvalue, options, rowObject){
					   
			       //  var func="onclick=openAssignDialog('"+rowObject.roleCode+"')";
			         var func="onclick=openAssignDialog('"+rowObject.roleCode+"','"+rowObject.roleNameCn+"')";
			        return "<div align='center'><a href='#'  title='edit'  "+func+ "  id='cust_eidt_link"+cellvalue+"' >权限</a></div>";
			      
			    }
				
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
	
			var dialog = $( "#dialog-message" ).removeClass('hide').dialog({
				modal: true,
				title: "<div class='widget-header widget-header-small'><h4 class='smaller'><i class='icon-ok'></i> Warning </h4></div>",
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
		});
			
			 jQuery(function($){
				$("#exportAllDataToexcel").on('click', function(e){
					$('#roleCode_1').val($("#roleCodeId").val());
					$("#roleNameEn_1").val($("#roleNameEnId").val());
					$("#roleNameCn_1").val($("#roleNameCnId").val());				
					var actionUrl= "<%=request.getContextPath()%>/security/exportRoleListToExcel.ef";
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
						
						$('#roleCode_1').val($("#roleCodeId").val());
						$("#roleNameEn_1").val($("#roleNameEnId").val());
						$("#roleNameCn_1").val($("#roleNameCnId").val());			
						var actionUrl= "<%=request.getContextPath()%>/security/exportRoleListToPDF.ef";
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
					$('#roleCode_1').val($("#roleCodeId").val());
					$("#roleNameEn_1").val($("#roleNameEnId").val());
					$("#roleNameCn_1").val($("#roleNameCnId").val());
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/security/exportRoleCurrentListToExcel.ef";
					$('#exportForm').attr("action",actionUrl);
					$('#exportForm').submit();					
				});
			});
			
			
			
			jQuery(function($){
				$("#exportCuurentPageDataToPDF").on('click', function(e){
					
					$('#roleCode_1').val($("#roleCodeId").val());
					$("#roleNameEn_1").val($("#roleNameEnId").val());
					$("#roleNameCn_1").val($("#roleNameCnId").val());	
					$('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
					var currentpage= $('#grid-table').getGridParam('page');
					var rowPage=$('#rowsPerPage_1').val();					
					var startindex= (currentpage-1)*rowPage;
					$('#startIndex_1').val(startindex);
					 
					var sortname = $('#grid-table').getGridParam('sortname');
					var sortorder = $('#grid-table').getGridParam('sortorder');
					$('#orderProperty_1').val(sortname);
					$('#orderAsc_1').val(sortorder);
					var actionUrl= "<%=request.getContextPath()%>/security/exportRoleCurrentListToPDF.ef";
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
					
					 var actionUrl= "<%=request.getContextPath()%>/security/ajaxUploadRoleList.ef";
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
			
			
			var currentRowNum =10;//=$("#grid-table").jqGrid('getGridParam','rowNum');
		     var currentSortname;//=$("#grid-table").jqGrid('getGridParam','sortname');
			 var currentSortorder;//= $("#grid-table").jqGrid('getGridParam','sortorder');
			 var currentCurpagenum=0 ;//$("#grid-table").jqGrid('getGridParam','page');  
		     function reloadDataGrid(){	    
		    	 var dataTableList= $("#grid-table");
		    	 startIndex=(currentCurpagenum-1)*currentRowNum;				
		    	 dataTableList.jqGrid('setGridParam', { postData: {
						orderProperty:currentSortname,
		      	    	orderAsc	: currentSortorder,
		          	    startIndex:startIndex,
		          	    rowsPerPage:currentRowNum	          	 
		       	     }});   
		    	 dataTableList.jqGrid("setGridParam", {
		     		url : "<%=request.getContextPath()%>/security/ajaxSearchRoleList.ef",  
		   			datatype : "json",
		   			search : true,
		   			mtype : "post"
		   		     }).trigger("reloadGrid");
			    	 return false; 
	     	  
	     	  
		     }
			
			function editOrDeleteLink(cellvalue, options, rowObject){
				
		        var func="onclick=openCustEditDialog("+rowObject.roleId+")";
		        var deletefunc="onclick=openCustDeleteDialog("+rowObject.roleId+")";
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
		    var edit_role_dialog;
			function openCustEditDialog(cellvalue){
				
				
				var dataTableList= $("#grid-table");
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	    currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				if(isNaN(cellvalue)) titleText='新增角色';
				else titleText='编辑角色';
				edit_role_dialog = $( "#edit_role_dialog" ).removeClass('hide').dialog({
					modal: true,		
					autoOpen:true,
					title: titleText,
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 500,maxWidth:800,minHeight:400,minWidth:600,
					buttons: [ 
						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							click: function() {
								
								edit_role_dialog.dialog('close');
							} 
						}
					],
					close: function(event, ui){
						reloadDataGrid();
						
					},
				   beforeClose: function( event, ui ){
					   //alert('before exit');//关闭前 
					   //reloadDataGrid();
				   }
				}); 
	           $( "#edit_role_dialog" ).load('<%=request.getContextPath()%>/security/roleEdit.ef',{id:cellvalue}, function(){
					 
				 });
	           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	         
				
			}		
	     var  assignRightDialog; 		
         function openAssignDialog(cellvalue, roleNameCn){
			 //alert(cellvalue);	
			
        	 assignRightDialog = $( "#assignRoleMenu_Dialog" ).removeClass("hide").dialog({
					modal: true,		
					autoOpen:true,					
					title: "分配权限("+cellvalue+roleNameCn+")",
					title_html: true,
					closeOnEscape:true, /**esc key for exit **/
					closeText: '<spring:message code='Button.quit'/>',
					maxHeight: 800,maxWidth:600,minHeight:600,minWidth:600,
					//close : function() {		
						//$( "#assignRoleMenu_Dialog" ).html("");/**OK***/
						
						
						//$( "#assignRoleMenu_Dialog" ).detach();/**OK***/
						//$( "#assignRoleMenu_Dialog" ).empty();/**OK***/
						
						//$("#assignRoleMenu_Dialog" ).dialog("close");
						
						
                    //},
					
				}); 
        	    
        	    $("#workflowFrame").attr("src","<%=request.getContextPath()%>/security/menuByRole.ef?roleCode="+cellvalue);
               
	            $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	         
				
			}
		
         var delete_role_dialog;
			function openCustDeleteDialog(cellvalue){
				
				var dataTableList= $("#grid-table");
				currentRowNum=dataTableList.jqGrid('getGridParam','rowNum');
		    	currentSortname=dataTableList.jqGrid('getGridParam','sortname');
				currentSortorder= dataTableList.jqGrid('getGridParam','sortorder');
				currentCurpagenum = dataTableList.jqGrid('getGridParam','page');  
				$('#id_to_delete').val(cellvalue);
				delete_role_dialog = $( "#delete_role_dialog" ).removeClass('hide').dialog({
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
								
								delete_role_dialog.dialog("close");
							} 
						}
					],
					close: function(event, ui){
						delete_role_dialog.dialog("close");
						reloadDataGrid();
					},
				}); 
				$(".ui-dialog-title").addClass("ems-dialog-title");
				$(".ui-dialog-title").append("<i class='icon-warning-sign red' />删除提示");
	           
			}
			jQuery(function($){
				$('#delete_confirm_btn').click(function(){
					//alert('to delete:'+$('#id_to_delete').val());
					deleteRole($('#id_to_delete').val());
					
				});
				$('#delete_cancel_btn').click(function(){
					
					delete_role_dialog.dialog('close') ;
					
					 
				});
			    
			});
			
			function deleteRole(roleId){
				
				var actionUrl = "<%=request.getContextPath()%>/security/ajaxDeleteRoles.ef";
				var params = {  
				        "roleId" : roleId  ,
				        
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
			        success : function() {  
			        	Message.showNotify("成功删除",1000);
			        	delete_role_dialog.dialog('close') ;
			        	// jQuery("#grid-table").delRowData(selRow); /***在页面删除***/
			        	 
			        }  
			    });  
			};
			

		</script>
</body>
</html>