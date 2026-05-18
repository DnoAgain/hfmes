package com.proiot.rgv.domain;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;  ;

public class RgvDemoUtil {
    public static  RgvStatusDemo getStatusDemo(RgvStatus src) {
       	RgvStatusDemo demo =new RgvStatusDemo();
       	if(src==null) {
       		System.out.println("getStatusDemo src is null ");
       	}
       	demo.setCombinateUrgent(src.getCombinateurgent());
       	demo.setOilPumpOverload(src.getOilpumpoverload());
       	demo.setLiftPowerOverload(src.getLiftpoweroverload());
       	demo.setPhraseFailed(src.getPhrasefailed());
       	demo.setConnectPowerOverload(src.getConnectpoweroverload());
       	demo.setMaintainDoorOpen(src.getMaintaindooropen());
       	demo.setRgvCurrentPos(src.getRgvcurrentpos());
       	demo.setRgvDestPos(src.getRgvdestpos());
       	demo.setRgvEnterExitOverload(src.getRgventerexitoverload());
       	demo.setRgvFull(src.getRgvfull());
       	demo.setRgvLightCovered(src.getRgvlightcovered());
       	demo.setRgvRailWarn(src.getRgvrailwarn());
       	demo.setRgvRuning(src.getRgvruning());
       	demo.setRgvPrezoneWarn(src.getRgvprezonewarn());
       	demo.setRgvBackzoneWarn(src.getRgvbackzonewarn());
       	demo.setPlcBySoftware(src.getPlcbysoftware());
       	demo.setPlcOnAutoControll(src.getPlconautocontroll());
       	demo.setSt1Lift(src.getSt1Lift());
       	demo.setSt1Down(src.getSt1Down());
       	demo.setSt1Load(src.getSt1Load());
       	demo.setSt1Unload(src.getSt1Unload());
       	demo.setSt14Lift(src.getSt14Lift());
       	demo.setSt14Down(src.getSt14Down());
       	demo.setSt14Load(src.getSt14Load());
       	demo.setSt14Unload(src.getSt14Unload());
       	demo.setSt22Moveout(src.getSt22Moveout());
       	demo.setSt22Movein(src.getSt22Movein());
       	demo.setSt22Dooropen(src.getSt22Dooropen());
       	demo.setSt22Doorclose(src.getSt22Doorclose());
       	demo.setDestions(getIntegerArray(src,"getDest"));
       	demo.setOnlines(getBooleanArray(src,"getOnline"));
       	demo.setCompletes(getBooleanArray(src,"getComplete"));
       	demo.setEnterEnables(getBooleanArray(src,"getEnterenable"));
       	demo.setExitEnables(getBooleanArray(src,"getExitenable"));
       	demo.setEnterings(getBooleanArray(src,"getEntering"));
       	demo.setExitOngoings(getBooleanArray(src,"getExitongoing"));
       	demo.setRailWarnings(getBooleanArray(src,"getRailwarning"));
       	demo.setWorkstationOverloads(getBooleanArray(src,"getWorkstationoverload"));
       	demo.setUrgentStops(getBooleanArray(src,"getUrgentstop"));
       	demo.setMenters(getBooleanArray(src,"getMenter"));
       	demo.setMexits(getBooleanArray(src,"getMexit"));
       	demo.setMenters(getBooleanArray(src,"getMenter"));
       	demo.setMresets(getBooleanArray(src,"getMreset"));
       	
       	
       	return demo;
       	
    }

	public static  boolean[] getBooleanArray(RgvStatus src,String methodPre)  {
		boolean retbytes[]=new boolean[24];
		Class rgvStatusClass=src.getClass();
		for(int i=0;i<24;i++) {
			String methodName=methodPre+i;
			try {
				Method method =rgvStatusClass.getMethod(methodName, null);
				Boolean retObj=(Boolean)method.invoke(src, null);
				
				if(retObj.booleanValue()) {
					retbytes[i]=true;
				}else {
					retbytes[i]=false;
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}
		return retbytes;
		
	}
	
	public static int[] getIntegerArray(RgvStatus src,String methodPre) {
		int rets[]=new int[24];
		Class rgvStatusClass=src.getClass();
		for(int i=0;i<24;i++) {
			String methodName=methodPre+i;
			try {
				Method method =rgvStatusClass.getMethod(methodName, null);
				Integer retObj=(Integer)method.invoke(src, null);
				rets[i]=retObj.intValue();
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}
		return rets;
	}
	
	public static void main(String args[]) {
		RgvStatus src =new RgvStatus();
		src.setOnline0(true);
		src.setOnline1(false);
		src.setOnline2(true);
		src.setOnline3(false);
		src.setOnline4(true);
		src.setOnline5(false);
		src.setOnline6(true);
		src.setOnline7(false);
		src.setOnline8(true);
		src.setOnline9(false);
		src.setOnline10(true);
		src.setOnline11(false);
		src.setOnline12(true);
		src.setOnline13(false);
		src.setOnline14(true);
		src.setOnline15(false);
		src.setOnline16(true);
		src.setOnline17(false);
		src.setOnline18(true);
		src.setOnline19(false);
		src.setOnline20(true);
		src.setOnline21(false);
		src.setOnline22(true);
		src.setOnline23(false);
		RgvStatusDemo demo= RgvDemoUtil.getStatusDemo(src);
		
		
	}
}
