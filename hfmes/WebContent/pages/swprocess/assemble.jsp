<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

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

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/plugins/jqgrid/css/ui.jqgrid.css" />
 

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script><%-- 
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script> --%>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>
<script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
<script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  
 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#process_menu_group').addClass('open');
	 $('#process_menu_group').addClass('active');
 	 $('#process_assemble_menu').addClass('active');
 });
 $(document).ready(function(){
		// //$('#contenttab a:first').tab('show');
		 $("#upload_dialog").hide();
		 $("#edit_productPlan_dialog").hide();
		 $("#delete_productPlan_dialog").hide();
		 $("#confirmMove_dialog").hide();
		 $("#confirmReturn_dialog").hide();
		 
	 });
 </script>
 
 
 
	<style>   
	
	.SelectBG{
     background-color:#ff0000;
    }  
     
    
    input[type="checkbox"]{
       
        zoom:200%;
       
    }
	</style>
	
	
</head>
<div id="assignRoleMenu_Dialog" class="hide" >
 
    <IFRAME  ID="steps" Name="departUserFrame"  FRAMEBORDER="0" SCROLLING="AUTO" width="100%"  height="600px">
                             </IFRAME>
  </div>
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
		          <%@include file="assembleHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		                <div class="col-xs-12">
						        <%@include file="assembleWork.jsp"%> 
						  </div>
		             
						<div class="row"><!-- 开始 -->
						    
						    <div class="col-xs-12">
						           <!-- -开始填写页面 -->
						             <table id="grid-table"></table>

								    <div id="grid-pager"></div>
								   
						           <!-- 填写页面结束 -->
						    </div>
						  
						</div>
						  <div id="configuration_Dialog" class="hide" ><IFRAME  ID="interFrame" Name="interFrame"  FRAMEBORDER="0" SCROLLING="AUTO" width="100%"  height="600px">
                             </IFRAME></div>
                           <div id="edit_productPlanDetail_dialog" class="hide" ><IFRAME  ID="detailFrame" Name="detailFrame"  FRAMEBORDER="0" SCROLLING="AUTO" width="100%"  height="600px">
                             </IFRAME></div>   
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
           dataTableList= $("#grid-table");
			jQuery(function($) {
				var grid_selector = "#grid-table";
				var pager_selector = "#grid-pager";
			
				jQuery(grid_selector).jqGrid({
					/*url:"<%=request.getContextPath()%>/switch/getProductBomPageByIPAddr.ef",*/
					postData: {
						serialCode:$("#productSerialCodeId").val(),
						rowsPerPage:200},
					rownumbers : true,
					datatype : "json", // 返回的数据类型
					mtype : "post", // 提交方式
					width : "auto", // 表格宽度					
					height: "100%",					
					colNames:[ 
					          'id',
					          '缺料',
					          '物料编码',	
					          '物料描述',
					          '数量',
					          '单位',
					          '必须扫码',
					          '受控料',
					          '扫码完成',
					          '扫码'
					          ],
					colModel:[	
                        {name:'id',index:'id',  jsonmap:'id', hidden:true, width:15, height:120, editable: false,sortale:false },  
                        {name:'inshort',index:'inshort', width:10, height:120, hidden:true,editable: false,sortale:false,formatter:shortofLink},
                        {name:'materialNo',index:'materialNo', width:20, height:120, editable: false,sortale:false},
						{name:'materialDescription',index:'materialDescription', width:50, height:120, editable: false,edittype:'text',sortale:false},
						
						{name:'requiredQty',index:'requiredQty',width:5, height:60, sortable:false,editable:false, align:'center'},
						{name:'bomUnit',index:'bomUnit',width:5, height:60, sortable:false,editable:false},
						{name:'scanneed',index:'scanneed',hidden:false,width:5, height:60, sortable:false,editable:false,formatter:displayYesNo, align:'center'},
						{name:'controlled',index:'controlled',hidden:true,width:10, height:60, sortable:false,editable:false,formatter:displayYesNo, align:'center'},
						{name:'scandiv',index:'scandiv',width:10, height:60, sortable:false,editable:false,align:'center'},
						{name:'scanbar',index:'scanbar',jsonmap:"serialSns",width:10, height:60, sortable:false,editable:false,align:'center'},
						
						], 
			
					viewrecords : true,
					rowNum:200,
					rowList:[200],
					pager : pager_selector,					
					//pgbuttons:false,
					altRows: true,
					//toppager: true,
					
					multiselect: false,
				
					//multikey: "ctrlKey", /***需要ctrl键按下，选择才有效***/
			        multiboxonly:true,
			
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
					editurl:"<%=request.getContextPath()%>/product/ajaxUpdateProductPlan.ef",
			        cellEdit:true, /***单元格可以编辑***/
			        /***单元格编辑时，提交的URL，不是编辑页面*/
			        cellurl:"<%=request.getContextPath()%>/product/ajaxUpdateProductPlanCell.ef",
			        cellsubmit:"remote",
					/* caption: "BOM 清单",	 */	
			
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
					   ondblClickRow: function(rowid,   iRow,  iCol,  e){ 
						  //**双击选择,可以用，暂时关闭***/
						  /* var rowd=$("#grid-table").getRowData(rowid);   
						  
						   if(rowd['qty']-rowd['workingQty']-rowd['completeQty']<1){
							   alert("该明细的加工任务已经领取完毕，请选择其他明细!");
							   return;
						   }
						   $("#productPlanCodeId").val(rowd['plan.code']);
						   $("#breakerCodeId").val(rowd['breakerCode']);
						   $('#orderCodeId').val(rowd['orderNo']);
						   
						   $("#breakerNameCnId").val(rowd['nameCn']);
						   $("#breakerNameEnId").val(rowd['nameEn']);
						   $("#planDetailId").val(rowd['id']);
						   
						   $('#productSerialCodeId').val(getproductCode());
						   */
						   
						 },
						
			            
					  
						onSortCol :function(index, colindex, sortorder)
			            {
							  //alert('sorting:' + index +','+colindex +','+sortorder);
							 
							  
							
							  
							  
							  var rowNum= $("#grid-table").getGridParam('rowNum');
							  $("#grid-table").jqGrid('setGridParam', { postData: {
								    serialCode:$("#productSerialCodeId").val(),  
		                     	    startIndex:0,
		                     	    orderProperty:index,
		                     	    orderAsc	:sortorder,   
		                     	    rowsPerPage: rowNum
		                  	     }});   
		                	  $("#grid-table").jqGrid("setGridParam", {
		                		url : "<%=request.getContextPath()%>/cabinet/getBomPageBySerialcode.ef",  
		              			datatype : "json",
		              			search : true,
		              			mtype : "post"
		              		     }).trigger("reloadGrid");
							  return false;
			            },
			            
			            beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
							  //alert('before submit cell :'+rowid);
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
                    	  serialCode:$("#productSerialCodeId").val(),  
                     	    startIndex:recordIndexToSearch,
                     	    rowsPerPage: rowNum,
                     	    orderProperty:sortname,
                    	    orderAsc	:sortorder   
                  	     }});   
                	  $("#grid-table").jqGrid("setGridParam", {
                		  url : "<%=request.getContextPath()%>/cabinet/getBomPageBySerialcode.ef",  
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
					    add: false,
					    addtext:'新增',
					    addtitle:'新增',
					    addicon : 'icon-plus-sign purple',
					    addfunc:"",
					    
						edit: false,
						edittitle:'编辑', /**光标经过时的显示**/
						edittext:'编辑',/***图标上文字*/						 
						editicon : 'icon-pencil blue',
						editfunc:"",
						
						search: false,
						searchtext:'查找',
						searchtitle:'查找',
						searchicon : 'icon-plus-sign purple',
						searchfunc:"",
												
						view: false,
						viewicon : 'icon-zoom-in grey',
						viewtext:'查看',
						
						del: false,
						delicon : 'icon-trash red',
						deltext:'删除',
						/* search: false,
						searchtext:'查找',
						searchicon : 'icon-search orange', */
						refresh: true,
						refreshtext:'刷新',
						refreshicon : 'icon-refresh green',
						
																		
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
			            		    alert(Ids);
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
				
				}
				
			
				//unlike navButtons icons, action icons in rows seem to be hard-coded
				//you can change them like this in here if you want
				function updateActionIcons(table) {
					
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
				
		


		});
			
			
			
			
			
	     function formateHHMM(cellvalue, options, rowObject){
	    	 var d1= cellvalue;
	    	 if(d1!=null && d1.length>16){
	    		 /**从0开始，返回16个字符**/
	    	    return d1.substr(0,16);
	    	 }else{
	    		 return "";
	    	 }
	    	
	    	 
	     }
		
	     function addCellAttr(rowId, val, rawObject, cm, rdata) {
	    	                    return "style='color:red'";
	    }
	     
	     function formateSpareQty(cellvalue, options, rowObject){
	    	 //alert(rowObject.qty-rowObject.completeQty);
	    	return  rowObject.qty-rowObject.completeQty-rowObject.workingQty;
	    	 
	     }
		
			
			
		function dispalyStatus(cellvalue, options, rowObject){
			if(cellvalue==0){
				return  "<div>新建</div>";
				
			}
			
			if(cellvalue==1){
				return  "<div>已下发</div>";
				
			}
			
			if(cellvalue==2){
				return  "<div>开始生产</div>";
				
			}
			
			if(cellvalue==3){
				return  "<div>已完成</div>";
				
			}
			if(cellvalue==4){
				return  "<div>已中止</div>";
				
			}
			
		}	
		
		function getproductCode_common(){
			var myDate = new Date();
			/* myDate.getYear();        //获取当前年份(2位)
			myDate.getFullYear();    //获取完整的年份(4位,1970-????)
			myDate.getMonth();       //获取当前月份(0-11,0代表1月)
			myDate.getDate();        //获取当前日(1-31)
			myDate.getDay();         //获取当前星期X(0-6,0代表星期天)
			myDate.getTime();        //获取当前时间(从1970.1.1开始的毫秒数)
			myDate.getHours();       //获取当前小时数(0-23)
			myDate.getMinutes();     //获取当前分钟数(0-59)
			myDate.getSeconds();     //获取当前秒数(0-59) */
			var year= myDate.getFullYear();
			
			var month = myDate.getMonth() + 1;
			month = month < 10 ? ("0" + month) : month;
			var date = myDate.getDate();
			date = date < 10 ? ("0" + date) : date;
			var hour= myDate.getHours();
			hour = hour < 10 ? ("0" + hour) : hour;
			var minute= myDate.getMinutes();
			minute = minute < 10 ? ("0" + minute) : minute;
			var second=myDate.getSeconds();  
			second = second < 10 ? ("0" + second) : second;
			return ""+year+""+month+""+date+""+hour+""+minute+""+second;
		}
		/****泰开产品号***/
		function getproductCode(){
			var myDate = new Date();
			
			var year= myDate.getFullYear()-2000;
			
			var month = myDate.getMonth() + 1;
			month = month < 10 ? ("0" + month) : month;
			var date = myDate.getDate();
			date = date < 10 ? ("0" + date) : date;
			var hour= myDate.getHours();
			hour = hour < 10 ? ("0" + hour) : hour;
			var minute= myDate.getMinutes();
			minute = minute < 10 ? ("0" + minute) : minute;
			var second=myDate.getSeconds();  
			second = second < 10 ? ("0" + second) : second;
			return ""+year+"C3";
		}
		function displayYesNo(cellvalue, options, rowObject){
			if(cellvalue==1){
				return "是";
			}else{
				return  "";
			}
		}
		
		function shortofLink(cellvalue, options, rowObject){
			//alert(rowObject.userId)
	        //return "<a href = '" + url_pre +  rowObject['query_link']+"'>" + cellvalue + "</a>";
	        //var func="alert('click me')";
	        var func="onclick=shortofReg("+rowObject.id+")";
	        
	        //return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a></div>";
	        //return "<div align='center'><button  id='shortbtn_"+rowObject.id+"'"+func+"   >缺料</button></div>";
	        s="";
	        if(cellvalue==1){
	         s= 	"<div align='center'><input type='checkbox'  id='shortbtn_"+rowObject.id+"'"+func+"  checked='checked' / >缺料</div>";
	        }else{
	        	 s="<div align='center'><input type='checkbox'  id='shortbtn_"+rowObject.id+"'"+func+"  / >缺料</div>";
	        }
	        
	        return s;
		  	  
		}
		
		function shortofReg(bomId){
			bk=$("#shortbtn_"+bomId).css("background-color");
			
			//$("#shortbtn_"+bomId).css("background-color","#ffb752");
			
		}
		
		function workingPartsLink(cellvalue, options, rowObject){
			
              
			var linkfunc="onclick=openProductInfoViewDialog("+rowObject.id+")";
	        return "<div align='center'><a href='#'"+linkfunc+"  title='查看产品' id='cust_viewd_link"+rowObject.produtCode+"' >"+rowObject.productCode+
	         "/"+rowObject.ratedCurrent+"-"+rowObject.ratedShortcutSwcurrent+"</a></div>";    
	       
	    }
		var edit_productPlanDetail_dialog;
		function openProductInfoViewDialog(cellvalue){
			
			
			edit_productPlanDetail_dialog = $( "#edit_productPlanDetail_dialog" ).removeClass('hide').dialog({
				modal: true,		
				autoOpen:true,
				title: "产品详情",
				title_html: true,
				closeOnEscape:true, /**esc key for exit **/
				closeText: '<spring:message code='Button.quit'/>',
				 maxHeight: 600,maxWidth:900,minHeight:600,minWidth:900 
			}); 
			
		
            $("#detailFrame").attr("src","<%=request.getContextPath()%>/product/productPlanDetailView.ef?id="+cellvalue); 
			 
           $(".ui-dialog-title").addClass("ems-edit-dialog-title");
           
			
		}
		/***打开配件列表*****/
		 function workingPartsLink_old(cellvalue, options, rowObject){
		        var linkfunc="onclick=openWorkingPartsDialog('"+rowObject.productCode+"','"+rowObject.id+"')";
		        return "<div align='center'><a href='#'"+linkfunc+"  title='查看产品' id='cust_eidt_link"+rowObject.produtCode+"' >"+rowObject.productCode+
		         "/"+rowObject.ratedCurrent+"-"+rowObject.ratedShortcutSwcurrent+"</a></div>";
		    }
		 var configurationDialog;
		 function openWorkingPartsDialog(cellvalue, rowId){
			 $("#grid-table").jqGrid('setSelection', rowId);  
			 configurationDialog = $( "#configuration_Dialog" ).removeClass('hide').dialog({
				modal: true,		
				autoOpen:true,
				title: "产品配件(产品型号："+cellvalue+")",
				title_html: true,
				closeOnEscape:true, /**esc key for exit **/
				closeText: '<spring:message code='Button.quit'/>',
				 maxHeight: 600,maxWidth:900,minHeight:600,minWidth:900 
			}); 
			
		
            $("#interFrame").attr("src","<%=request.getContextPath()%>/bas/getBreakerPartsConfigView.ef?breakcode="+cellvalue); 
            $(".ui-dialog-title").addClass("ems-edit-dialog-title");
		}  
		 
		 function getCheckbox(cellvalue, options, rowObject){
			 return "<div align='center'><input type='checkbox' id='rowCheck_"+cellvalue +"' class='form-control' value='" +cellvalue+ "' onclick='selectRow("+cellvalue+")'></div>";
		 }
		 var rowIdSelected=-1;
		 var rfidReaderStarted=0;/***是否已经启动读RFID****/
		 function selectRow(rowId){
			 //alert("rowId="+rowId +",rowIdSelected="+rowIdSelected);
			
			 if(rowIdSelected>0){
				 /**保证只能选择一行****/
					$("#rowCheck_"+rowIdSelected).attr("checked",false);
					
		  	}
			
			if($("#rowCheck_"+rowId).is(':checked')){
				  // alert(rowId +"is checked");
				rowIdSelected= rowId;
			}else{
			    //rowIdSelected= rowId;
			    rowIdSelected= -1;
				//alert("stop read:"+readRfidTimerId);
				window.clearInterval(readRfidTimerId);
				rfidReaderStarted=0;
				/*******清空LoadContainer中Framemodel ***/
				clearFrameModel();
				return;
			}
			 var rowd=$("#grid-table").getRowData(rowId);  
			 //alert(rowd['id']);
			 //alert($("#rowCheck_"+rowId).val());
			 if(rowd['qty']-rowd['workingQty']-rowd['completeQty']<1){
				   alert("该明细的加工任务已经领取完毕，请选择其他明细!");
				   return;
			   }
			   $("#productPlanCodeId").val(rowd['plan.code']);
			   $("#productCodeId").val(rowd['productCode']);
			   $('#orderCodeId').val(rowd['orderNo']);
			   
			   $("#breakerNameCnId").val(rowd['nameCn']);
			   $("#breakerNameEnId").val(rowd['nameEn']);
			   $("#planDetailId").val(rowd['id']);
			   
			   
			   //$('#productSerialCodeId').val(getproductCode());
			   
			   
			   $('#frameCodeId').val(rowd['frameModel']);
			   $("#grid-table").jqGrid('setSelection',rowId);
			   
			   $("#ratedCurrentId").val(rowd['ratedCurrent']);
			   $("#ratedShortcutSwcurrentId").val(rowd['ratedShortcutSwcurrent']);
			 
			   
			
			 /**需要提前设置需要的框架类型*****/
			 preFrameModel($("#frameCodeId").val());
			 getProductSerialCode();/***读取最新产品序列号**/
			 if(rfidReaderStarted<1){
				 startReadPlatformCode();// 不断读取rfid***/
				 rfidReaderStarted=1;
			 }
			 
		 }
	
		function getProductSerialCode(){
			var  formdata = new FormData();

             var actionUrl= "<%=request.getContextPath()%>/product/getLatestSerialCode.ef";
                jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            alert("操作不成功！");
			        },  
			        success : function(data) {
			        	$('#productSerialCodeId').val(data);
			        	
			        }  
			    });  
		}
		
		function preFrameModel(frameModel){
			var  formdata = new FormData();
			//alert("startLocation preFrameModel="+frameModel);
        	formdata.append("frameModel", frameModel);
        	

             var actionUrl= "<%=request.getContextPath()%>/process/preFrameModel.ef";
                jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            alert("操作不成功！");
			        },  
			        success : function(data) {
			        	//$('#productSerialCodeId').val(data);
			        	
			        }  
			    });  
		}
		
		
		function clearFrameModel(){
			var  formdata = new FormData();
			
        	

             var actionUrl= "<%=request.getContextPath()%>/process/clearFrameModel.ef";
                jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            alert("操作不成功！");
			        },  
			        success : function(data) {
			        	//$('#productSerialCodeId').val(data);
			        	
			        }  
			    });  
		}
		 

		</script>
		
		
	
		
		
</body>
</html>