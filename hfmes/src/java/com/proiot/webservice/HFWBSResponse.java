package com.proiot.webservice;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Date;
import java.util.List;


public class HFWBSResponse {
	 	@JsonProperty("ET_ORDER")
	    private OrderResponseWrapper etOrder;

	 	@JsonProperty("ET_RETURN")
	    private ReturnWrapper etReturn;

	    

	    public OrderResponseWrapper getEtOrder() {
			return etOrder;
		}

		public void setEtOrder(OrderResponseWrapper etOrder) {
			this.etOrder = etOrder;
		}
		
		public ReturnWrapper getEtReturn() {
	        return etReturn;
	    }

	    public void setEtReturn(ReturnWrapper etReturn) {
	        this.etReturn = etReturn;
	    }

		

		public static class OrderResponseWrapper {
	        @JsonProperty("item")
	        private List<OrderResponse> items;

	        

	        public List<OrderResponse> getItems() {
				return items;
			}



			public void setItems(List<OrderResponse> items) {
				this.items = items;
			}



			public static class OrderResponse {
				@JsonProperty("AUFNR")
	            private String aufnr;

	            @JsonProperty("PSMNG")
	            private String psmng;

	            @JsonProperty("MATNR")
	            private String matnr;

	            @JsonProperty("MAKTX")
	            private String maktx;

	            @JsonProperty("WRKST")
	            private String wrkst;

	            @JsonProperty("EXTWG")
	            private String extwg;

	            @JsonProperty("DISPO")
	            private String dispo;

	            @JsonProperty("CUST_ITEM")
	            private String custItem;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("GSTRP")
	            private Date gstrp;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("GLTRP")
	            private Date gltrp;

	            @JsonProperty("ARBPL")
	            private String arbpl;

	            @JsonProperty("KTEXT")
	            private String ktext;

	            @JsonProperty("VERID")
	            private String verid;

	            @JsonProperty("AUART")
	            private String auart;

	            @JsonProperty("STATU_S")
	            private String statuS;

	            @JsonProperty("STATU_U")
	            private String statuU;

	            @JsonProperty("STTXT")
	            private String sttxt;

	            @JsonProperty("KDAUF")
	            private String kdauf;

	            @JsonProperty("KDPOS")
	            private String kdpos;

	            @JsonProperty("KUNNR")
	            private String kunnr;

	            @JsonProperty("NAME_AG")
	            private String nameAg;

	            @JsonProperty("KUNNR_Z1")
	            private String kunnrZ1;

	            @JsonProperty("BSTKD")
	            private String bstkd;

	            @JsonProperty("POSEX")
	            private String posex;

	            @JsonProperty("BSTKD_E")
	            private String bstkdE;

	            @JsonProperty("POSEX_E")
	            private String posexE;

	            @JsonProperty("ZSPEMARK")
	            private String zspemark;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("ERDAT")
	            private Date erdat;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("ERFZEIT")
	            private Date erfzeit;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("AEDAT")
	            private Date aedat;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("AEZEIT")
	            private Date aezeit;

	            @JsonProperty("LTEXT")
	            private String ltext;

	            @JsonProperty("CTEXT")
	            private String ctext;

	            @JsonProperty("DTEXT")
	            private String dtext;

	            @JsonProperty("STEXT")
	            private String stext;

	            @JsonProperty("ZREMARK6")
	            private String zremark6;

	            @JsonProperty("AMEIN")
	            private String amein;

	            @JsonProperty("MEINS")
	            private String meins;

	            @JsonProperty("STLNR")
	            private String stlnr;

	            @JsonProperty("KUNNR_WE")
	            private String kunnrWe;

	            @JsonProperty("LGORT")
	            private String lgort;

	            @JsonProperty("KOSTL")
	            private String kostl;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("FTRMI")
	            private Date ftrmi;

	            @JsonProperty("PSAMG")
	            private String psamg;

	            @JsonProperty("WEMNG")
	            private String wemng;

	            @JsonProperty("PLNUM")
	            private String plnum;

	            @JsonProperty("AUTYP")
	            private String autyp;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("GLUZP")
	            private Date gluzp;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("GSUZP")
	            private Date gsuzp;

	            @JsonProperty("ZZPD_KUNNR")
	            private String zzpdKunnr;

	            @JsonProperty("SORTL")
	            private String sortl;

	            @JsonProperty("MENGE")
	            private String menge;

	            @JsonProperty("PWERK")
	            private String pwerk;

	            @JsonProperty("WERKS")
	            private String werks;

	            @JsonProperty("NAME_WE")
	            private String nameWe;

