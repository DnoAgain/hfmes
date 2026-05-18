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
<script type="text/javascript">
var rowCount=1;  //行数默认1行  

//添加行  
function addRow(){  
  rowCount++;  
  var newRow='<tr id="option'+rowCount+'"><td class="oz-form-topLabel">选项'+rowCount+'：</td><td class="oz-property" ><input type="text"  style="width:300px"></td><td><a href="#" onclick=delRow('+rowCount+')>删除</a></td></tr>';  
  $('#optionContainer').append(newRow);  
}  

//删除行  
function delRow(rowIndex){  
  $("#option"+rowIndex).remove();  
  rowCount--;  
}  
</script>

</head>
<body>
<div  style="width:450px;padding-top: 5px">  
    <table style="width:450px;" id="optionContainer">  
         
        <tr id="option1">   
            <td>选项1：</td>  
            <td >  
                <input type="text"  style="width:300px">  
            </td>  
             
        </tr>  
       
    </table>  
    <div style="text-align: center;">  
        <a href="#" onclick="addRow()">添加一行</a>  
    </div>  
</div>      
<div style="width:450px;padding-top: 5px">
    <input type="text" id="workstationCodeTxt"  class="form-control" placeholder="" >
</div>

<script type="text/javascript">

$("#workstationCodeTxt").autocomplete({
    source: function( request, response ) {
    	  
           $.ajax({                                        
             url: "<%=request.getContextPath()%>/bas/getProductLineWorkstationList.ef",
               type:"POST",    
             dataType: "json",
             data: {
                 nameCnPrefix: request.term
             },
             success: function( data ) {
               
                var list = JSON.parse(data);
                 var toList = new Array();
                 for(i=0;i<list.length;i++){
                     var item= new Object();
                     item.label= list[i].code+"--"+list[i].nameCn;
                     item.value=  list[i].code;
                     item.nameCn=  list[i].nameCn;
                     item.nameEn= list[i].nameEn;
                     toList[i]=item;
                }   
                 
                 Message.showWarning(toList);
                 response(toList );      
             }
           });
         },
          open: function(){
        	     Message.showWarning("open fucntiuon"); 
          },
         select: function(e,ui ) {
        	     Message.showWarning("select item");
             var s= ui.item.label;
             Message.showWarning("select "+s);
             $("#workstationCodeTxt").val( ui.item.value);
             $("#nameEnTxt").val(ui.item.nameEn);
             $("#nameCnTxt").val(ui.item.nameCn);
             return true;
           },   
     minLength: 2,
        
   });  
</script>
</body>
</html>