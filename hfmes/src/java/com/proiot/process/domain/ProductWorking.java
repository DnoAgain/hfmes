package com.proiot.process.domain;

import java.io.Serializable;
import java.util.Date;
import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Where;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;

@Entity
@Table(name = "product_working")
public class ProductWorking extends BaseObject<ProductWorking> {
	@Column(name = "name_cn")
	private String nameCn;
	@Column(name = "name_en")
	private String nameEn;
	@Column(name = "breaker_code")
	private String breakerCode;
	@Column(name = "plan_code")
	private String planCode;
	@Id
	@Column(name = "code")
	private String code;
	@Column(name = "order_code")
	private String orderCode;
	@Column(name = "plan_detail_id")
	private int planDetailId;

	@Column(name = "start_datetime")
	private Date startDateTime;
	@Column(name = "end_datetime")
	private Date endDateTime;

	public Date getStartDateTime() {
		return startDateTime;
	}

	public Date getEndDateTime() {
		return endDateTime;
	}

	public void setStartDateTime(Date startDateTime) {
		this.startDateTime = startDateTime;
	}

	public void setEndDateTime(Date endDateTime) {
		this.endDateTime = endDateTime;
	}

	public void setNameCn(String nameCn) {
		this.nameCn = nameCn;
	}

	public String getNameCn() {
		return nameCn;
	}

	public void setNameEn(String nameEn) {
		this.nameEn = nameEn;
	}

	public String getNameEn() {
		return nameEn;
	}

	public void setBreakerCode(String breakerCode) {
		this.breakerCode = breakerCode;
	}

	public String getBreakerCode() {
		return breakerCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}

	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	public String getOrderCode() {
		return orderCode;
	}

	public void setPlanDetailId(int planDetailId) {
		this.planDetailId = planDetailId;
	}

	public int getPlanDetailId() {
		return planDetailId;
	}

	public String toString() {
		return "className=ProductWorking" + ",nameCn=" + getNameCn()
				+ ",nameEn=" + getNameEn() + ",createBy=" + getCreateBy()
				+ ",updateBy=" + getUpdateBy() + ",createDatetime="
				+ getCreateDatetime() + ",updateDatetime="
				+ getUpdateDatetime() + ",version=" + getVersion()
				+ ",breakerCode=" + getBreakerCode() + ",planCode="
				+ getPlanCode() + ",code=" + getCode() + ",orderCode="
				+ getOrderCode() + ",planDetailId=" + getPlanDetailId();
	}
}