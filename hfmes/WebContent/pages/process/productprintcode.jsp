<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<head>
     <link rel="stylesheet" href="<%=request.getContextPath()%>/external/bootstrap/css/bootstrap.min.css"> 
	<style>
      #submit{
          clear: both;
      }
      #barcodeTarget,
      #canvasTarget{
        margin-top: 20px;
      } 
      
      .zebra-smallfont_1{
        font-size:0.3pt;
     }
     .zebra-font_1{
        font-size:0.5pt;
     }
     
     .zebra-smallfont{
        clear:both; width: 100%;
         background-color: #FFFFFF; 
         color: #000000; 
         text-align: left; 
         font-size: 10px !important; 
         margin-top: 5px;
     }
     
     
    .noraml_style{
        clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: center; font-size: 10px; margin-top: 5px;
     }
     
      .zebra-font{
        clear:both; width: 100%; 
        background-color: #FFFFFF; 
        color: #000000; 
        text-align: left; 
        font-size: 10px !important;
         margin-top: 5px;
     }
     
     
      
      .div_print{
      position: absolute;
      top: 3px;
      right: 3px;
      height: 120px;
      border:0px solid #000000;
      padding:10px;
      width:400px
      
      }
      
      .info_div{
        width: 90px;
        border:0px solid #000000;
        margin:5px;
        font-size:1pt;
      }
     
      
     
      
      .bar_code{ 
        position: absolute;
        top: 3px;
        width: 180px;
        height: 50px;
        border: 0px solid #F03;
        color:#FFFFFF;
        font-size:1px;
        
        margin:5px;
      }
    
    </style>
    <script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/external/json/json2.js"></script>

</head>


<script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
             
             $(function(){
            	 generateBarcode();
            	});
              function showNotify(){
            		 Message.showSuccessInfo("保存成功",1000);
            	} 
              
             
</script>

						
    <script type="text/javascript">
   
      var dataUrl;
      function generateBarcode(){
    	
        var value = "${serialCode}";
        //var bid=$("#productCodeId").val();
        var bid="${planDetail.productCode}"+"/"+"${planDetail.ratedCurrent}"+"-"+"${planDetail.ratedShortcutSwcurrent}";
        
        if(bid.indexOf(".0")>0){
        	bid=bid.replace(".0","");
        }
        
        var contact= "合同号:"+"${planDetail.orderNo}"+" 客户:"+"${planDetail.customerNameCn}";
        var switchonVoltage= "控制电压:"+"${planDetail.switchonRatedVoltage}";
        var storageVoltage="储能电压:"+"${planDetail.storageRatedVoltage}";
        var lock= "合闸闭锁:";
        if("${planDetail.haveLock}"=="0"){
        	lock=lock+"无";
        }else   if("${planDetail.haveLock}"=="1"){
        	lock=lock+"有";
        }else{
        	lock=lock+"待定";
        }
        
        var carLock= "手车闭锁:"
        if("${planDetail.carLock}"=="0"){
        	carLock=carLock+"无";
        }else if("${planDetail.carLock}"=="1"){
        	carLock=carLock+"有";
        }else{
        	carLock=carLock+"待定";
        }
        
        var skip = "防跳设置:";
        if("${planDetail.skipEnable}"=="0"){
        	skip=skip+"无";
        }else  if("${planDetail.skipEnable}"=="1"){
        	skip=skip+"有";
        }else{
        	skip=skip+"待定";
        }
        
        secondCircuit=" 二次:"+"${planDetail.secondCircuit}";
        	
        /***
          barcode: ean8,ean13,upc,std25,int25,code11,code39,code93,code128,codabar,msi,datamatrix
        ***/
       
        var btype = "code128";
        /**
          render: css, bmp,svg,canvas
        **/
        var renderer = "css";
		
        var settings = {
          output:renderer,
          bgColor: '#FFFFFF',
          color: '#000000',
          barWidth: 1,
          barHeight: 30,
          moduleSize: 50,
          posX: -50,
          posY: 20,
          addQuietZone: 1
        };
     
         $("#barcodeTarget").html("").show().barcode(value, btype, settings);
         $("#typeText").html("型号:"+bid);
         $("#switchOffVoltageText").html(switchonVoltage );
         $("#storageVoltageText").html(storageVoltage);
         
         $("#lockText").html(lock);
         $("#carLockText").html(carLock);
         $("#skipText").html(skip);
         $("#secondCircuitText").html(secondCircuit);
         
         $("#contactNoText").html("合同:"+"${planDetail.orderNo}");
         $("#customerText").html ("客户:"+"${planDetail.customerNameCn}");
         //$("#customerText").html ("客户:客户客户客户客户客户");
         
         $("#chassCarText").html("底盘车:"+"${planDetail.chassisCarModel}");
         $("#div_dadcode").printArea();
        
        
      }
      
     
      
      
    </script>

              
			  
				<div  id="div_dadcode" class="div_print">
				  
				   <table>
				     <tr>
				        <td> <div id="barcodeTarget" class=" col-sm-3" ></div></td>
			            <td> <div id="contactNoText" style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;"></div> 
			                 <div id="customerText" style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;"></div>
			                 <div id="typeText" style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;"></div> 
			            </td>
				     </tr>
				     <tr>
				        <td><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;" id="carLockText"></div></td>
				        <td><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;" id="storageVoltageText"></div></td>
				     </tr>
				     <tr>
				        <td><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;" id="lockText"></div></td>  
				        <td><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -3px;"
				         id="switchOffVoltageText"></div></td>  
				        
				     </tr>
				     <tr>
				        <td ><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -3px;" id="skipText"></div></td>
				        <td ><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -3px;" id="secondCircuitText"></div> </td>
				       
				        
				     </tr>
				     <tr>
				        <td colspan='2'><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;" id="chassCarText"></div></td>  
				        <!-- <td><div style="clear:both; width: 100%; background-color: #FFFFFF; color: #000000; text-align: left; font-size: 10px; margin-top: -1px;"  id="otherText"></div></td>
				     --> 
				     </tr>
				   </table>
			          
			       
			       
				  
				   
               </div>

			
	
	
	