package com.proiot.product.domain;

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
@Table(name = "product_parameters")
public class ProductParameters extends BaseObject<ProductParameters> {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_parameters_ID_SEQ")
	@SequenceGenerator(name = "product_parameters_ID_SEQ", sequenceName = "product_parameters_id_seq", allocationSize = 1)
	@Column(name = "id")
	private int id;

	@Column(name = "code")
	private String code;
	@Column(name = "name_cn")
	private String nameCn;
	@Column(name = "name_en")
	private String nameEn;
	@Column(name = "product_code")
	private String productCode;
	@Column(name = "parameter_type")
	private int parameterType;
	@Column(name = "number_value")
	private double numberValue;
	@Column(name = "text_value")
	private String textValue;
	@Column(name = "value_operator")
	private int valueOperator;
	@Column(name = "unit_cn")
	private String unitCn;
	@Column(name = "unit_en")
	private String unitEn;

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	@Column(name = "plan_code")
	private String planCode;

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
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

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setParameterType(int parameterType) {
		this.parameterType = parameterType;
	}

	public int getParameterType() {
		return parameterType;
	}

	public void setNumberValue(double numberValue) {
		this.numberValue = numberValue;
	}

	public double getNumberValue() {
		return numberValue;
	}

	public void setTextValue(String textValue) {
		this.textValue = textValue;
	}

	public String getTextValue() {
		return textValue;
	}

	public void setValueOperator(int valueOperator) {
		this.valueOperator = valueOperator;
	}

	public int getValueOperator() {
		return valueOperator;
	}

	public void setUnitCn(String unitCn) {
		this.unitCn = unitCn;
	}

	public String getUnitCn() {
		return unitCn;
	}

	public void setUnitEn(String unitEn) {
		this.unitEn = unitEn;
	}

	public String getUnitEn() {
		return unitEn;
	}

	public String toString() {
		return "className=ProductParameters" + ",id=" + getId() + ",code=" + getCode() + ",createBy=" + getCreateBy()
				+ ",updateBy=" + getUpdateBy() + ",createDatetime=" + getCreateDatetime() + ",updateDatetime="
				+ getUpdateDatetime() + ",version=" + getVersion() + ",nameCn=" + getNameCn() + ",nameEn=" + getNameEn()
				+ ",productCode=" + getProductCode() + ",parameterType=" + getParameterType() + ",numberValue="
				+ getNumberValue() + ",textValue=" + getTextValue() + ",valueOperator=" + getValueOperator()
				+ ",unitCn=" + getUnitCn() + ",unitEn=" + getUnitEn();
	}
}