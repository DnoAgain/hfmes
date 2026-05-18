<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>	
<HTML>
<HEAD>
<%@include file="/common/bootstrapinit.jsp"%>
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css">
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css"
	rel="stylesheet">
<script src="<%=request.getContextPath()%>/assets/js/json/json2.js" type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js"
	type="text/javascript"></script>

   <script
	src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js"
	type="text/javascript"></script>


<!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->


<%@include file="/common/common_import.jsp"%>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/plugins/ztree/css/zTreeStyle/zTreeStyle.css"
	type="text/css">

<meta http-equiv="content-type" content="text/html; charset=UTF-8">



<style type="text/css">
div.zTreeDemoBackground {width:250px;height:362px;text-align:left;background: #f0f6e4}





	</style>
<!--  background  #94e8b4-color: -->
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/ztree/js/jquery.ztree.core-3.5.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/ztree/js/jquery.ztree.exedit.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/ztree/js/jquery.ztree.excheck-3.5.js"></script>
	<%
	%>
	<SCRIPT type="text/javascript">	
<!--
      /*onClick:OnTreeClick, */
		var setting = {
		    async: {
		    enable:false,	
			autoParam: ["code"],
			dataType:"json",
			type:"post"
		   },
		  
			view: {
				//dblClickExpand: true
			},
			check: {
				enable: true
			},
			callback: {
						
				/*onClick:OnTreeClick,*/
			    onAsyncSuccess: onAsyncSuccess
			  
			}
		};

		var zNodes =[
			
			{id:'rootNode', name:"菜单目录",open:true, nodeType:1,code:'ROOT'}
				
  	 	];
		
	
		
		
		
		   	 	
		function OnTreeClick(event, treeId, treeNode){			 
			 getChildNodes(treeNode);
			// zTree.reAsyncChildNodes(treeNode, "refresh");
		}
		
		
		function getChildNodes(treeNode){
			 var  formdata = new FormData();
			 formdata.append('code',treeNode.code);
			 var actionUrl= "<%=request.getContextPath()%>/security/getMenuNodeChildren.ef";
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
			        	var obj = JSON.parse(data);
			        	zTree.removeChildNodes(treeNode);
			        	zTree.addNodes(treeNode, obj );
			        	zTree.updateNode(treeNode);
			        }  
			    });   
		}
		function onAsyncSuccess(){
			zTree.updateNode(zTree.getSelectedNodes()[0]);
			
		}

				
		
		
		
		
		function checkTreeNode(checked) {
			var nodes = zTree.getSelectedNodes();
			if (nodes && nodes.length>0) {
				zTree.checkNode(nodes[0], checked, true);
			}
			hideRMenu();
		}
		function resetTree() {
			hideRMenu();
			$.fn.zTree.init($("#treeDemo"), setting, zNodes);
		}

		var zTree, rMenu;
		$(document).ready(function(){
			$.fn.zTree.init($("#tree"), setting, zNodes);
			rMenu = $("#rMenu");
			getRootNode();
			zTree = $.fn.zTree.getZTreeObj("tree");
			
		});
		//-->
	</SCRIPT>
	
	
		


<script type="text/javascript">
var edit_node_dialog;
var nodeSelected;
	function getRootNode(){
		
		 var  formdata = new FormData();
		formdata.append("roleCode",$('#roleCodeTxt').val());
		 var actionUrl= "<%=request.getContextPath()%>/security/getRoleMenuFullTree.ef"; 
		 
		
		 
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
		        	var obj = JSON.parse(data);
		        	var myArray=new Array();
		        	myArray[0]=obj;		        	
		        	$.fn.zTree.init($("#tree"), setting, myArray);
		        }  
		    });   
		
		
	}
	
    
     /***从后台返回com.proiot.frame.domain.Result***/
     function showMessageDialog(data){
    		
    		    mesage_dialog = $( "#MessageDiv_dialog" ).removeClass('hide').dialog({
    			modal: true,
    			title: "提示",
    			title_html: true,
    			title_html: true,
    			closeOnEscape:false,
    			maxHeight: 400,maxWidth:300,minHeight:200,minWidth:500,
    			buttons: [
    						
    						{
    							text: "确定",
    							"class" : "btn btn-primary btn-xs",
    							click: function() {							
    								mesage_dialog.dialog("close");
    							} 
    						}
    					],
    				
    			close: function(event, ui){
    				//reloadDataGrid();
    			},
    		    }); 
    		    if(data.resultCode.localeCompare("success")!=0){
    		      errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
        		  errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>  "+data.message+"</td></tr>";
        		  if(data.baseErrors)
        		   for(i=0 ;i< data.baseErrors.length;i++){
        			ferror= data.baseErrors[i];	
        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
    		      }
        		  errstr=errstr+"</table>";
    		     $('#messageDialogBody').html(errstr);
    		   }else{
    		    	$('#messageDialogBody').html("操作成功");
    		   }
    	   
    	}
</script>
<script>
 
$(document).ready(function(){ 
   $('#saveBtn').click(function(){	
	   saveRightNodeToDatabase();
	});
 });
   
   
   function saveRightNodeToDatabase( ){
       
       var  formdata = new FormData();
       
       formdata.append("roleCode",$('#roleCodeTxt').val());
       var selectedNode = zTree.getCheckedNodes(true);
	   for(var i=0;i<selectedNode.length;i++)
	   {
		   formdata.append("menuId",selectedNode[i].id );
		   formdata.append("menuCode",selectedNode[i].code );
		   formdata.append("menuNameCn",selectedNode[i].name);
		   formdata.append("menuNameEn",selectedNode[i].nameEn);
	   }
	   
	   
       

       var actionUrl= "<%=request.getContextPath()%>/security/saveRoleMenu.ef";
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
	        	if(data.resultCode.localeCompare("success")!=0){
	        		showMessageDialog(data);
	        	}else{	
	        	   showMessageDialog(data);
				   
	             }  
	        }  
	    });   
}
  
   function aa(){
	   
	   alert("hello");
   }

</script>
</HEAD>
<style type="text/css">
.ztree li span.button.add {
	margin-left: 2px;
	margin-right: -1px;
	background-position: -144px 0;
	vertical-align: top;
	*vertical-align: middle
}
</style>
<BODY >
	
 <div > 
 					       <TABLE border="0"  align="left"> 
 					        <TR>
 					         </TR> 
					         <td> 
					              <input type="hidden" id="roleCodeTxt" value="${roleCode}"/>  
 					              <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn"> 
 																		<spring:message code="Button.confirmed"/> 
 																		<i class="icon-ok "></i> 
 														</button>		 
 									</td> 
 	                         <TR> 
		                       <TD width="260px" align="left" valign="top"   id="treeleftdiv" class="accordion-body in collapse show"> 
		                        
			                     <ul id="tree" class="ztree" style="width:260px; overflow:auto;"></ul> 
			                     
 		                      </TD> 
 	                         </TR>
                           </TABLE>		      	       
   </div>					
       
       <div id="MessageDiv_dialog" class="hide" >
          <div id="messageDialogBody"></div>
       </div>


</BODY>
</HTML>
