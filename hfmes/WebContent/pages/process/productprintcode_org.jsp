<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<head>
	<style>
      #submit{
          clear: both;
      }
      #barcodeTarget,
      #canvasTarget{
        margin-top: 20px;
      } 
      
      .div_dadcode{
      position: absolute;
      top: 3px;
      right: 50px;
      height: 120px;
      border:0px solid #000000;
      padding:10px;
      width:200px
      
      }
      .div_code2{
      position: absolute;
      
      width: 90px;
      right: 60px;
      border:0px solid #000000;
      height:20px;
      margin:5px;
      font-size:1pt;
      }
      
      .div_code{ 
        position: absolute;
        top: 3px;
        right:40px;
        width: 180px;
        height: 90px;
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
        
        var contact= "合同号:"+"${planDetail.orderNo}"+" 客户:"+"${planDetail.customerNameCn}";
        var switchonVoltage= "控制电压:"+"${planDetail.switchonRatedVoltage}";
        var storageVoltage="储能电压:"+"${planDetail.storageRatedVoltage}";
        var lock= "合闸闭锁:";
        if("${planDetail.haveLock}"=="false"){
        	lock=lock+"无";
        }else{
        	lock=lock+"有";
        }
        
        var carLock= "手车闭锁:"
        if("${planDetail.carLock}"=="false"){
        	carLock=carLock+"无";
        }else{
        	carLock=carLock+"有";
        }
        
        var skip = "防跳设置:";
        if("${planDetail.skipEnable}"=="false"){
        	skip=skip+"无";
        }else{
        	skip=skip+"有";
        }
        
        skip=skip+" 二次回路:"+"${planDetail.secondCircuit}";
        	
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
          barHeight: 50,
          moduleSize: 50,
          posX: -50,
          posY: 20,
          addQuietZone: 1
        };
     
         $("#barcodeTarget").html("").show().barcode(value, btype, settings);
         $("#div_code2").html(bid);
         $("#switchOffVoltageText").html(switchonVoltage +"  " +storageVoltage);
         //$("#storageVoltageText").html(storageVoltage);
         
         $("#lockText").html(lock+" "+carLock);
         $("#skipText").html(skip);
         $("#contactText").html(contact);
         $("#div_dadcode").printArea();
         //$("#div_code2").printArea();
       
         //printdiv();
        
      }
      
     
      
      
    </script>

<div class="accordion" id="accordion-parent">
	<div class="accordion-group">
			  <div class="accordion-inner  row">
				<div class="div_dadcode" id="div_dadcode">
			       <div id="barcodeTarget" class="div_code" ></div>
				   <div class="div_code2" id="div_code2"></div>
				   <div class="div_code2" id="switchOffVoltageText"></div>
				   <div class="div_code2" id="storageVoltageText"></div>
				   <div class="div_code2" id="lockText"></div>
				   <div class="div_code2" id="skipText"></div>
				   <div class="div_code2" id="contactText"></div>
               </div>

			</div>
		</div>
	</div>
	