	            @JsonProperty("NAME_Z1")
	            private String nameZ1;

	            @JsonProperty("ZFBS")
	            private String zfbs;

	            @JsonProperty("PCBZ")
	            private String pcbz;

	            @JsonProperty("PACK_INFO")
	            private String packInfo;

	            @JsonProperty("BQDYXX")
	            private String bqdyxx;

	            @JsonProperty("ZEIVR")
	            private String zeivr;

	            @JsonProperty("BOM_BQ1")
	            private String bomBq1;

	            @JsonProperty("BQ_MTX1")
	            private String bqMtx1;

	            @JsonProperty("BOM_BQ2")
	            private String bomBq2;

	            @JsonProperty("BQ_MTX2")
	            private String bqMtx2;

	            @JsonProperty("BOM_BQ3")
	            private String bomBq3;

	            @JsonProperty("BQ_MTX3")
	            private String bqMtx3;

	            @JsonProperty("BOM_BQ4")
	            private String bomBq4;

	            @JsonProperty("BQ_MTX4")
	            private String bqMtx4;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("LTRMI")
	            private Date ltrmi;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("GSTRS")
	            private Date gstrs;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("GSUZS")
	            private Date gsuzs;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("GLTRS")
	            private Date gltrs;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
	            @JsonProperty("GLUZS")
	            private Date gluzs;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("SODUEDATE")
	            private Date soduedate;

	            @JsonProperty("MES_PC")
	            private String mesPc;

	            @JsonProperty("ZHLBL")
	            private String zhlbl;

	            @JsonProperty("LGORT_K")
	            private String lgortK;

	            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	            @JsonProperty("ZZWLQTR")
	            private Date zzwlqtr;

	            @JsonProperty("UIF13")
	            private String uif13;

	            @JsonProperty("ZZPD_ZEIVR")
	            private String zzpdZeivr;

	            @JsonProperty("ZZPD_MACH")
	            private String zzpdMach;

	            @JsonProperty("ZZPD_UNAME")
	            private String zzpdUname;

	            @JsonProperty("ZZPD_RUFNR")
	            private String zzpdRufnr;

	            @JsonProperty("ZZPD_AUFNR")
	            private String zzpdAufnr;

	            @JsonProperty("ZSGD_QTY")
	            private String zsgdQty;

	            @JsonProperty("POSID")
	            private String posid;

	            @JsonProperty("POST1")
	            private String post1;

				public String getAufnr() {
					return aufnr;
				}

				public void setAufnr(String aufnr) {
					this.aufnr = aufnr;
				}

				public String getPsmng() {
					return psmng;
				}

				public void setPsmng(String psmng) {
					this.psmng = psmng;
				}

				public String getMatnr() {
					return matnr;
				}

				public void setMatnr(String matnr) {
					this.matnr = matnr;
				}

				public String getMaktx() {
					return maktx;
				}

				public void setMaktx(String maktx) {
					this.maktx = maktx;
				}

				public String getWrkst() {
					return wrkst;
				}

				public void setWrkst(String wrkst) {
					this.wrkst = wrkst;
				}

				public String getExtwg() {
					return extwg;
				}

				public void setExtwg(String extwg) {
					this.extwg = extwg;
				}

				public String getDispo() {
					return dispo;
				}

				public void setDispo(String dispo) {
					this.dispo = dispo;
				}

				public String getCustItem() {
					return custItem;
				}

				public void setCustItem(String custItem) {
					this.custItem = custItem;
				}

				public Date getGstrp() {
					return gstrp;
				}

				public void setGstrp(Date gstrp) {
					this.gstrp = gstrp;
				}

				public Date getGltrp() {
					return gltrp;
				}

				public void setGltrp(Date gltrp) {
					this.gltrp = gltrp;
				}

				public String getArbpl() {
					return arbpl;
				}

				public void setArbpl(String arbpl) {
					this.arbpl = arbpl;
				}

				public String getKtext() {
					return ktext;
				}

				public void setKtext(String ktext) {
					this.ktext = ktext;
				}

				public String getVerid() {
					return verid;
				}

				public void setVerid(String verid) {
					this.verid = verid;
				}

				public String getAuart() {
					return auart;
				}

				public void setAuart(String auart) {
					this.auart = auart;
				}

				public String getStatuS() {
					return statuS;
				}

				public void setStatuS(String statuS) {
					this.statuS = statuS;
				}

				public String getStatuU() {
					return statuU;
				}

				public void setStatuU(String statuU) {
					this.statuU = statuU;
				}

