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
@Table(name = "sys_user_role")
public class SysUserRole  extends BaseObject<SysUserRole>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="sys_user_role_SEQ")
  @SequenceGenerator(name="sys_user_role_SEQ",sequenceName="sys_user_role_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="role_code")
  private String roleCode;
  @Column(name="user_code")
  private String userCode;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setRoleCode(String roleCode){
     this.roleCode=roleCode;
  }
  public String  getRoleCode( ){
     return roleCode;
  }
  public void setUserCode(String userCode){
     this.userCode=userCode;
  }
  public String  getUserCode( ){
     return userCode;
  }
   public String toString( ){
    return "className=SysUserRole"+
      ",id="+getId( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",roleCode="+getRoleCode( )+
      ",userCode="+getUserCode( ) ;
 }
}