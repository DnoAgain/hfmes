package com.proiot.webservice;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HFWBSRequest {
	@JsonProperty("WERKS")
    private String werks;     // 工厂

    @JsonProperty("B_AEDAT")
    private String bAedat;    // 工单起始修改日期YYYY-MM-DD

    @JsonProperty("E_AEDAT")
    private String eAedat;    // 工单截止修改日期YYYY-MM-DD

    @JsonProperty("D_NO")
    private String dNo;       // 数量（取查询数据的条目）

    @JsonProperty("IV_LAN")
    private String ivLan;     // 默认值为：1，中文

    @JsonProperty("IV_REL")
    private String ivRel;     // 是否已下达(Y:是，N:否)

    @JsonProperty("IV_CLOSE")
    private String ivClose;   // 工单关闭或删除标识(Y:是，N:否)

    @JsonProperty("IV_BOM")
    private String ivBom;     // 获取BOM字段标识

    @JsonProperty("IV_APS")
    private String ivAps;     // 获取APS计划排产时间标识

//    @JsonProperty("IT_ORDER")
//    private List<Item> itOrder;    // 工单号
    @JsonProperty("IT_ORDER")
    private ItemList itOrder; // 工单号


    @JsonProperty("IT_ARBPL")
    private List<Item> itArbpl;    // 工作中心

    @JsonProperty("IT_DISPO")
    private List<Range> itDispo;   // MRP控制者范围

    @JsonProperty("IT_GLTRP")
    private List<DateRange> itGltrp; // 基本完成日期范围

    @JsonProperty("IT_GSTRP")
    private List<DateRange> itGstrp; // 基本开始日期范围

    @JsonProperty("IT_FTRMI")
    private List<DateRange> itFtrmi; // 实际下达日期范围

    @JsonProperty("IT_AUART")
    private List<Range> itAuart;   // 工单类型范围

    @JsonProperty("IT_MATNR")
    private List<Range> itMatnr;   // 物料编码范围
    
    public static class ItemList {
        @JsonProperty("item")
        private List<Item> items = new ArrayList<>();

        public void addItem(Item item) {
            items.add(item);
        }

        public List<Item> getItems() {
            return items;
        }
    }
    // 内部类定义
    public static class Item {
        @JsonProperty("AUFNR")
        private String value; // 通用字段，用于工单号和工作中心

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class Range {
        @JsonProperty("SIGN")
        private String sign;   // 范围类型的行类型中的SIGN组件的类型

        @JsonProperty("OPTION")
        private String option; // 范围类型的行类型中的OPTION组件的类型

        @JsonProperty("LOW")
        private String low;    // 范围低值

        @JsonProperty("HIGH")
        private String high;   // 范围高值

        public String getSign() {
            return sign;
        }

        public void setSign(String sign) {
            this.sign = sign;
        }

        public String getOption() {
            return option;
        }

        public void setOption(String option) {
            this.option = option;
        }

        public String getLow() {
            return low;
        }

        public void setLow(String low) {
            this.low = low;
        }

        public String getHigh() {
            return high;
        }

        public void setHigh(String high) {
            this.high = high;
        }
    }

    public static class DateRange extends Range {
        @JsonProperty("LOW")
        private String low;    // 范围低值（日期格式YYYY-MM-DD）

        @JsonProperty("HIGH")
        private String high;   // 范围高值（日期格式YYYY-MM-DD）

        // getter 和 setter 方法已经继承自 Range
    }

    public String getWerks() {
        return werks;
    }

    public void setWerks(String werks) {
        this.werks = werks;
    }

    public String getbAedat() {
        return bAedat;
    }

    public void setbAedat(String bAedat) {
        this.bAedat = bAedat;
    }

    public String geteAedat() {
        return eAedat;
    }

    public void seteAedat(String eAedat) {
        this.eAedat = eAedat;
    }

    public String getdNo() {
        return dNo;
    }

    public void setdNo(String dNo) {
        this.dNo = dNo;
    }

    public String getIvLan() {
        return ivLan;
    }

    public void setIvLan(String ivLan) {
        this.ivLan = ivLan;
    }

    public String getIvRel() {
        return ivRel;
    }

    public void setIvRel(String ivRel) {
        this.ivRel = ivRel;
    }

    public String getIvClose() {
        return ivClose;
    }

    public void setIvClose(String ivClose) {
        this.ivClose = ivClose;
    }

    public String getIvBom() {
        return ivBom;
    }

    public void setIvBom(String ivBom) {
        this.ivBom = ivBom;
    }

    public String getIvAps() {
        return ivAps;
    }

    public void setIvAps(String ivAps) {
        this.ivAps = ivAps;
    }

    

    public ItemList getItOrder() {
		return itOrder;
	}

	public void setItOrder(ItemList itOrder) {
		this.itOrder = itOrder;
	}

	public List<Item> getItArbpl() {
        return itArbpl;
    }

    public void setItArbpl(List<Item> itArbpl) {
        this.itArbpl = itArbpl;
    }

    public List<Range> getItDispo() {
        return itDispo;
    }

    public void setItDispo(List<Range> itDispo) {
        this.itDispo = itDispo;
    }

    public List<DateRange> getItGltrp() {
        return itGltrp;
    }

    public void setItGltrp(List<DateRange> itGltrp) {
        this.itGltrp = itGltrp;
    }

    public List<DateRange> getItGstrp() {
        return itGstrp;
    }

    public void setItGstrp(List<DateRange> itGstrp) {
        this.itGstrp = itGstrp;
    }

    public List<DateRange> getItFtrmi() {
        return itFtrmi;
    }

    public void setItFtrmi(List<DateRange> itFtrmi) {
        this.itFtrmi = itFtrmi;
    }

    public List<Range> getItAuart() {
        return itAuart;
    }

    public void setItAuart(List<Range> itAuart) {
        this.itAuart = itAuart;
    }

    public List<Range> getItMatnr() {
        return itMatnr;
    }

    public void setItMatnr(List<Range> itMatnr) {
        this.itMatnr = itMatnr;
    }
}