				public String getSttxt() {
					return sttxt;
				}

				public void setSttxt(String sttxt) {
					this.sttxt = sttxt;
				}

				public String getKdauf() {
					return kdauf;
				}

				public void setKdauf(String kdauf) {
					this.kdauf = kdauf;
				}

				public String getKdpos() {
					return kdpos;
				}

				public void setKdpos(String kdpos) {
					this.kdpos = kdpos;
				}

				public String getKunnr() {
					return kunnr;
				}

				public void setKunnr(String kunnr) {
					this.kunnr = kunnr;
				}

				public String getNameAg() {
					return nameAg;
				}

				public void setNameAg(String nameAg) {
					this.nameAg = nameAg;
				}

				public String getKunnrZ1() {
					return kunnrZ1;
				}

				public void setKunnrZ1(String kunnrZ1) {
					this.kunnrZ1 = kunnrZ1;
				}

				public String getBstkd() {
					return bstkd;
				}

				public void setBstkd(String bstkd) {
					this.bstkd = bstkd;
				}

				public String getPosex() {
					return posex;
				}

				public void setPosex(String posex) {
					this.posex = posex;
				}

				public String getBstkdE() {
					return bstkdE;
				}

				public void setBstkdE(String bstkdE) {
					this.bstkdE = bstkdE;
				}

				public String getPosexE() {
					return posexE;
				}

				public void setPosexE(String posexE) {
					this.posexE = posexE;
				}

				public String getZspemark() {
					return zspemark;
				}

				public void setZspemark(String zspemark) {
					this.zspemark = zspemark;
				}

				public Date getErdat() {
					return erdat;
				}

				public void setErdat(Date erdat) {
					this.erdat = erdat;
				}

				public Date getErfzeit() {
					return erfzeit;
				}

				public void setErfzeit(Date erfzeit) {
					this.erfzeit = erfzeit;
				}

				public Date getAedat() {
					return aedat;
				}

				public void setAedat(Date aedat) {
					this.aedat = aedat;
				}

				public Date getAezeit() {
					return aezeit;
				}

				public void setAezeit(Date aezeit) {
					this.aezeit = aezeit;
				}

				public String getLtext() {
					return ltext;
				}

				public void setLtext(String ltext) {
					this.ltext = ltext;
				}

				public String getCtext() {
					return ctext;
				}

				public void setCtext(String ctext) {
					this.ctext = ctext;
				}

				public String getDtext() {
					return dtext;
				}

				public void setDtext(String dtext) {
					this.dtext = dtext;
				}

				public String getStext() {
					return stext;
				}

				public void setStext(String stext) {
					this.stext = stext;
				}

				public String getZremark6() {
					return zremark6;
				}

				public void setZremark6(String zremark6) {
					this.zremark6 = zremark6;
				}

				public String getAmein() {
					return amein;
				}

				public void setAmein(String amein) {
					this.amein = amein;
				}

				public String getMeins() {
					return meins;
				}

				public void setMeins(String meins) {
					this.meins = meins;
				}

				public String getStlnr() {
					return stlnr;
				}

				public void setStlnr(String stlnr) {
					this.stlnr = stlnr;
				}

				public String getKunnrWe() {
					return kunnrWe;
				}

				public void setKunnrWe(String kunnrWe) {
					this.kunnrWe = kunnrWe;
				}

				public String getLgort() {
					return lgort;
				}

				public void setLgort(String lgort) {
					this.lgort = lgort;
				}

				public String getKostl() {
					return kostl;
				}

				public void setKostl(String kostl) {
					this.kostl = kostl;
				}

				public Date getFtrmi() {
					return ftrmi;
				}

				public void setFtrmi(Date ftrmi) {
					this.ftrmi = ftrmi;
				}

				public String getPsamg() {
					return psamg;
				}

				public void setPsamg(String psamg) {
					this.psamg = psamg;
				}

				public String getWemng() {
					return wemng;
				}

				public void setWemng(String wemng) {
					this.wemng = wemng;
				}

				public String getPlnum() {
					return plnum;
				}

				public void setPlnum(String plnum) {
					this.plnum = plnum;
				}

				public String getAutyp() {
					return autyp;
				}

				public void setAutyp(String autyp) {
					this.autyp = autyp;
				}

				public Date getGluzp() {
					return gluzp;
				}

				public void setGluzp(Date gluzp) {
					this.gluzp = gluzp;
				}

				public Date getGsuzp() {
					return gsuzp;
				}

				public void setGsuzp(Date gsuzp) {
					this.gsuzp = gsuzp;
				}

