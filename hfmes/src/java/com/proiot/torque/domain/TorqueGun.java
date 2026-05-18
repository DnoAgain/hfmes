package com.proiot.torque.domain;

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
@Table(name = "torque_gun")
public class TorqueGun extends BaseObject<TorqueGun> {	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "torque_gun_ID_SEQ")
	@SequenceGenerator(name = "torque_gun_ID_SEQ", sequenceName = "torque_gun_id_seq", allocationSize = 1)
	@Column(name = "id")
	private int id;
	@Column(name = "name_cn")
	private String nameCn;
	@Column(name = "mac_addr")
	private int macAddr;
	@Column(name = "type")
	private String type;
	@Column(name = "name_en")
	private String nameEn;
	@Column(name = "code")
	private String code;
	@Column(name = "control_code")
	private String controlCode;
	@Column(name = "gun_ip")
	private String gunIp;
	@Column(name = "gun_port")
	private String gunPort;
	@Column(name = "gun_pset")
	private String gunPset;
	@Column(name = "gun_jobnum")
	private String gunJobnum;
	@Column(name = "current_job")
	private String currentJob;
	@Column(name = "job_srewnum")
	private int jobSrewnum;
	@Column(name = "gun_status")
	private String gunStatus;
	@Column(name = "current_productsn")
	private String currentProductsn;
	@Column(name = "current_seq")
	private String currentSeq;
	
	@Column(name = "commend_json ")
	private String commendjson ;
	
	@Column(name = "interaction_status")
	private int interactionstatus;
	
	

	public String getCommendjson() {
		return commendjson;
	}

	public void setCommendjson(String commendjson) {
		this.commendjson = commendjson;
	}

	public int getInteractionstatus() {
		return interactionstatus;
	}

	public void setInteractionstatus(int interactionstatus) {
		this.interactionstatus = interactionstatus;
	}

	public void setMacAddr(int macAddr) {
		this.macAddr = macAddr;
	}

	public int getMacAddr() {
		return macAddr;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getType() {
		return type;
	}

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

	public void setControlCode(String controlCode) {
		this.controlCode = controlCode;
	}

	public String getControlCode() {
		return controlCode;
	}

	public void setGunIp(String gunIp) {
		this.gunIp = gunIp;
	}

	public String getGunIp() {
		return gunIp;
	}

	public void setGunPort(String gunPort) {
		this.gunPort = gunPort;
	}

	public String getGunPort() {
		return gunPort;
	}

	public void setGunPset(String gunPset) {
		this.gunPset = gunPset;
	}

	public String getGunPset() {
		return gunPset;
	}

	public void setGunJobnum(String gunJobnum) {
		this.gunJobnum = gunJobnum;
	}

	public String getGunJobnum() {
		return gunJobnum;
	}

	public void setCurrentJob(String currentJob) {
		this.currentJob = currentJob;
	}

	public String getCurrentJob() {
		return currentJob;
	}

	public void setJobSrewnum(int jobSrewnum) {
		this.jobSrewnum = jobSrewnum;
	}

	public int getJobSrewnum() {
		return jobSrewnum;
	}

	public void setGunStatus(String gunStatus) {
		this.gunStatus = gunStatus;
	}

	public String getGunStatus() {
		return gunStatus;
	}

	public String getNameCn() {
		return nameCn;
	}

	public void setNameCn(String nameCn) {
		this.nameCn = nameCn;
	}

	public String getNameEn() {
		return nameEn;
	}

	public void setNameEn(String nameEn) {
		this.nameEn = nameEn;
	}
	
	

	public String getCurrentProductsn() {
		return currentProductsn;
	}

	public void setCurrentProductsn(String currentProductsn) {
		this.currentProductsn = currentProductsn;
	}
	
	public String getCurrentSeq() {
		return currentSeq;
	}

	public void setCurrentSeq(String currentSeq) {
		this.currentSeq = currentSeq;
	}

	public String toString() {
		return "className=TorqueGun" + ",macAddr=" + getMacAddr() + ",type=" + getType() + ",createDatetime="
				+ getCreateDatetime() + ",updateDatetime=" + getUpdateDatetime() + ",version=" + getVersion() + ",id="
				+ getId() + ",code=" + getCode() + ",createBy=" + getCreateBy() + ",updateBy=" + getUpdateBy()
				+ ",controlCode=" + getControlCode() + ",gunIp=" + getGunIp() + ",gunPort=" + getGunPort() + ",gunPset="
				+ getGunPset() + ",gunJobnum=" + getGunJobnum() + ",currentJob=" + getCurrentJob() + ",jobSrewnum="
				+ getJobSrewnum() + ",gunStatus=" + getGunStatus();
	}
}