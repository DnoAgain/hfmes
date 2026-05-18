package com.proiot.rgv.domain;





public class RgvStatusDemo {
	 public static final int stationCount=25;
	 
	 public int destions[]=new int[stationCount];
	 public boolean onlines[]=new boolean[stationCount];
	 public boolean completes[]=new boolean[stationCount];
	 public boolean enterEnables[]=new boolean[stationCount];
	 public boolean exitEnables[]=new boolean[stationCount];
	 public boolean exitOngoings[]=new boolean[stationCount];
	 public boolean enterings[]=new boolean[stationCount];
	 public boolean workstationOverloads[]=new boolean[stationCount];
	 public boolean railWarnings[]=new boolean[stationCount];
	 public boolean urgentStops[]=new boolean[stationCount];
	 public boolean menters[]=new boolean[stationCount];
	 public boolean mexits[]=new boolean[stationCount];
	 public boolean mresets[]=new boolean[stationCount];
	 public boolean ioStatus[] =new boolean[15];
	 public boolean rgvEnterExitOverload;
	 public boolean rgvMoveOverload;
	 public boolean rgvRailWarn;
	 public boolean rgvServoMoterWarn;
	 public boolean rgvPrezoneWarn;
	 public boolean rgvBackzoneWarn;
	 public boolean rgvLightCovered;
	 public boolean rgvFull;
	 public boolean rgvRuning;
	 public int rgvCurrentPos;
	 public int rgvDestPos;
	 public boolean plcSystemRunning;
	 public boolean plcBySoftware;
	 public boolean plcOnAutoControll;
	 public boolean combinateUrgent;
	 public boolean oilPumpOverload;
	 public boolean connectPowerOverload;
	 public boolean liftPowerOverload;
	 public boolean phraseFailed;
	 public boolean maintainDoorOpen;
	 
	 public boolean st0Outing;
	 
	
     public boolean st1Lift;
	 public boolean st1Down ;
	 public boolean st1Load ;
	 public boolean st1Unload ;
	 public boolean st14Lift ;
	 public boolean st14Down ;
	 public boolean st14Load ;
	 public boolean st14Unload ;
	 public boolean st22Moveout ;
	 public boolean st22Movein ;
	 public boolean st22Dooropen ;
	 public boolean st22Doorclose ;
	 
