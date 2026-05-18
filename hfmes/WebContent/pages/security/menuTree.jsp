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
 });
 
 $(function(){
	 $('#security_menu_group').addClass('open');
	 $('#security_menu_group').addClass('active');
 	 $('#menu_Tree_Item').addClass('active');
 }); 
 
 /***关掉Div 关掉Div 关掉Div ****/
 function closediv(){
	 $("#edit_node_dialog").dialog("close");
	}
 </script>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/plugins/ztree/css/zTreeStyle/zTreeStyle.css"
	type="text/css">
	



<TITLE>ZTREE DEMO</TITLE>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">

<style>
/* body {
	background-color: white;
	margin: 0;
	padding: 0;
	text-align: center;
} */

div, p, table, th, td {
	list-style: none;
	margin: 0;
	padding: 0;
	color: #333;
	font-size: 12px;
	font-family: dotum, Verdana, Arial, Helvetica, AppleGothic, sans-serif;
}

#testIframe {
	margin-left: 10px;
}

span.buttonadd {
	margin-left: 2px;
	margin-right: -1px;
	background-position: -189px 0;
	vertical-align: top;
	*vertical-align: middle
}
</style>

<style type="text/css">
div.zTreeDemoBackground {width:250px;height:362px;text-align:left;background: #f0f6e4}



div#rMenu {position:absolute; visibility:hidden; top:0; background-color: #0a7cc2;text-align: left; margin: 0;padding: 0px;border: 0;outline: 0;}
div#rMenu ul li{
	width:160px; 
    height:40px;
	margin: 1px 0;
	padding:0 15px;
	position:relative;
	cursor: pointer;
	font-size:13px;
	font-family:微软雅黑;
	list-style-type:none;/*去掉节点*/
	color:#7F7F7F; /*文字颜色 */
	background-color:#FFFFFF;;/*每行长方格的背景颜色 */
}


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
			url: "<%=request.getContextPath()%>/security/getMenuNodeChildren.ef",
			type:"post"
		   },
			view: {
				//dblClickExpand: true
			},
			check: {
				enable: true
			},
			callback: {
				onRightClick: OnRightClick,		
				onClick:OnTreeClick,
			    onAsyncSuccess: onAsyncSuccess,
			   
			  
			}
		};

		var zNodes =[
			
			{id:'rootNode', name:"内部组织",open:true, nodeType:1,code:'ROOT'}
				
  	 	];
		
	
		
		
		function OnRightClick(event, treeId, treeNode) {
			if (!treeNode && event.target.tagName.toLowerCase() != "button" && $(event.target).parents("a").length == 0) {
				zTree.cancelSelectedNode();
				showRMenu("root", event.clientX, event.clientY);
			} else if (treeNode && !treeNode.noR) {
			
				zTree.selectNode(treeNode);				
				showRMenu("node", event.clientX, event.clientY);
			}
		}
		   	 	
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

		function showRMenu(type, x, y) {
			//alert("show r menu entry");
			$("#rMenu ul").show();
			if (type=="root") {
				$("#m_del").hide();
				$("#m_check").hide();
				$("#m_unCheck").hide();
			} else {
				$("#m_del").show();
				$("#m_check").show();
				$("#m_unCheck").show();
			}
			
			// alert("show right  menu x="+x+",y="+y);
			rMenu.css({"top":y+"px", "left":x+"px", "visibility":"visible"});

			$("body").bind("mousedown", onBodyMouseDown);
		}
		function hideRMenu() {
			if (rMenu) rMenu.css({"visibility": "hidden"});
			$("body").unbind("mousedown", onBodyMouseDown);
		}
		function onBodyMouseDown(event){
			if (!(event.target.id == "rMenu" || $(event.target).parents("#rMenu").length>0)) {
				rMenu.css({"visibility" : "hidden"});
			}
		}
		
		function removeTreeNode() {
			hideRMenu();
			var nodes = zTree.getSelectedNodes();
			if(nodes[0].level==0){
				alert("根节点不可以删除");
				return;
			}
			if (nodes && nodes.length>0) {
				if (nodes[0].children && nodes[0].children.length > 0) {
					var msg = "要删除的节点是父节点，如果删除将连同子节点一起删掉。\n\n请确认！";
					if (confirm(msg)==true){
						zTree.removeNode(nodes[0]);
						removeNodeFromDatabase(nodes[0]);
					}
				} else {
					var msg = "确定要删除该节点吗？";
					if(confirm(msg)==true){					
					//zTree.removeNode(nodes[0]);
					removeNodeFromDatabase(nodes[0]);
					}
				}
			}
		}
		function editTreeNode(){
			//var treeObj = $.fn.zTree.getZTreeObj("tree");
			//treeObj.setEditable(true);
			//hideRMenu();
			//zTree.setEditable(true);
			hideRMenu();
			openEditNodeDialog();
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
			getDepRootNode();
			zTree = $.fn.zTree.getZTreeObj("tree");
			
		});
		//-->
	</SCRIPT>
	
	
		


