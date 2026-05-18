package com.proiot.webservice;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HFEndCompleteRequest {
	@JsonProperty("IV_WERKS")
	private String IV_WERKS;
	@JsonProperty("IT_ORDER")
	private ITOrder IT_ORDER;
	  public static class ITOrder {
	        private List<Item> item;
	
	        public List<Item> getItem() {
	            return item;
	        }
	
	        public void setItem(List<Item> item) {
	            this.item = item;
	        }
	   }
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public static class Item {
		@JsonProperty("AUFNR")
		private String AUFNR;
        private String VORNR;
        private String ARBPL;
        private String ZZPD_UNAME;
        private String ZZPD_MACH;
        private String BUDAT;
        private String AUERU;
        private String GMNGA;
        private String GMEIN;
        private String ISM01;
        private String ILE01;
        private String ISM02;
        private String ILE02;
		public String getAUFNR() {
			return AUFNR;
		}
		public void setAUFNR(String aUFNR) {
			AUFNR = aUFNR;
		}
		public String getVORNR() {
			return VORNR;
		}
		public void setVORNR(String vORNR) {
			VORNR = vORNR;
		}
		public String getARBPL() {
			return ARBPL;
		}
		public void setARBPL(String aRBPL) {
			ARBPL = aRBPL;
		}
		public String getZZPD_UNAME() {
			return ZZPD_UNAME;
		}
		public void setZZPD_UNAME(String zZPD_UNAME) {
			ZZPD_UNAME = zZPD_UNAME;
		}
		public String getZZPD_MACH() {
			return ZZPD_MACH;
		}
		public void setZZPD_MACH(String zZPD_MACH) {
			ZZPD_MACH = zZPD_MACH;
		}
		public String getBUDAT() {
			return BUDAT;
		}
		public void setBUDAT(String bUDAT) {
			BUDAT = bUDAT;
		}
		public String getAUERU() {
			return AUERU;
		}
		public void setAUERU(String aUERU) {
			AUERU = aUERU;
		}
		public String getGMNGA() {
			return GMNGA;
		}
		public void setGMNGA(String gMNGA) {
			GMNGA = gMNGA;
		}
		public String getGMEIN() {
			return GMEIN;
		}
		public void setGMEIN(String gMEIN) {
			GMEIN = gMEIN;
		}
		public String getISM01() {
			return ISM01;
		}
		public void setISM01(String iSM01) {
			ISM01 = iSM01;
		}
		public String getILE01() {
			return ILE01;
		}
		public void setILE01(String iLE01) {
			ILE01 = iLE01;
		}
		public String getISM02() {
			return ISM02;
		}
		public void setISM02(String iSM02) {
			ISM02 = iSM02;
		}
		public String getILE02() {
			return ILE02;
		}
		public void setILE02(String iLE02) {
			ILE02 = iLE02;
		}
        
		
	}
	public String getIV_WERKS() {
		return IV_WERKS;
	}
	public void setIV_WERKS(String iV_WERKS) {
		IV_WERKS = iV_WERKS;
	}
	public ITOrder getIT_ORDER() {
		return IT_ORDER;
	}
	public void setIT_ORDER(ITOrder iT_ORDER) {
		IT_ORDER = iT_ORDER;
	}
	
	
	

}
