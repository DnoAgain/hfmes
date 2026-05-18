package com.proiot.security.domain;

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
@Table(name = "sys_role_menu")
public class SysRoleMenu extends BaseObject<SysRoleMenu> {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SYS_ROLE_MENU_ID_SEQ")
	@SequenceGenerator(name = "SYS_ROLE_MENU_ID_SEQ", sequenceName = "sys_role_menu_id_seq", allocationSize = 1)
	private int id;

	@Column(name = "role_code")
	private String roleCode;
	@Column(name = "menu_code")
	private String menuCode;
	@Column(name = "menu_namecn")
	private String menuNamecn;
	@Column(name = "menu_nameen")
	private String menuNameen;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setMenuCode(String menuCode) {
		this.menuCode = menuCode;
	}

	public String getMenuCode() {
		return menuCode;
	}

	public void setMenuNamecn(String menuNamecn) {
		this.menuNamecn = menuNamecn;
	}

	public String getMenuNamecn() {
		return menuNamecn;
	}

	public void setMenuNameen(String menuNameen) {
		this.menuNameen = menuNameen;
	}

	public String getMenuNameen() {
		return menuNameen;
	}

	public String toString() {
		return "className=SysRoleMenu" + ",roleCode=" + getRoleCode()
				+ ",menuCode=" + getMenuCode() + ",menuNamecn="
				+ getMenuNamecn() + ",menuNameen=" + getMenuNameen()
				+ ",createDatetime=" + getCreateDatetime() + ",updateDatetime="
				+ getUpdateDatetime() + ",version=" + getVersion()
				+ ",createBy=" + getCreateBy() + ",updateBy=" + getUpdateBy();
	}
}