<script type="text/javascript">
var edit_node_dialog;
var nodeSelected;
function openEditNodeDialog(){
	//$('#id_to_delete').val(cellvalue);
	hideRMenu();
	edit_node_dialog = $( "#edit_node_dialog" ).removeClass('hide').dialog({
		modal: true,
		title: "编辑节点",
		title_html: true,
		title_html: true,
		closeOnEscape:false,
		maxHeight: 400,maxWidth:500,minHeight:200,minWidth:500,
		buttons: [
					{
						text: "保存",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							nodeSelected=zTree.getSelectedNodes()[0];						
							updateNodeToDatabase(nodeSelected);
						} 
					},
					{
						text: "取消",
						"class" : "btn btn-primary btn-xs",
						click: function() {							
							edit_node_dialog.dialog("close");
						} 
					}
				],
			
		close: function(event, ui){
			//reloadDataGrid();
		},
	    }); 
	 $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	 
	 nodeSelected=zTree.getSelectedNodes()[0];
	 $("#nameCnTxt").val(nodeSelected.name);
	 $("#nameEnTxt").val(nodeSelected.nameEn);
	 $("#nodeCodeTxt").val(nodeSelected.code);
	 $("#seqindexTxt").val(nodeSelected.seqindex);
	 $("#murlTxt").val(nodeSelected.murl);	
	 $("#screenidTxt").val(nodeSelected.screenid);
	
	
   
}


function addNodeDialog(){
	//$('#id_to_delete').val(cellvalue);
	hideRMenu();
	edit_node_dialog = $( "#edit_node_dialog" ).removeClass('hide').dialog({
		modal: true,
		title: "增加节点",
		title_html: true,
		title_html: true,
		closeOnEscape:false,
		maxHeight: 400,maxWidth:500,minHeight:200,minWidth:500,
		buttons: [
					{
						text: "保存",
						"class" : "btn btn-primary btn-xs",
						click: function() {
							nodeSelected=zTree.getSelectedNodes()[0];
							var nodeType=$("#nodeType").val();							
							var newNodes=[{name:$("#nameCnTxt").val(),nameEn:$("#nameEnTxt").val(),
							code:$("#nodeCodeTxt").val(), nodeType:nodeType,parentNode:nodeSelected.code}];	
						    addNodeToDatabase(nodeSelected, newNodes);
							
						} 
					},
					{
						text: "取消",
						"class" : "btn btn-primary btn-xs",
						click: function() {							
							edit_node_dialog.dialog("close");
						} 
					}
				],
			
		close: function(event, ui){
			//reloadDataGrid();
		},
	    }); 
	 $(".ui-dialog-title").addClass("ems-edit-dialog-title");
	 $("#nameCnTxt").val("");
	 $("#nameEnTxt").val("");
	 $("#nodeCodeTxt").val("");
	 $("#murlTxt").val("");
	 $("#seqindexTxt").val("");
	 $("#screenidTxt").val("");
	
   
}




function addNodeToDatabase(nodeSelected,newNodes){
	                
                    var  formdata = new FormData();
                    formdata.append('code',$('#nodeCodeTxt').val());
                    formdata.append('nameCn',$('#nameCnTxt').val());
                    formdata.append('nameEn',$('#nameEnTxt').val());
                    formdata.append("parentNode",nodeSelected.code);
                    formdata.append("nodeType",$("#nodeType").val());
                    formdata.append("oper","add");
                    formdata.append("seqindex",$("#seqindexTxt").val());
                    formdata.append("murl",$("#murlTxt").val());
                    formdata.append('screenid',$("#screenidTxt").val());
                    alert("prepare to save node"+$('#nodeCodeTxt').val()+","+$("#nodeType").val());

                    var actionUrl= "<%=request.getContextPath()%>/security/ajaxUpdateMenu.ef";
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
				        	   zTree.updateNode(nodeSelected);
							   edit_node_dialog.dialog("close");
							   //zTree.addNodes(nodeSelected, newNodes);
							   
							   var retNode=[{name:data.retObject.nameCn,nameEn:data.retObject.nameEn,code:data.retObject.code,id:data.retObject.id,seqindex:data.retObject.seqindex,url:data.retObject.murl}];
								   
							   zTree.addNodes(nodeSelected,  retNode);
							   zTree.updateNode(nodeSelected);
				             }  
				        }  
				    });   
}

