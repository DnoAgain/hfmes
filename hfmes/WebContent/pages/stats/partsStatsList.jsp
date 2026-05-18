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
<%-- <script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script>  --%>
 
 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 
 
 <%@include file="/common/common_import.jsp"%> 
 <script>
 $(document).ready(function(){
    //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
    $('#productStat_group').addClass('open');
    $('#productStat_group').addClass('active');
      $('#parts_stats_menu').addClass('active');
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
                 <%@include file="partsStatsListHeader.jsp"%> 
              <!-- 主画面 --> 
                <div class="row">
                    <div class="page-header">
                           <h1>
                               统计分析
                               <small>
                                   <i class="icon-double-angle-right"></i>
                                   配件消耗
                               </small>
                           </h1>
                       </div>
                       <div class="row"><!-- 开始 -->
                           <div class="col-xs-12">
                               <%@include file="partsStatsSearch.jsp"%> 
                              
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
                                                <form id='exportForm'>                                                
                                               
                                                   <input type='hidden' name='productPlanDetailOutputCode' id='productPlanDetailOutputCode_1' >
                                                   <input type='hidden' name='productPlanDetailOutputNameEn' id='productPlanDetailOutputNameEn_1'>
                                                   <input type='hidden' name='productPlanDetailOutputNameCn' id='productPlanDetailOutputNameCn_1'> 
                                                   <input type='hidden' name='rowsPerPage' id='rowsPerPage_1'>
                                                   <input type='hidden' name='startIndex' id='startIndex_1'>
                                                   <input type='hidden' name='orderProperty' id='orderProperty_1'>
                                                   <input type='hidden' name='orderAsc' id='orderAsc_1'>                                                                                                     
                                                   <button   id="exportAllDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.all.excel'/></button>
                                                   <button   id="exportCuurentPageDataToexcel" class="btn btn-purple btn-sm"><spring:message code='export.current.excel'/></button>
                                                   <button   id="exportAllDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.all.PDF'/></button>
                                                   <button   id="exportCuurentPageDataToPDF" class="btn btn-purple btn-sm"><spring:message code='export.current.PDF'/></button>
                                                   <%-- <button   id="uploadFromExcelFile" class="btn btn-purple btn-sm"><spring:message code='import.from.excel'/></button> --%>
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
                                                <div id="edit_productPlanDetailOutput_dialog" class="hide" >
                                               </div><!-- #edit dialog-message -->
                                                <div id="delete_productPlanDetailOutput_dialog" class="hide  " >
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
           jQuery(function($) {
               var grid_selector = "#grid-table";
               var pager_selector = "#grid-pager";
           
               jQuery(grid_selector).jqGrid({
                   url :"",
                   rownumbers : true,
                   datatype : "json", // 返回的数据类型
                   mtype : "post", // 提交方式
                   width : "auto", // 表格宽度                    
                   height: "100%",                    
                   colNames:[
                             '工位编码',
                             '工序',
                             '配件型号',
                             '数量'
                              ],
                   colModel:[
                       {name:'workstationCode',index:'workstationCode', width:90, height:60,editable: false,edittype:'text',editoptions:{size:"20",maxlength:"30"}},
                       {name:'seqname',index:'seqname', hidden:false, width:60, height:60,key:false,editable:false},
                       {name:'breakPartCode',index:'breakPartCode', hidden:false, width:60, height:60,key:false,editable:false},
                       {name:'qty',index:'qty', hidden:false, width:60, height:60,key:false,editable:false}
                   ], 
           
                   viewrecords : true,
                   rowNum:10,
                   rowList:[10,20,30],
                   pager : pager_selector,                    
                   //pgbuttons:false,
                   altRows: true,
                   //toppager: true,
                   
                   multiselect: false,
                   //multikey: "ctrlKey", /***需要ctrl键按下，选择才有效***/
                   multiboxonly: false,
           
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
                   editurl:"",
                   cellEdit:false, /***单元格可以编辑***/
                   /***单元格编辑时，提交的URL，不是编辑页面*/
                   cellurl:"",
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
                                   code:$("#productPlanDetailOutputCodeId").val(),
                                    nameEn: $("#productPlanDetailOutputNameEnId").val(),
                                    nameCn:$("#productPlanDetailOutputNameCnId").val(),
                                    startIndex:0,
                                    orderProperty:index,
                                    orderAsc    :sortorder,   
                                    rowsPerPage: rowNum
                                  }});   
                             $("#grid-table").jqGrid("setGridParam", {
                               url : "<%=request.getContextPath()%>/stats/ajaxSearchWorkstationStats.ef",  
                                 datatype : "json",
                                 search : true,
                                 mtype : "post"
                                  }).trigger("reloadGrid");
                             return false;
                       },
                       
                       beforeSubmitCell:function(rowid,cellname,value,iRow,iCol){
                             //Message.showWarning('before submit cell :'+rowid);
                             var newurl =  "<%=request.getContextPath()%>/basdict/ajaxUpdateProductPlanDetailOutputCell.ef?property="+cellname;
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
                          code:$("#productPlanDetailOutputCodeId").val(),
                             nameEn: $("#productPlanDetailOutputNameEnId").val(),
                             nameCn:$("#productPlanDetailOutputNameCnId").val(),
                             startIndex:recordIndexToSearch,
                             rowsPerPage: rowNum,
                             orderProperty:sortname,
                            orderAsc    :sortorder   
                           }});   
                      $("#grid-table").jqGrid("setGridParam", {
                        url : "<%=request.getContextPath()%>/stats/ajaxSearchWorkstationStats.ef",  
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
                   {     //navbar options
                       add: false,
                       edit: false,
                       view: false,
                       del: false,
                       refresh: false
                   }
               )
           
           
           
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
                            delete_productPlanDetailOutput_dialog.dialog('close') ;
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
   
            var dialog = $( "#edit_productPlanDetailOutput_dialog" ).removeClass('hide').dialog({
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
        function reloadDataGrid(){             
            document.location.reload();
        }
        function quickLink(cellvalue, options, rowObject){
               //Message.showWarning(rowObject.userId)
               //return "<a href = '" + url_pre +  rowObject['query_link']+"'>" + cellvalue + "</a>";
               //var func="Message.showWarning('click me')";
               var func="onclick=openCustEditDialog("+rowObject.id+")";
               var deletefunc="onclick=openCustDeleteDialog("+rowObject.id+")";
               return "<div><a href='#'  title='edit'  "+func+ "  id=cust_eidt_link"+cellvalue+"  class='glyphicon glyphicon-pencil' ></a>&nbsp;&nbsp;<a href='#' title='delete' id='cust_delete_link"+cellvalue+"' "+deletefunc +"><span class='glyphicon glyphicon-trash' style='color: #dd5a43' /></a></div>";
           }
        function workingPartsLink(cellvalue, options, rowObject){
               var linkfunc="onclick=openWorkingPartsDialog('"+rowObject.code+"','"+rowObject.id+"')";
               return "<div align='center'><a href='#'"+linkfunc+"  id='cust_eidt_link"+cellvalue+"' >完成状况</a></div>";
           }
        function testLink(cellvalue, options, rowObject){
            var linkfunc="onclick=openTestDialog("+rowObject.code+","+rowObject.id+")";
               return "<div align='center'><a href='#'"+linkfunc+"  id='cust_eidt_link"+cellvalue+"' >测试情况</a></div>";
        }
          
            var  assignRightDialog; 
            function openWorkingPartsDialog(cellvalue, rowId){
                $("#grid-table").jqGrid('setSelection', rowId);  
               assignRightDialog = $( "#assignRoleMenu_Dialog" ).removeClass('hide').dialog({
                   modal: true,        
                   autoOpen:true,
                   title: "部件(产品序列号："+cellvalue+")",
                   title_html: true,
                   closeOnEscape:true, /**esc key for exit **/
                   closeText: '<spring:message code='Button.quit'/>',
                   
                    maxHeight: 600,maxWidth:900,minHeight:600,minWidth:900 
               }); 
               
           
                $("#steps").attr("src","<%=request.getContextPath()%>/process/getProductWorkingPartsBycode.ef?code="+cellvalue); 
              $(".ui-dialog-title").addClass("ems-edit-dialog-title");
           }  
            var assignTest_Dialog;
            function openTestDialog(cellvalue,rowId){
                assignTest_Dialog = $( "#assignTest_Dialog" ).removeClass('hide').dialog({
                       modal: true,        
                       autoOpen:true,
                       title: "产品序列号："+cellvalue,
                       title_html: true,
                       closeOnEscape:true, /**esc key for exit **/
                       closeText: '<spring:message code='Button.quit'/>',
                       
                        maxHeight: 600,maxWidth:900,minHeight:600,minWidth:900 
                   }); 
                $(".ui-dialog-title").addClass("ems-edit-dialog-title");
                
                $('#test1').on('click', function(e){
                    $("#testFrame").attr("src","<%=request.getContextPath()%>/qc/breakerBreakinTestListForoutput.ef?code="+cellvalue); 
                });
                $('#test2').on('click', function(e){
                    $("#testFrame").attr("src","<%=request.getContextPath()%>/qc/breakerWithstandvoltageTestListForoutput.ef?code="+cellvalue); 
                });
                $('#test3').on('click', function(e){
                    $("#testFrame").attr("src","<%=request.getContextPath()%>/qc/breakerCharactersTestListForoutput.ef?code="+cellvalue); 
                });
                $('#test4').on('click', function(e){
                    $("#testFrame").attr("src","<%=request.getContextPath()%>/qc/breakerFinalTestListForoutput.ef?code="+cellvalue); 
                });
               }
            
            
           
 
       </script>
       <script   type="text/javascript">
        jQuery(function($){
               $("#exportAllDataToexcel").on('click', function(e){
                   $('#productPlanDetailOutputCode_1').val($("#productPlanDetailOutputCodeId").val());
                   $("#productPlanDetailOutputNameEn_1").val($("#productPlanDetailOutputNameEnId").val());
                   $("#productPlanDetailOutputNameCn_1").val($("#productPlanDetailOutputNameCnId").val());                
                   var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanDetailOutputListToExcel.ef";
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
                       
                       $('#productPlanDetailOutputCode_1').val($("#productPlanDetailOutputCodeId").val());
                       $("#productPlanDetailOutputNameEn_1").val($("#productPlanDetailOutputNameEnId").val());
                       $("#productPlanDetailOutputNameCn_1").val($("#productPlanDetailOutputNameCnId").val());                    
                       var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanDetailOutputListToPDF.ef";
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
                   $('#productPlanDetailOutputCode_1').val($("#productPlanDetailOutputCodeId").val());
                   $("#productPlanDetailOutputNameEn_1").val($("#productPlanDetailOutputNameEnId").val());
                   $("#productPlanDetailOutputNameCn_1").val($("#productPlanDetailOutputNameCnId").val());                
                   $('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
                   var currentpage= $('#grid-table').getGridParam('page');
                   var rowPage=$('#rowsPerPage_1').val();                    
                   var startindex= (currentpage-1)*rowPage;
                   $('#startIndex_1').val(startindex);
                    
                   var sortname = $('#grid-table').getGridParam('sortname');
                   var sortorder = $('#grid-table').getGridParam('sortorder');
                   $('#orderProperty_1').val(sortname);
                   $('#orderAsc_1').val(sortorder);
                   var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanDetailOutputCurrentListToExcel.ef";
                   $('#exportForm').attr("action",actionUrl);
                   $('#exportForm').submit();                    
               });
           });
           
           
           
           jQuery(function($){
               $("#exportCuurentPageDataToPDF").on('click', function(e){
                   
                   $('#productPlanDetailOutputCode_1').val($("#productPlanDetailOutputCodeId").val());
                   $("#productPlanDetailOutputNameEn_1").val($("#productPlanDetailOutputNameEnId").val());
                   $("#productPlanDetailOutputNameCn_1").val($("#productPlanDetailOutputNameCnId").val());        
                   $('#rowsPerPage_1').val($("#grid-table").getGridParam('rowNum'));
                   var currentpage= $('#grid-table').getGridParam('page');
                   var rowPage=$('#rowsPerPage_1').val();                    
                   var startindex= (currentpage-1)*rowPage;
                   $('#startIndex_1').val(startindex);
                    
                   var sortname = $('#grid-table').getGridParam('sortname');
                   var sortorder = $('#grid-table').getGridParam('sortorder');
                   $('#orderProperty_1').val(sortname);
                   $('#orderAsc_1').val(sortorder);
                   var actionUrl= "<%=request.getContextPath()%>/product/exportProductPlanDetailOutputCurrentListToPDF.ef";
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
                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxUploadProductPlanDetailOutputList.ef";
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