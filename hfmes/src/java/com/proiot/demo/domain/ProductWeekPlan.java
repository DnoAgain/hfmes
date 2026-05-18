package com.proiot.demo.domain;

import java.util.Date;

public class ProductWeekPlan {
	
	
	private String sn;               // planCode in SQL
    private String orderNo;          // sale_num in SQL
    
    private String customerNameCn;   // customer_name_cn in SQL (assuming duplication in mapping)
    private Integer completeQty;     // complete_qty in SQL
    private Integer planQty;         // plan_qty in SQL
    private String productCode;      // product_code in SQL
    private String nameEn;           // name_en in SQL
    private Integer status;          // status in SQL
    private Date planEndTime;        // plan_end_time in SQL

    // Default constructor
    public ProductWeekPlan() {}

    // Parameterized constructor for all fields
    public ProductWeekPlan(String sn, String orderNo,  String customerNameCn,
                           Integer completeQty, Integer planQty, String productCode,
                           String nameEn, Integer status, Date planEndTime) {
        this.sn = sn;
        this.orderNo = orderNo;
        
        this.customerNameCn = customerNameCn;
        this.completeQty = completeQty;
        this.planQty = planQty;
        this.productCode = productCode;
        this.nameEn = nameEn;
        this.status = status;
        this.planEndTime = planEndTime;
    }

    // Getters and Setters
    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

  

    public String getCustomerNameCn() {
        return customerNameCn;
    }

    public void setCustomerNameCn(String customerNameCn) {
        this.customerNameCn = customerNameCn;
    }

    public Integer getCompleteQty() {
        return completeQty;
    }

    public void setCompleteQty(Integer completeQty) {
        this.completeQty = completeQty;
    }

    public Integer getPlanQty() {
        return planQty;
    }

    public void setPlanQty(Integer planQty) {
        this.planQty = planQty;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getPlanEndTime() {
        return planEndTime;
    }

    public void setPlanEndTime(Date planEndTime) {
        this.planEndTime = planEndTime;
    }

    // toString method for easy debugging
    @Override
    public String toString() {
        return "ProductWeekPlan{" +
                "sn='" + sn + '\'' +
                ", orderNo='" + orderNo + '\'' +
                ", customerNameCn='" + customerNameCn + '\'' +
                ", completeQty=" + completeQty +
                ", planQty=" + planQty +
                ", productCode='" + productCode + '\'' +
                ", nameEn='" + nameEn + '\'' +
                ", status=" + status +
                ", planEndTime=" + planEndTime +
                '}';
    }
    
}