	 public boolean isSt0Outing() {
		return st0Outing;
	}
	public void setSt0Outing(boolean st0Outing) {
		this.st0Outing = st0Outing;
	}
	public static int getStationcount() {
		return stationCount;
	}
	public int[] getDestions() {
		return destions;
	}
	public boolean[] getOnlines() {
		return onlines;
	}
	public boolean[] getCompletes() {
		return completes;
	}
	public boolean[] getEnterEnables() {
		return enterEnables;
	}
	public boolean[] getExitEnables() {
		return exitEnables;
	}
	public boolean[] getExitOngoings() {
		return exitOngoings;
	}
	public boolean[] getEnterings() {
		return enterings;
	}
	public boolean[] getWorkstationOverloads() {
		return workstationOverloads;
	}
	public boolean[] getRailWarnings() {
		return railWarnings;
	}
	public boolean[] getUrgentStops() {
		return urgentStops;
	}
	public boolean[] getIoStatus() {
		return ioStatus;
	}
	public boolean isRgvEnterExitOverload() {
		return rgvEnterExitOverload;
	}
	public boolean isRgvMoveOverload() {
		return rgvMoveOverload;
	}
	public boolean isRgvRailWarn() {
		return rgvRailWarn;
	}
	public boolean isRgvServoMoterWarn() {
		return rgvServoMoterWarn;
	}
	public boolean isRgvPrezoneWarn() {
		return rgvPrezoneWarn;
	}
	public boolean isRgvBackzoneWarn() {
		return rgvBackzoneWarn;
	}
	public boolean isRgvLightCovered() {
		return rgvLightCovered;
	}
	public boolean isRgvFull() {
		return rgvFull;
	}
	public boolean isRgvRuning() {
		return rgvRuning;
	}
	public int getRgvCurrentPos() {
		return rgvCurrentPos;
	}
	public int getRgvDestPos() {
		return rgvDestPos;
	}
	public boolean isPlcSystemRunning() {
		return plcSystemRunning;
	}
	public boolean isPlcBySoftware() {
		return plcBySoftware;
	}
	public boolean isPlcOnAutoControll() {
		return plcOnAutoControll;
	}
	public boolean isCombinateUrgent() {
		return combinateUrgent;
	}
	public boolean isOilPumpOverload() {
		return oilPumpOverload;
	}
	public boolean isConnectPowerOverload() {
		return connectPowerOverload;
	}
	public boolean isLiftPowerOverload() {
		return liftPowerOverload;
	}
	public boolean isPhraseFailed() {
		return phraseFailed;
	}
	public boolean isMaintainDoorOpen() {
		return maintainDoorOpen;
	}
	public void setDestions(int[] destions) {
		this.destions = destions;
	}
	public void setOnlines(boolean[] onlines) {
		this.onlines = onlines;
	}
	public void setCompletes(boolean[] completes) {
		this.completes = completes;
	}
	public void setEnterEnables(boolean[] enterEnables) {
		this.enterEnables = enterEnables;
	}
	public void setExitEnables(boolean[] exitEnables) {
		this.exitEnables = exitEnables;
	}
	public void setExitOngoings(boolean[] exitOngoings) {
		this.exitOngoings = exitOngoings;
	}
	public void setEnterings(boolean[] enterings) {
		this.enterings = enterings;
	}
	public void setWorkstationOverloads(boolean[] workstationOverloads) {
		this.workstationOverloads = workstationOverloads;
	}
	public void setRailWarnings(boolean[] railWarnings) {
		this.railWarnings = railWarnings;
	}
	public void setUrgentStops(boolean[] urgentStops) {
		this.urgentStops = urgentStops;
	}
	public void setIoStatus(boolean[] ioStatus) {
		this.ioStatus = ioStatus;
	}
	public void setRgvEnterExitOverload(boolean rgvEnterExitOverload) {
		this.rgvEnterExitOverload = rgvEnterExitOverload;
	}
	public void setRgvMoveOverload(boolean rgvMoveOverload) {
		this.rgvMoveOverload = rgvMoveOverload;
	}
	public void setRgvRailWarn(boolean rgvRailWarn) {
		this.rgvRailWarn = rgvRailWarn;
	}
	public void setRgvServoMoterWarn(boolean rgvServoMoterWarn) {
		this.rgvServoMoterWarn = rgvServoMoterWarn;
	}
	public void setRgvPrezoneWarn(boolean rgvPrezoneWarn) {
		this.rgvPrezoneWarn = rgvPrezoneWarn;
	}
	public void setRgvBackzoneWarn(boolean rgvBackzoneWarn) {
		this.rgvBackzoneWarn = rgvBackzoneWarn;
	}
	public void setRgvLightCovered(boolean rgvLightCovered) {
		this.rgvLightCovered = rgvLightCovered;
	}
	public void setRgvFull(boolean rgvFull) {
		this.rgvFull = rgvFull;
	}
	public void setRgvRuning(boolean rgvRuning) {
		this.rgvRuning = rgvRuning;
	}
	public void setRgvCurrentPos(int rgvCurrentPos) {
		this.rgvCurrentPos = rgvCurrentPos;
	}
	public void setRgvDestPos(int rgvDestPos) {
		this.rgvDestPos = rgvDestPos;
	}
	public void setPlcSystemRunning(boolean plcSystemRunning) {
		this.plcSystemRunning = plcSystemRunning;
	}
	public void setPlcBySoftware(boolean plcBySoftware) {
		this.plcBySoftware = plcBySoftware;
	}
	public void setPlcOnAutoControll(boolean plcOnAutoControll) {
		this.plcOnAutoControll = plcOnAutoControll;
	}
	public void setCombinateUrgent(boolean combinateUrgent) {
		this.combinateUrgent = combinateUrgent;
	}
	public void setOilPumpOverload(boolean oilPumpOverload) {
		this.oilPumpOverload = oilPumpOverload;
	}
	public void setConnectPowerOverload(boolean connectPowerOverload) {
		this.connectPowerOverload = connectPowerOverload;
	}
	public void setLiftPowerOverload(boolean liftPowerOverload) {
		this.liftPowerOverload = liftPowerOverload;
	}
	public void setPhraseFailed(boolean phraseFailed) {
		this.phraseFailed = phraseFailed;
	}
	public void setMaintainDoorOpen(boolean maintainDoorOpen) {
		this.maintainDoorOpen = maintainDoorOpen;
	}
	public RgvStatusDemo() {
		 for(int i=0;i<stationCount;i++) {
			  destions[i]=0;
			 onlines[i]=false;
			 completes[i]=false;
			 enterEnables[i]=false;
			 exitEnables[i]=false;
			 exitOngoings[i]=false;
			 enterings[i]=false;
			 workstationOverloads[i]=false;
			 railWarnings[i]=false;
			 urgentStops[i]=false;
			 
		 }
		 for(int i=1;i<=14 ;i++) {
			 ioStatus[i]=false;
		 }
		 rgvEnterExitOverload=false;
		 rgvMoveOverload=false;
		 rgvRailWarn=false;
		 rgvServoMoterWarn=false;
		 rgvPrezoneWarn=false;
		 rgvBackzoneWarn=false;
		 rgvLightCovered=false;
		 rgvFull=false;
		 rgvRuning=false;
		 rgvCurrentPos=0;
		 rgvDestPos=0;
		 plcSystemRunning=false;
		 plcBySoftware=false;
		 plcOnAutoControll=false;
		 combinateUrgent=false;
		 oilPumpOverload=false;
		 connectPowerOverload=false;
		 liftPowerOverload=false;
		 phraseFailed=false;
		 maintainDoorOpen=false;
		 
	 }
	 