function updateNodeToDatabase(nodeSelected){
    
    var  formdata = new FormData();
    formdata.append('code',$('#nodeCodeTxt').val());
    formdata.append('nameCn',$('#nameCnTxt').val());
    formdata.append('nameEn',$('#nameEnTxt').val());
    formdata.append("parentNode",nodeSelected.code);
    formdata.append("nodeType",$("#nodeType").val());    
    formdata.append("id",nodeSelected.id);
    formdata.append("seqindex",$("#seqindexTxt").val());
    formdata.append("murl",$("#murlTxt").val());
    formdata.append('screenid',$("#screenidTxt").val());
    alert($("#screenidTxt").val());
    closediv();//做完保存按钮之后,div dialog会被关闭
    formdata.append("oper","edit");
    alert("prepare to save node"+$('#nodeCodeTxt').val()+","+$("#nodeType").val());

    var actionUrl= "<%=request.getContextPath()%>/security/ajaxUpdateMenu.ef";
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
        	//data=JSON.parse(data);
        	
        	if(data.resultCode.localeCompare("success")!=0){ //保存失败
        		showMessageDialog(data);
				
        	}else{	//保存成功
        	   zTree.updateNode(nodeSelected);
        	   edit_node_dialog.dialog("close"); 	
        	   showMessageDialog(data);
        	   nodeSelected.name=$("#nameCnTxt").val();
			   nodeSelected.nameEn=$("#nameEnTxt").val();
			   nodeSelected.code=$('#nodeCodeTxt').val();
			   nodeSelected.seqindex=$('#seqindexTxt').val();
			   nodeSelected.murl=$('#murlTxt').val();			   
			   
             }  
        }  
    });   
}