				public String getZzpdKunnr() {
					return zzpdKunnr;
				}

				public void setZzpdKunnr(String zzpdKunnr) {
					this.zzpdKunnr = zzpdKunnr;
				}

				public String getSortl() {
					return sortl;
				}

				public void setSortl(String sortl) {
					this.sortl = sortl;
				}

				public String getMenge() {
					return menge;
				}

				public void setMenge(String menge) {
					this.menge = menge;
				}

				public String getPwerk() {
					return pwerk;
				}

				public void setPwerk(String pwerk) {
					this.pwerk = pwerk;
				}

				public String getWerks() {
					return werks;
				}

				public void setWerks(String werks) {
					this.werks = werks;
				}

				public String getNameWe() {
					return nameWe;
				}

				public void setNameWe(String nameWe) {
					this.nameWe = nameWe;
				}

				public String getNameZ1() {
					return nameZ1;
				}

				public void setNameZ1(String nameZ1) {
					this.nameZ1 = nameZ1;
				}

				public String getZfbs() {
					return zfbs;
				}

				public void setZfbs(String zfbs) {
					this.zfbs = zfbs;
				}

				public String getPcbz() {
					return pcbz;
				}

				public void setPcbz(String pcbz) {
					this.pcbz = pcbz;
				}

				public String getPackInfo() {
					return packInfo;
				}

				public void setPackInfo(String packInfo) {
					this.packInfo = packInfo;
				}

				public String getBqdyxx() {
					return bqdyxx;
				}

				public void setBqdyxx(String bqdyxx) {
					this.bqdyxx = bqdyxx;
				}

				public String getZeivr() {
					return zeivr;
				}

				public void setZeivr(String zeivr) {
					this.zeivr = zeivr;
				}

				public String getBomBq1() {
					return bomBq1;
				}

				public void setBomBq1(String bomBq1) {
					this.bomBq1 = bomBq1;
				}

				public String getBqMtx1() {
					return bqMtx1;
				}

				public void setBqMtx1(String bqMtx1) {
					this.bqMtx1 = bqMtx1;
				}

				public String getBomBq2() {
					return bomBq2;
				}

				public void setBomBq2(String bomBq2) {
					this.bomBq2 = bomBq2;
				}

				public String getBqMtx2() {
					return bqMtx2;
				}

				public void setBqMtx2(String bqMtx2) {
					this.bqMtx2 = bqMtx2;
				}

				public String getBomBq3() {
					return bomBq3;
				}

				public void setBomBq3(String bomBq3) {
					this.bomBq3 = bomBq3;
				}

				public String getBqMtx3() {
					return bqMtx3;
				}

				public void setBqMtx3(String bqMtx3) {
					this.bqMtx3 = bqMtx3;
				}

				public String getBomBq4() {
					return bomBq4;
				}

				public void setBomBq4(String bomBq4) {
					this.bomBq4 = bomBq4;
				}

				public String getBqMtx4() {
					return bqMtx4;
				}

				public void setBqMtx4(String bqMtx4) {
					this.bqMtx4 = bqMtx4;
				}

				public Date getLtrmi() {
					return ltrmi;
				}

				public void setLtrmi(Date ltrmi) {
					this.ltrmi = ltrmi;
				}

				public Date getGstrs() {
					return gstrs;
				}

				public void setGstrs(Date gstrs) {
					this.gstrs = gstrs;
				}

				public Date getGsuzs() {
					return gsuzs;
				}

				public void setGsuzs(Date gsuzs) {
					this.gsuzs = gsuzs;
				}

				public Date getGltrs() {
					return gltrs;
				}

				public void setGltrs(Date gltrs) {
					this.gltrs = gltrs;
				}

				public Date getGluzs() {
					return gluzs;
				}

				public void setGluzs(Date gluzs) {
					this.gluzs = gluzs;
				}

				public Date getSoduedate() {
					return soduedate;
				}

				public void setSoduedate(Date soduedate) {
					this.soduedate = soduedate;
				}

				public String getMesPc() {
					return mesPc;
				}

				public void setMesPc(String mesPc) {
					this.mesPc = mesPc;
				}

				public String getZhlbl() {
					return zhlbl;
				}

				public void setZhlbl(String zhlbl) {
					this.zhlbl = zhlbl;
				}

				public String getLgortK() {
					return lgortK;
				}

				public void setLgortK(String lgortK) {
					this.lgortK = lgortK;
				}

				public Date getZzwlqtr() {
					return zzwlqtr;
				}

