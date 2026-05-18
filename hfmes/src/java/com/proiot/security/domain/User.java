package com.proiot.security.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Entity;
import javax.persistence.Column;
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
import org.hibernate.annotations.Columns;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.Length;

import com.proiot.frame.domain.BaseObject;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;

@Entity
@Table(name = "sys_user")
public class User extends BaseObject<User> {
	@Id	
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="USRER_ID_SEQ" )
	@SequenceGenerator(name="USRER_ID_SEQ",sequenceName="sys_user_user_id_seq", allocationSize=1)
    private int userId;
	/***默认属性UserNameCn对应的数据库字段是User_NameCN ，仅仅一个下划线，如果改名需要用@Column来映射****/
	
	@Column(name="user_name_cn")   
    private String userNameCN;    
    /*@Size(min = 4, max = 30, message = "用户名必须是4-30字符") 
    @Pattern(regexp="[a-z,A-Z,0-9]\\w{3,29}")*/
    /***4-30个字符，下划线，数字***/
    private String userCode; 
   // @Size(min = 4, max = 50, message = "密码必须是4-50字符")/***4-50个字符，下划线，数字***/
    private String password;
    
    
    @Column(name="user_name_en")   
    private String userNameEN;    
    
    private String email;

    private String lastIp;
    
    
    private Date lastVisit;
    
    @Transient
    private String rePassword;
   /* @Email
    private String email;*/
    
    
    @Column(name="enable")
    private short enable;

    public String getLastIp() {
        return lastIp;
    }

    public void setLastIp(String lastIp) {
        this.lastIp = lastIp;
    }

    public Date getLastVisit() {
        return lastVisit;
    }

    public void setLastVisit(Date lastVisit) {
        this.lastVisit = lastVisit;
    }
    
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserNameCN() {
        return userNameCN;
    }

    public void setUserNameCN(String userNameCN) {
        this.userNameCN = userNameCN;
    }

    public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}
	public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRePassword() {
		return rePassword;
	}

	public void setRePassword(String rePassword) {
		this.rePassword = rePassword;
	}

	public String getUserNameEN() {
		return userNameEN;
	}

	public void setUserNameEN(String userNameEN) {
		this.userNameEN = userNameEN;
	}

	public short getEnable() {
		return enable;
	}

	public void setEnable(short enable) {
		this.enable = enable;
	}

	public String toString(){
    	return "userId:"+userId+",user_code:"+userCode+",userNameCn:"+userNameCN;
    }
    
    /*email 
     * @Pattern(regexp="[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,4}" 
     */

}