function removeNodeFromDatabase(treeNode){
	
	var  formdata = new FormData();
    formdata.append('code',treeNode.code);
    formdata.append('id',treeNode.id);
    formdata.append('parentCode',treeNode.parentCode);

    var actionUrl= "<%=request.getContextPath()%>/security/ajaxDeleteMenureeeNode.ef";
    jQuery.ajax( {  
		type:"POST",
        url : actionUrl,  
        data : formdata , /*formdata,*/  
        user : "json",  
        cache : false,  
        processData : false,
        contentType : false,  
        error:function (data, status, e){   
            alert("error");
            alert(data);
            alert("status:");
            alert(status);
            alert("e:");
            alert(e)
         },   
        success : function(data) {
        	if(data.resultCode.localeCompare("success")!=0){
        		showMessageDialog(data);        		
        	}else{
        		showMessageDialog(data);
        		zTree.removeNode(treeNode);
        		
             }  
        	
        }  
    });   
	
}



	/***左边菜单打开,必须手工更改***/
	$(function() {
		$('#security_menu_group').addClass('open');
		$('#security_menu_group').addClass('active');
		$('#menuTreeMenuItem').addClass('active');
		$('#deptreeTypeSelect').change(function(){
			var treeType= $('#deptreeTypeSelect').val();
			if(treeType=='dep'){
				getDepRootNode();
			}
		});
	});

	function getDepRootNode(){
		
		 var  formdata = new FormData();
		 var actionUrl= "<%=request.getContextPath()%>/security/initMenuTree.ef";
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
		        	
		        	//var node = zTree.getNodes()[0].children[1];
		        	//alert(node.name);
		        	
		        	
		        }  
		    });   
		
		
	}
	
     function extendhideTree(){
		
		var temp= $("#expendhidTreeLink").attr("title");
		
		if(temp=="最小化菜单树"){
			$("#expendhidTreeLink").attr("title","最大化菜单树");
			$("#expendhidTreeLink").text(">>");
			
		}else{
			$("#expendhidTreeLink").attr("title","最小化菜单树");
			$("#expendhidTreeLink").text("<<");
		}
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
<BODY>
	<%@include file="/common/topbar.jsp"%>



	<div class="container-fluid nopadding" id="main-container">
		<script type="text/javascript">
			try {
				ace.settings.check('main-container', 'fixed')
			} catch (e) {
			}
		</script>
		<div class="container-fluid nopadding">
			<a class="menu-toggler" id="menu-toggler" href="#"> <span
				class="menu-text"></span>
			</a>
			<!-- 左边菜单 -->
			<%@include file="/common/leftMenu.jsp"%>
			<div class="container-fluid nopadding"  id="mainContentDiv">
		        <!-- 步骤 -->
		         
		       <!-- 主画面 --> 
		          <div class="row" >
		          
						
						

						<div ><!-- 开始 -->
					       <TABLE border="0"  align="left">
	                         <TR>
		                       <TD width="260px" align="left" valign="top"   id="treeleftdiv" class="accordion-body in collapse show">
		                        <!--  <select id='deptreeTypeSelect'>
		                         <option value='noselect'>--请选择设备数类型---</option>
		                         <option value='dep'>部门树</option>
		                         <option value='gid'>地理位置</option>
		                         </select> -->
			                     <ul id="tree" class="ztree" style="width:260px; overflow:auto;"></ul>
			                     
		                      </TD>
		                    
		                     <td style="BORDER-RIGHT: #999999 1px dashed"  width="2" valign="top"> 
		                     <a id="expendhidTreeLink" class="accordion-button nopadding"  
		                               data-bs-toggle="collapse" data-parent="" href="#treeleftdiv" onclick="extendhideTree();" title="最小化菜单树">《</a></td>
		                    <td>
		                     <TD width=770px align=left valign=top>
		                   
		                    <IFRAME  ID="deviceDetailFrame" Name="deviceDetailFrame"  FRAMEBORDER="0" SCROLLING="AUTO" width="128%"  height="600px">
                             </IFRAME>
		                     </TD>
	                         </TR>
                          </TABLE>		      	      
					   </div>												
		 
		       </div>
		  </div>
		</div>
	</div>

   <div id="rMenu" class="dropdown">
	<ul class="dropdown-menu">	    
	 
		<li id="m_add" onclick="addNodeDialog();"><a href="#">增加节点</a></li>
		<li id="m_check" onclick="editTreeNode();" ><a href="#">编辑节点</a></li>
		<li id="m_del" onclick="removeTreeNode();"><a href="#">删除节点</a></li>
		
		<!-- <li id="m_reset" onclick="resetTree();">恢复zTree</li>		
		<li id="m_unCheck" onclick="checkTreeNode(false);">unCheck节点</li>
		<li id="m_reset" onclick="resetTree();">恢复zTree</li> -->
	</ul>
</div>

 <div id="edit_node_dialog" class="hide" >
										               <div class="space-6"></div>
										               
                                                      
                                                       
														<div class='input-group' style='margin:8px'>
																				<label for="nameCnTxt" class="input-group-text ems-input-label">
																				  <spring:message code='Label.chineseName'/></label>
			
																				
																					
																						<input type="text"  id='nameCnTxt'   placeholder="中文名字"  class="form-control "  />
																						
																					
														</div>
														
														<div class='input-group' style='margin:8px'>
																				<label for="nameEnTxt" class="input-group-text ems-input-label">
																				  英文名称</label>
			
																				
																					
																						<input type="text"  id='nameEnTxt'   placeholder="英文名字"  class="form-control "  />
																						
																					
														</div>
														
														<div class='input-group' style='margin:8px'>
																				<label for="nodeCodeTxt" class="input-group-text ems-input-label">
																				  编码</label>
			
																				
																					
																						<input type="text"  id='nodeCodeTxt'   placeholder="编码"  class="form-control "  />
																						
																				
														</div>
														
														<div class='input-group' style='margin:8px'>
																				<label for="murlTxt" class="input-group-text ems-input-label">
																				 URL</label>
			
																				
																					
																						<input type="text"  id='murlTxt'   placeholder="URL"  class="form-control "  />
																						
																				
														</div>
														
														<div class='input-group' style='margin:8px'>
																				<label for="screenidTxt" class="input-group-text ems-input-label">
																				 ScreenId</label>
			
																				
																					
																						<input type="text"  id='screenidTxt'     class="form-control "  />
																						
																					
														</div>
														
														<div class='input-group' style='margin:8px'>
																				<label for="seqindexTxt" class="input-group-text ems-input-label">
																				 顺序</label>
			
																				
																					
																						<input type="text"  id='seqindexTxt'   placeholder="菜单顺序"  class="form-control "  />
																						
														</div>
														
														
														
														<div class='input-group' style='margin:8px'>
														   <input type="hidden"  id="nodeType" value="1" >
														</div>														
														<!-- <div class='input-group' style='margin:8px'>
																				<label for="nodeType" class="input-group-text ems-input-label">
																				  类型</label>
			
																				
																					
																						<select  id="nodeType" class="form-control " >
																						<option value="1">部门组织</option>
																						 <option value="0">设备</option>
																						<option value="2">地理位置</option>
																						 
																						
																						</select>
																						
																					</span>
																				</div>
																				
																					Success tip help!
																				</div>
														</div>			 -->
													
       </div><!-- #edit dialog-message -->
       
       <div id="MessageDiv_dialog" class="hide" >
          <div id="messageDialogBody"></div>
       </div>


</BODY>
</HTML>