				public void setZzwlqtr(Date zzwlqtr) {
					this.zzwlqtr = zzwlqtr;
				}

				public String getUif13() {
					return uif13;
				}

				public void setUif13(String uif13) {
					this.uif13 = uif13;
				}

				public String getZzpdZeivr() {
					return zzpdZeivr;
				}

				public void setZzpdZeivr(String zzpdZeivr) {
					this.zzpdZeivr = zzpdZeivr;
				}

				public String getZzpdMach() {
					return zzpdMach;
				}

				public void setZzpdMach(String zzpdMach) {
					this.zzpdMach = zzpdMach;
				}

				public String getZzpdUname() {
					return zzpdUname;
				}

				public void setZzpdUname(String zzpdUname) {
					this.zzpdUname = zzpdUname;
				}

				public String getZzpdRufnr() {
					return zzpdRufnr;
				}

				public void setZzpdRufnr(String zzpdRufnr) {
					this.zzpdRufnr = zzpdRufnr;
				}

				public String getZzpdAufnr() {
					return zzpdAufnr;
				}

				public void setZzpdAufnr(String zzpdAufnr) {
					this.zzpdAufnr = zzpdAufnr;
				}

				public String getZsgdQty() {
					return zsgdQty;
				}

				public void setZsgdQty(String zsgdQty) {
					this.zsgdQty = zsgdQty;
				}

				public String getPosid() {
					return posid;
				}

				public void setPosid(String posid) {
					this.posid = posid;
				}

				public String getPost1() {
					return post1;
				}

				public void setPost1(String post1) {
					this.post1 = post1;
				}
	            
	            
  
	        }
	    }

		 public static class ReturnWrapper {
		        @JsonProperty("item")
		        private List<Return> items;

		        

		        public List<Return> getItems() {
					return items;
				}



				public void setItems(List<Return> items) {
					this.items = items;
				}



				public static class Return {
		            @JsonProperty("TYPE")
		            private String type;

		            @JsonProperty("ID")
		            private String id;

		            @JsonProperty("NUMBER")
		            private String number;

		            @JsonProperty("MESSAGE")
		            private String message;

		            @JsonProperty("LOG_NO")
		            private String logNo;

		            @JsonProperty("LOG_MSG_NO")
		            private String logMsgNo;

		            @JsonProperty("MESSAGE_V1")
		            private String messageV1;

		            @JsonProperty("MESSAGE_V2")
		            private String messageV2;

		            @JsonProperty("MESSAGE_V3")
		            private String messageV3;

		            @JsonProperty("MESSAGE_V4")
		            private String messageV4;

		            @JsonProperty("PARAMETER")
		            private String parameter;

		            @JsonProperty("ROW")
		            private int row;

		            @JsonProperty("FIELD")
		            private String field;

		            @JsonProperty("SYSTEM")
		            private String system;

					public String getType() {
						return type;
					}

					public void setType(String type) {
						this.type = type;
					}

					public String getId() {
						return id;
					}

					public void setId(String id) {
						this.id = id;
					}

					public String getNumber() {
						return number;
					}

					public void setNumber(String number) {
						this.number = number;
					}

					public String getMessage() {
						return message;
					}

					public void setMessage(String message) {
						this.message = message;
					}

					public String getLogNo() {
						return logNo;
					}

					public void setLogNo(String logNo) {
						this.logNo = logNo;
					}

					public String getLogMsgNo() {
						return logMsgNo;
					}

					public void setLogMsgNo(String logMsgNo) {
						this.logMsgNo = logMsgNo;
					}

					public String getMessageV1() {
						return messageV1;
					}

					public void setMessageV1(String messageV1) {
						this.messageV1 = messageV1;
					}

					public String getMessageV2() {
						return messageV2;
					}

					public void setMessageV2(String messageV2) {
						this.messageV2 = messageV2;
					}

					public String getMessageV3() {
						return messageV3;
					}

					public void setMessageV3(String messageV3) {
						this.messageV3 = messageV3;
					}

					public String getMessageV4() {
						return messageV4;
					}

					public void setMessageV4(String messageV4) {
						this.messageV4 = messageV4;
					}

					public String getParameter() {
						return parameter;
					}

					public void setParameter(String parameter) {
						this.parameter = parameter;
					}

					public int getRow() {
						return row;
					}

					public void setRow(int row) {
						this.row = row;
					}

					public String getField() {
						return field;
					}

					public void setField(String field) {
						this.field = field;
					}

					public String getSystem() {
						return system;
					}

					public void setSystem(String system) {
						this.system = system;
					}

		            
		        }
		    }

}
