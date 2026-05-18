<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <script>
 var fullscreen=false;
 function setFullScreen(){
	 
	 if(fullscreen){
		 fullscreen=false;
		 $("#screenchoice").text("隐藏菜单栏");
		 $("#sidebar").css({"display":"block"});
		 $(".col-xs-12").css({"padding-left":"0"});
		 $(".col-xs-12").css({"padding-right":"0"});
		 $(".row").css({"padding-left":"0"});
		 $(".row").css({"margin":"0"});
		 //$("#sidebar").removeClass("hide");
		 //$("#sidebar").show();
		 //$("#mainContentDiv").css({"margin-left":"190px"});
	 }else{
		 fullscreen=true;
		 $("#screenchoice").text("显示菜单栏");
		 $("#sidebar").css({"display":"none"});
		 //$("#sidebar").addClass("hide");
		 //$("#sidebar").hide();
		 //$("#mainContentDiv").css({"margin-left":"0px"});
	 }
 }
$(function(){
	 
	 fullscreen=true;
	 $("#screenchoice").text("显示菜单栏");
	 //$("#sidebar").addClass("hide");
	 $("#sidebar").css({"display":"none"});
	 $("#mainContentDiv").css({"margin-left":"0px"});
 });
 </script> 