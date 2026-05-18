package com.proiot.test;

public class TrimTest {
	public static  String trimZero(String source){
		 int len= source.length();
		 int i= len-1;
		 
		 while(i>=0){
			 if(source.charAt(i)=='0'){
				 source= source.substring(0,i);
			 }
			 i--;
		 }
		 len= source.length();
		 if(source.charAt(len-1)=='.') source= source.substring(0,len-1);
		 return source;
	}
	
	public String getCategory(String wbs) {
		 if(wbs==null) return "";
		 if(wbs.length()<11)return "";
		String s=wbs.substring(9,11);
		System.out.println("s="+s);
		 switch(s) {
		 case  "24":
			 return "DQS-12";
		 case "25":
			 return "DQS-24";
		 case "26":
			 return "DQS-40.5";
		 case "27":
			 return "DQC-12";
		 case "28":
			 return "DQC-24";
		 case "29":
			 return "DQC-40.5";
		 case "30":
			 return "DQC-38";
		 case "41":
			 return "DQK-12";
		 case "42":
			 return "DQK-24";
		 case "44":
			 return "DQN-12";
		 }
		 return "";
	}
	
	public static void main1(String args[]){
		String wbs="P00335/0126";
		TrimTest test=new TrimTest();
		wbs=test.getCategory(wbs);
		System.out.println(wbs);
	}
	public static void main(String args[]){
		String wbs="P00335/0126G01V01";
		int i=wbs.indexOf("V");
		if(i>0)wbs=wbs.substring(0,i);
		System.out.println("wbs="+wbs);
		
	}
}