	 private int agvNo=1;
     private int taskNo;
     private int currentPos;
     private int status;
     private int picked;/*** 0- unload, 1- loaded **/
	public int getTaskNo() {
		return taskNo;
	}
	public void setTaskNo(int taskNo) {
		this.taskNo = taskNo;
	}
	public int getCurrentPos() {
		return currentPos;
	}
	public void setCurrentPos(int currentPos) {
		this.currentPos = currentPos;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	
	public int getAgvNo() {
		return agvNo;
	}
	public void setAgvNo(int agvNo) {
		this.agvNo = agvNo;
	}
	public void setPicked(int picked) {
		 this.picked=picked;
	}
	public int getPicked() {
		return picked;
	}
	public boolean[] getMenters() {
		return menters;
	}
	public boolean[] getMexits() {
		return mexits;
	}
	public boolean[] getMresets() {
		return mresets;
	}
	public void setMenters(boolean[] menters) {
		this.menters = menters;
	}
	public void setMexits(boolean[] mexits) {
		this.mexits = mexits;
	}
	public void setMresets(boolean[] mresets) {
		this.mresets = mresets;
	}
	public boolean isSt1Lift() {
		return st1Lift;
	}
	public boolean isSt1Down() {
		return st1Down;
	}
	public boolean isSt1Load() {
		return st1Load;
	}
	public boolean isSt1Unload() {
		return st1Unload;
	}
	public boolean isSt14Lift() {
		return st14Lift;
	}
	public boolean isSt14Down() {
		return st14Down;
	}
	public boolean isSt14Load() {
		return st14Load;
	}
	public boolean isSt14Unload() {
		return st14Unload;
	}
	public boolean isSt22Moveout() {
		return st22Moveout;
	}
	public boolean isSt22Movein() {
		return st22Movein;
	}
	public boolean isSt22Dooropen() {
		return st22Dooropen;
	}
	public boolean isSt22Doorclose() {
		return st22Doorclose;
	}
	public void setSt1Lift(boolean st1Lift) {
		this.st1Lift = st1Lift;
	}
	public void setSt1Down(boolean st1Down) {
		this.st1Down = st1Down;
	}
	public void setSt1Load(boolean st1Load) {
		this.st1Load = st1Load;
	}
	public void setSt1Unload(boolean st1Unload) {
		this.st1Unload = st1Unload;
	}
	public void setSt14Lift(boolean st14Lift) {
		this.st14Lift = st14Lift;
	}
	public void setSt14Down(boolean st14Down) {
		this.st14Down = st14Down;
	}
	public void setSt14Load(boolean st14Load) {
		this.st14Load = st14Load;
	}
	public void setSt14Unload(boolean st14Unload) {
		this.st14Unload = st14Unload;
	}
	public void setSt22Moveout(boolean st22Moveout) {
		this.st22Moveout = st22Moveout;
	}
	public void setSt22Movein(boolean st22Movein) {
		this.st22Movein = st22Movein;
	}
	public void setSt22Dooropen(boolean st22Dooropen) {
		this.st22Dooropen = st22Dooropen;
	}
	public void setSt22Doorclose(boolean st22Doorclose) {
		this.st22Doorclose = st22Doorclose;
	}
     
}

