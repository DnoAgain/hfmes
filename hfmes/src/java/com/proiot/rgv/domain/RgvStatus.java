package com.proiot.rgv.domain;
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
@Table(name = "rgv_status")
public class RgvStatus  extends BaseObject<RgvStatus>{
  @Id
  @Column(name="id")
  private int id;
  @Column(name="dest_0")
  private int dest0;
  @Column(name="dest_1")
  private int dest1;
  @Column(name="dest_2")
  private int dest2;
  @Column(name="dest_3")
  private int dest3;
  @Column(name="dest_4")
  private int dest4;
  @Column(name="dest_5")
  private int dest5;
  @Column(name="dest_6")
  private int dest6;
  @Column(name="dest_7")
  private int dest7;
  @Column(name="dest_8")
  private int dest8;
  @Column(name="dest_9")
  private int dest9;
  @Column(name="dest_10")
  private int dest10;
  @Column(name="dest_11")
  private int dest11;
  @Column(name="dest_12")
  private int dest12;
  @Column(name="dest_13")
  private int dest13;
  @Column(name="dest_14")
  private int dest14;
  @Column(name="dest_15")
  private int dest15;
  @Column(name="dest_16")
  private int dest16;
  @Column(name="dest_17")
  private int dest17;
  @Column(name="dest_18")
  private int dest18;
  @Column(name="dest_19")
  private int dest19;
  @Column(name="dest_20")
  private int dest20;
  @Column(name="dest_21")
  private int dest21;
  @Column(name="dest_22")
  private int dest22;
  @Column(name="dest_23")
  private int dest23;
  @Column(name="online_0")
  private boolean online0;
  @Column(name="online_1")
  private boolean online1;
  @Column(name="online_2")
  private boolean online2;
  @Column(name="online_3")
  private boolean online3;
  @Column(name="online_4")
  private boolean online4;
  @Column(name="online_5")
  private boolean online5;
  @Column(name="online_6")
  private boolean online6;
  @Column(name="online_7")
  private boolean online7;
  @Column(name="online_8")
  private boolean online8;
  @Column(name="online_9")
  private boolean online9;
  @Column(name="online_10")
  private boolean online10;
  @Column(name="online_11")
  private boolean online11;
  @Column(name="online_12")
  private boolean online12;
  @Column(name="online_13")
  private boolean online13;
  @Column(name="online_14")
  private boolean online14;
  @Column(name="online_15")
  private boolean online15;
  @Column(name="online_16")
  private boolean online16;
  @Column(name="online_17")
  private boolean online17;
  @Column(name="online_18")
  private boolean online18;
  @Column(name="online_19")
  private boolean online19;
  @Column(name="online_20")
  private boolean online20;
  @Column(name="online_21")
  private boolean online21;
  @Column(name="online_22")
  private boolean online22;
  @Column(name="online_23")
  private boolean online23;
  @Column(name="complete_0")
  private boolean complete0;
  @Column(name="complete_1")
  private boolean complete1;
  @Column(name="complete_2")
  private boolean complete2;
  @Column(name="complete_3")
  private boolean complete3;
  @Column(name="complete_4")
  private boolean complete4;
  @Column(name="complete_5")
  private boolean complete5;
  @Column(name="complete_6")
  private boolean complete6;
  @Column(name="complete_7")
  private boolean complete7;
  @Column(name="complete_8")
  private boolean complete8;
  @Column(name="complete_9")
  private boolean complete9;
  @Column(name="complete_10")
  private boolean complete10;
  @Column(name="complete_11")
  private boolean complete11;
  @Column(name="complete_12")
  private boolean complete12;
  @Column(name="complete_13")
  private boolean complete13;
  @Column(name="complete_14")
  private boolean complete14;
  @Column(name="complete_15")
  private boolean complete15;
  @Column(name="complete_16")
  private boolean complete16;
  @Column(name="complete_17")
  private boolean complete17;
  @Column(name="complete_18")
  private boolean complete18;
  @Column(name="complete_19")
  private boolean complete19;
  @Column(name="complete_20")
  private boolean complete20;
  @Column(name="complete_21")
  private boolean complete21;
  @Column(name="complete_22")
  private boolean complete22;
  @Column(name="complete_23")
  private boolean complete23;
  @Column(name="enterenable_0")
  private boolean enterenable0;
  @Column(name="enterenable_1")
  private boolean enterenable1;
  @Column(name="enterenable_2")
  private boolean enterenable2;
  @Column(name="enterenable_3")
  private boolean enterenable3;
  @Column(name="enterenable_4")
  private boolean enterenable4;
  @Column(name="enterenable_5")
  private boolean enterenable5;
  @Column(name="enterenable_6")
  private boolean enterenable6;
  @Column(name="enterenable_7")
  private boolean enterenable7;
  @Column(name="enterenable_8")
  private boolean enterenable8;
  @Column(name="enterenable_9")
  private boolean enterenable9;
  @Column(name="enterenable_10")
  private boolean enterenable10;
  @Column(name="enterenable_11")
  private boolean enterenable11;
  @Column(name="enterenable_12")
  private boolean enterenable12;
  @Column(name="enterenable_13")
  private boolean enterenable13;
  @Column(name="enterenable_14")
  private boolean enterenable14;
  @Column(name="enterenable_15")
  private boolean enterenable15;
  @Column(name="enterenable_16")
  private boolean enterenable16;
  @Column(name="enterenable_17")
  private boolean enterenable17;
  @Column(name="enterenable_18")
  private boolean enterenable18;
  @Column(name="enterenable_19")
  private boolean enterenable19;
  @Column(name="enterenable_20")
  private boolean enterenable20;
  @Column(name="enterenable_21")
  private boolean enterenable21;
  @Column(name="enterenable_22")
  private boolean enterenable22;
  @Column(name="enterenable_23")
  private boolean enterenable23;
  @Column(name="exitenable_0")
  private boolean exitenable0;
  @Column(name="exitenable_1")
  private boolean exitenable1;
  @Column(name="exitenable_2")
  private boolean exitenable2;
  @Column(name="exitenable_3")
  private boolean exitenable3;
  @Column(name="exitenable_4")
  private boolean exitenable4;
  @Column(name="exitenable_5")
  private boolean exitenable5;
  @Column(name="exitenable_6")
  private boolean exitenable6;
  @Column(name="exitenable_7")
  private boolean exitenable7;
  @Column(name="exitenable_8")
  private boolean exitenable8;
  @Column(name="exitenable_9")
  private boolean exitenable9;
  @Column(name="exitenable_10")
  private boolean exitenable10;
  @Column(name="exitenable_11")
  private boolean exitenable11;
  @Column(name="exitenable_12")
  private boolean exitenable12;
  @Column(name="exitenable_13")
  private boolean exitenable13;
  @Column(name="exitenable_14")
  private boolean exitenable14;
  @Column(name="exitenable_15")
  private boolean exitenable15;
  @Column(name="exitenable_16")
  private boolean exitenable16;
  @Column(name="exitenable_17")
  private boolean exitenable17;
  @Column(name="exitenable_18")
  private boolean exitenable18;
  @Column(name="exitenable_19")
  private boolean exitenable19;
  @Column(name="exitenable_20")
  private boolean exitenable20;
  @Column(name="exitenable_21")
  private boolean exitenable21;
  @Column(name="exitenable_22")
  private boolean exitenable22;
  @Column(name="exitenable_23")
  private boolean exitenable23;
  @Column(name="exitongoing_0")
  private boolean exitongoing0;
  @Column(name="exitongoing_1")
  private boolean exitongoing1;
  @Column(name="exitongoing_2")
  private boolean exitongoing2;
  @Column(name="exitongoing_3")
  private boolean exitongoing3;
  @Column(name="exitongoing_4")
  private boolean exitongoing4;
  @Column(name="exitongoing_5")
  private boolean exitongoing5;
  @Column(name="exitongoing_6")
  private boolean exitongoing6;
  @Column(name="exitongoing_7")
  private boolean exitongoing7;
  @Column(name="exitongoing_8")
  private boolean exitongoing8;
  @Column(name="exitongoing_9")
  private boolean exitongoing9;
  @Column(name="exitongoing_10")
  private boolean exitongoing10;
  @Column(name="exitongoing_11")
  private boolean exitongoing11;
  @Column(name="exitongoing_12")
  private boolean exitongoing12;
  @Column(name="exitongoing_13")
  private boolean exitongoing13;
  @Column(name="exitongoing_14")
  private boolean exitongoing14;
  @Column(name="exitongoing_15")
  private boolean exitongoing15;
  @Column(name="exitongoing_16")
  private boolean exitongoing16;
  @Column(name="exitongoing_17")
  private boolean exitongoing17;
  @Column(name="exitongoing_18")
  private boolean exitongoing18;
  @Column(name="exitongoing_19")
  private boolean exitongoing19;
  @Column(name="exitongoing_20")
  private boolean exitongoing20;
  @Column(name="exitongoing_21")
  private boolean exitongoing21;
  @Column(name="exitongoing_22")
  private boolean exitongoing22;
  @Column(name="exitongoing_23")
  private boolean exitongoing23;
  
  
  @Column(name="entering_0")
  private boolean entering0;
  @Column(name="entering_1")
  private boolean entering1;
  @Column(name="entering_2")
  private boolean entering2;
  @Column(name="entering_3")
  private boolean entering3;
  @Column(name="entering_4")
  private boolean entering4;
  @Column(name="entering_5")
  private boolean entering5;
  @Column(name="entering_6")
  private boolean entering6;
  @Column(name="entering_7")
  private boolean entering7;
  @Column(name="entering_8")
  private boolean entering8;
  @Column(name="entering_9")
  private boolean entering9;
  @Column(name="entering_10")
  private boolean entering10;
  @Column(name="entering_11")
  private boolean entering11;
  @Column(name="entering_12")
  private boolean entering12;
  @Column(name="entering_13")
  private boolean entering13;
  @Column(name="entering_14")
  private boolean entering14;
  @Column(name="entering_15")
  private boolean entering15;
  @Column(name="entering_16")
  private boolean entering16;
  @Column(name="entering_17")
  private boolean entering17;
  @Column(name="entering_18")
  private boolean entering18;
  @Column(name="entering_19")
  private boolean entering19;
  @Column(name="entering_20")
  private boolean entering20;
  @Column(name="entering_21")
  private boolean entering21;
  @Column(name="entering_22")
  private boolean entering22;
  @Column(name="entering_23")
  private boolean entering23;
  
  @Column(name="st0_outing")
  private boolean st0Outing;
  
  @Column(name="workstationoverload_0")
  private boolean workstationoverload0;
  @Column(name="workstationoverload_1")
  private boolean workstationoverload1;
  @Column(name="workstationoverload_2")
  private boolean workstationoverload2;
  @Column(name="workstationoverload_3")
  private boolean workstationoverload3;
  @Column(name="workstationoverload_4")
  private boolean workstationoverload4;
  @Column(name="workstationoverload_5")
  private boolean workstationoverload5;
  @Column(name="workstationoverload_6")
  private boolean workstationoverload6;
  @Column(name="workstationoverload_7")
  private boolean workstationoverload7;
  @Column(name="workstationoverload_8")
  private boolean workstationoverload8;
  @Column(name="workstationoverload_9")
  private boolean workstationoverload9;
  @Column(name="workstationoverload_10")
  private boolean workstationoverload10;
  @Column(name="workstationoverload_11")
  private boolean workstationoverload11;
  @Column(name="workstationoverload_12")
  private boolean workstationoverload12;
  @Column(name="workstationoverload_13")
  private boolean workstationoverload13;
  @Column(name="workstationoverload_14")
  private boolean workstationoverload14;
  @Column(name="workstationoverload_15")
  private boolean workstationoverload15;
  @Column(name="workstationoverload_16")
  private boolean workstationoverload16;
  @Column(name="workstationoverload_17")
  private boolean workstationoverload17;
  @Column(name="workstationoverload_18")
  private boolean workstationoverload18;
  @Column(name="workstationoverload_19")
  private boolean workstationoverload19;
  @Column(name="workstationoverload_20")
  private boolean workstationoverload20;
  @Column(name="workstationoverload_21")
  private boolean workstationoverload21;
  @Column(name="workstationoverload_22")
  private boolean workstationoverload22;
  @Column(name="workstationoverload_23")
  private boolean workstationoverload23;
  @Column(name="railwarning_0")
  private boolean railwarning0;
  @Column(name="railwarning_1")
  private boolean railwarning1;
  @Column(name="railwarning_2")
  private boolean railwarning2;
  @Column(name="railwarning_3")
  private boolean railwarning3;
  @Column(name="railwarning_4")
  private boolean railwarning4;
  @Column(name="railwarning_5")
  private boolean railwarning5;
  @Column(name="railwarning_6")
  private boolean railwarning6;
  @Column(name="railwarning_7")
  private boolean railwarning7;
  @Column(name="railwarning_8")
  private boolean railwarning8;
  @Column(name="railwarning_9")
  private boolean railwarning9;
  @Column(name="railwarning_10")
  private boolean railwarning10;
  @Column(name="railwarning_11")
  private boolean railwarning11;
  @Column(name="railwarning_12")
  private boolean railwarning12;
  @Column(name="railwarning_13")
  private boolean railwarning13;
  @Column(name="railwarning_14")
  private boolean railwarning14;
  @Column(name="railwarning_15")
  private boolean railwarning15;
  @Column(name="railwarning_16")
  private boolean railwarning16;
  @Column(name="railwarning_17")
  private boolean railwarning17;
  @Column(name="railwarning_18")
  private boolean railwarning18;
  @Column(name="railwarning_19")
  private boolean railwarning19;
  @Column(name="railwarning_20")
  private boolean railwarning20;
  @Column(name="railwarning_21")
  private boolean railwarning21;
  @Column(name="railwarning_22")
  private boolean railwarning22;
  @Column(name="railwarning_23")
  private boolean railwarning23;
  @Column(name="urgentstop_0")
  private boolean urgentstop0;
  @Column(name="urgentstop_1")
  private boolean urgentstop1;
  @Column(name="urgentstop_2")
  private boolean urgentstop2;
  @Column(name="urgentstop_3")
  private boolean urgentstop3;
  @Column(name="urgentstop_4")
  private boolean urgentstop4;
  @Column(name="urgentstop_5")
  private boolean urgentstop5;
  @Column(name="urgentstop_6")
  private boolean urgentstop6;
  @Column(name="urgentstop_7")
  private boolean urgentstop7;
  @Column(name="urgentstop_8")
  private boolean urgentstop8;
  @Column(name="urgentstop_9")
  private boolean urgentstop9;
  @Column(name="urgentstop_10")
  private boolean urgentstop10;
  @Column(name="urgentstop_11")
  private boolean urgentstop11;
  @Column(name="urgentstop_12")
  private boolean urgentstop12;
  @Column(name="urgentstop_13")
  private boolean urgentstop13;
  @Column(name="urgentstop_14")
  private boolean urgentstop14;
  @Column(name="urgentstop_15")
  private boolean urgentstop15;
  @Column(name="urgentstop_16")
  private boolean urgentstop16;
  @Column(name="urgentstop_17")
  private boolean urgentstop17;
  @Column(name="urgentstop_18")
  private boolean urgentstop18;
  @Column(name="urgentstop_19")
  private boolean urgentstop19;
  @Column(name="urgentstop_20")
  private boolean urgentstop20;
  @Column(name="urgentstop_21")
  private boolean urgentstop21;
  @Column(name="urgentstop_22")
  private boolean urgentstop22;
  @Column(name="urgentstop_23")
  private boolean urgentstop23;
  @Column(name="iostatus_0")
  private boolean iostatus0;
  @Column(name="iostatus_1")
  private boolean iostatus1;
  @Column(name="iostatus_2")
  private boolean iostatus2;
  @Column(name="iostatus_3")
  private boolean iostatus3;
  @Column(name="iostatus_4")
  private boolean iostatus4;
  @Column(name="iostatus_5")
  private boolean iostatus5;
  @Column(name="iostatus_6")
  private boolean iostatus6;
  @Column(name="iostatus_7")
  private boolean iostatus7;
  @Column(name="iostatus_8")
  private boolean iostatus8;
  @Column(name="iostatus_9")
  private boolean iostatus9;
  @Column(name="iostatus_10")
  private boolean iostatus10;
  @Column(name="iostatus_11")
  private boolean iostatus11;
  @Column(name="iostatus_12")
  private boolean iostatus12;
  @Column(name="iostatus_13")
  private boolean iostatus13;
  @Column(name="iostatus_14")
  private boolean iostatus14;
  @Column(name="rgventerexitoverload")
  private boolean rgventerexitoverload;
  @Column(name="rgvmoveoverload")
  private boolean rgvmoveoverload;
  @Column(name="rgvrailwarn")
  private boolean rgvrailwarn;
  @Column(name="rgvservomoterwarn")
  private boolean rgvservomoterwarn;
  @Column(name="rgvprezonewarn")
  private boolean rgvprezonewarn;
  @Column(name="rgvbackzonewarn")
  private boolean rgvbackzonewarn;
  @Column(name="rgvlightcovered")
  private boolean rgvlightcovered;
  @Column(name="rgvfull")
  private boolean rgvfull;
  @Column(name="rgvruning")
  private boolean rgvruning;
  @Column(name="rgvcurrentpos")
  private int rgvcurrentpos;
  @Column(name="rgvdestpos")
  private int rgvdestpos;
  @Column(name="plcsystemrunning")
  private boolean plcsystemrunning;
  @Column(name="plcbysoftware")
  private boolean plcbysoftware;
  @Column(name="plconautocontroll")
  private boolean plconautocontroll;
  @Column(name="combinateurgent")
  private boolean combinateurgent;
  @Column(name="oilpumpoverload")
  private boolean oilpumpoverload;
  @Column(name="connectpoweroverload")
  private boolean connectpoweroverload;
  @Column(name="liftpoweroverload")
  private boolean liftpoweroverload;
  @Column(name="phrasefailed")
  private boolean phrasefailed;
  @Column(name="maintaindooropen")
  private boolean maintaindooropen;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  
  
     @Column(name="st1_lift")
     public boolean st1Lift;
     @Column(name="st1_down")
	 public boolean st1Down ;
     @Column(name="st1_load")
	 public boolean st1Load ;
     @Column(name="st1_unload")
	 public boolean st1Unload ;
     @Column(name="st14_lift")
	 public boolean st14Lift ;
     @Column(name="st14_down")
	 public boolean st14Down ;
     @Column(name="st14_load")
	 public boolean  st14Load ;
     @Column(name="st14_unload")
	 public boolean  st14Unload ;
     @Column(name="st22_moveout")
	 public boolean st22Moveout ;
     @Column(name="st22_movein")
	 public boolean st22Movein ;
     @Column(name="st22_dooropen")
	 public boolean st22Dooropen ;
     @Column(name="st22_doorclose")
	 public boolean st22Doorclose ;
     
     @Column(name="menter_0")
     public boolean menter0;
     
     @Column(name="menter_1")
     public boolean menter1;
     @Column(name="menter_2")
     public boolean menter2;
     @Column(name="menter_3")
     public boolean menter3;
     @Column(name="menter_4")
     public boolean menter4;
     @Column(name="menter_5")
     public boolean menter5;
     @Column(name="menter_6")
     public boolean menter6;
     @Column(name="menter_7")
     public boolean menter7;
     @Column(name="menter_8")
     public boolean menter8;
     @Column(name="menter_9")
     public boolean menter9;
     @Column(name="menter_10")
     public boolean menter10;
     @Column(name="menter_11")
     public boolean menter11;
     @Column(name="menter_12")
     public boolean menter12;
     @Column(name="menter_13")
     public boolean menter13;
     @Column(name="menter_14")
     public boolean menter14;
     @Column(name="menter_15")
     public boolean menter15;
     @Column(name="menter_16")
     public boolean menter16;
     @Column(name="menter_17")
     public boolean menter17;
     @Column(name="menter_18")
     public boolean menter18;
     @Column(name="menter_19")
     public boolean menter19;
     @Column(name="menter_20")
     public boolean menter20;
     @Column(name="menter_21")
     public boolean menter21;
     @Column(name="menter_22")
     public boolean menter22;
     @Column(name="menter_23")
     public boolean menter23;
     
     @Column(name="mexit_0")
     public boolean mexit0;
     @Column(name="mexit_1")
     public boolean mexit1;
     @Column(name="mexit_2")
     public boolean mexit2;
     @Column(name="mexit_3")
     public boolean mexit3;
     @Column(name="mexit_4")
     public boolean mexit4;
     @Column(name="mexit_5")
     public boolean mexit5;
     @Column(name="mexit_6")
     public boolean mexit6;
     @Column(name="mexit_7")
     public boolean mexit7;
     @Column(name="mexit_8")
     public boolean mexit8;
     @Column(name="mexit_9")
     public boolean mexit9;
     @Column(name="mexit_10")
     public boolean mexit10;
     @Column(name="mexit_11")
     public boolean mexit11;
     @Column(name="mexit_12")
     public boolean mexit12;
     @Column(name="mexit_13")
     public boolean mexit13;
     @Column(name="mexit_14")
     public boolean mexit14;
     @Column(name="mexit_15")
     public boolean mexit15;
     @Column(name="mexit_16")
     public boolean mexit16;
     @Column(name="mexit_17")
     public boolean mexit17;
     @Column(name="mexit_18")
     public boolean mexit18;
     @Column(name="mexit_19")
     public boolean mexit19;
     @Column(name="mexit_20")
     public boolean mexit20;
     @Column(name="mexit_21")
     public boolean mexit21;
     @Column(name="mexit_22")
     public boolean mexit22;
     @Column(name="mexit_23")
     public boolean mexit23;
     
     @Column(name="mreset_0")
     public boolean mreset0;
     @Column(name="mreset_1")
     public boolean mreset1;
     @Column(name="mreset_2")
     public boolean mreset2;
     @Column(name="mreset_3")
     public boolean mreset3;
     @Column(name="mreset_4")
     public boolean mreset4;
     @Column(name="mreset_5")
     public boolean mreset5;
     @Column(name="mreset_6")
     public boolean mreset6;
     @Column(name="mreset_7")
     public boolean mreset7;
     @Column(name="mreset_8")
     public boolean mreset8;
     @Column(name="mreset_9")
     public boolean mreset9;
     @Column(name="mreset_10")
     public boolean mreset10;
     @Column(name="mreset_11")
     public boolean mreset11;
     @Column(name="mreset_12")
     public boolean mreset12;
     @Column(name="mreset_13")
     public boolean mreset13;
     @Column(name="mreset_14")
     public boolean mreset14;
     @Column(name="mreset_15")
     public boolean mreset15;
     @Column(name="mreset_16")
     public boolean mreset16;
     @Column(name="mreset_17")
     public boolean mreset17;
     @Column(name="mreset_18")
     public boolean mreset18;
     @Column(name="mreset_19")
     public boolean mreset19;
     @Column(name="mreset_20")
     public boolean mreset20;
     @Column(name="mreset_21")
     public boolean mreset21;
     @Column(name="mreset_22")
     public boolean mreset22;
     @Column(name="mreset_23")
     public boolean mreset23;
     
     
	 
  public void setId(int id) {
	  this.id=id;
  }
  public int getId() {
	  return id;
  }
  public void setDest0(int dest0){
     this.dest0=dest0;
  }
  public int  getDest0( ){
     return dest0;
  }
  public void setDest1(int dest1){
     this.dest1=dest1;
  }
  public int  getDest1( ){
     return dest1;
  }
  public void setDest2(int dest2){
     this.dest2=dest2;
  }
  public int  getDest2( ){
     return dest2;
  }
  public void setDest3(int dest3){
     this.dest3=dest3;
  }
  public int  getDest3( ){
     return dest3;
  }
  public void setDest4(int dest4){
     this.dest4=dest4;
  }
  public int  getDest4( ){
     return dest4;
  }
  public void setDest5(int dest5){
     this.dest5=dest5;
  }
  public int  getDest5( ){
     return dest5;
  }
  public void setDest6(int dest6){
     this.dest6=dest6;
  }
  public int  getDest6( ){
     return dest6;
  }
  public void setDest7(int dest7){
     this.dest7=dest7;
  }
  public int  getDest7( ){
     return dest7;
  }
  public void setDest8(int dest8){
     this.dest8=dest8;
  }
  public int  getDest8( ){
     return dest8;
  }
  public void setDest9(int dest9){
     this.dest9=dest9;
  }
  public int  getDest9( ){
     return dest9;
  }
  public void setDest10(int dest10){
     this.dest10=dest10;
  }
  public int  getDest10( ){
     return dest10;
  }
  public void setDest11(int dest11){
     this.dest11=dest11;
  }
  public int  getDest11( ){
     return dest11;
  }
  public void setDest12(int dest12){
     this.dest12=dest12;
  }
  public int  getDest12( ){
     return dest12;
  }
  public void setDest13(int dest13){
     this.dest13=dest13;
  }
  public int  getDest13( ){
     return dest13;
  }
  public void setDest14(int dest14){
     this.dest14=dest14;
  }
  public int  getDest14( ){
     return dest14;
  }
  public void setDest15(int dest15){
     this.dest15=dest15;
  }
  public int  getDest15( ){
     return dest15;
  }
  public void setDest16(int dest16){
     this.dest16=dest16;
  }
  public int  getDest16( ){
     return dest16;
  }
  public void setDest17(int dest17){
     this.dest17=dest17;
  }
  public int  getDest17( ){
     return dest17;
  }
  public void setDest18(int dest18){
     this.dest18=dest18;
  }
  public int  getDest18( ){
     return dest18;
  }
  public void setDest19(int dest19){
     this.dest19=dest19;
  }
  public int  getDest19( ){
     return dest19;
  }
  public void setDest20(int dest20){
     this.dest20=dest20;
  }
  public int  getDest20( ){
     return dest20;
  }
  public void setDest21(int dest21){
     this.dest21=dest21;
  }
  public int  getDest21( ){
     return dest21;
  }
  public void setDest22(int dest22){
     this.dest22=dest22;
  }
  public int  getDest22( ){
     return dest22;
  }
  public void setDest23(int dest23){
     this.dest23=dest23;
  }
  public int  getDest23( ){
     return dest23;
  }
  public void setOnline0(boolean online0){
     this.online0=online0;
  }
  public boolean  getOnline0( ){
     return online0;
  }
  public void setOnline1(boolean online1){
     this.online1=online1;
  }
  public boolean  getOnline1( ){
     return online1;
  }
  public void setOnline2(boolean online2){
     this.online2=online2;
  }
  public boolean  getOnline2( ){
     return online2;
  }
  public void setOnline3(boolean online3){
     this.online3=online3;
  }
  public boolean  getOnline3( ){
     return online3;
  }
  public void setOnline4(boolean online4){
     this.online4=online4;
  }
  public boolean  getOnline4( ){
     return online4;
  }
  public void setOnline5(boolean online5){
     this.online5=online5;
  }
  public boolean  getOnline5( ){
     return online5;
  }
  public void setOnline6(boolean online6){
     this.online6=online6;
  }
  public boolean  getOnline6( ){
     return online6;
  }
  public void setOnline7(boolean online7){
     this.online7=online7;
  }
  public boolean  getOnline7( ){
     return online7;
  }
  public void setOnline8(boolean online8){
     this.online8=online8;
  }
  public boolean  getOnline8( ){
     return online8;
  }
  public void setOnline9(boolean online9){
     this.online9=online9;
  }
  public boolean  getOnline9( ){
     return online9;
  }
  public void setOnline10(boolean online10){
     this.online10=online10;
  }
  public boolean  getOnline10( ){
     return online10;
  }
  public void setOnline11(boolean online11){
     this.online11=online11;
  }
  public boolean  getOnline11( ){
     return online11;
  }
  public void setOnline12(boolean online12){
     this.online12=online12;
  }
  public boolean  getOnline12( ){
     return online12;
  }
  public void setOnline13(boolean online13){
     this.online13=online13;
  }
  public boolean  getOnline13( ){
     return online13;
  }
  public void setOnline14(boolean online14){
     this.online14=online14;
  }
  public boolean  getOnline14( ){
     return online14;
  }
  public void setOnline15(boolean online15){
     this.online15=online15;
  }
  public boolean  getOnline15( ){
     return online15;
  }
  public void setOnline16(boolean online16){
     this.online16=online16;
  }
  public boolean  getOnline16( ){
     return online16;
  }
  public void setOnline17(boolean online17){
     this.online17=online17;
  }
  public boolean  getOnline17( ){
     return online17;
  }
  public void setOnline18(boolean online18){
     this.online18=online18;
  }
  public boolean  getOnline18( ){
     return online18;
  }
  public void setOnline19(boolean online19){
     this.online19=online19;
  }
  public boolean  getOnline19( ){
     return online19;
  }
  public void setOnline20(boolean online20){
     this.online20=online20;
  }
  public boolean  getOnline20( ){
     return online20;
  }
  public void setOnline21(boolean online21){
     this.online21=online21;
  }
  public boolean  getOnline21( ){
     return online21;
  }
  public void setOnline22(boolean online22){
     this.online22=online22;
  }
  public boolean  getOnline22( ){
     return online22;
  }
  public void setOnline23(boolean online23){
     this.online23=online23;
  }
  public boolean  getOnline23( ){
     return online23;
  }
  public void setComplete0(boolean complete0){
     this.complete0=complete0;
  }
  public boolean  getComplete0( ){
     return complete0;
  }
  public void setComplete1(boolean complete1){
     this.complete1=complete1;
  }
  public boolean  getComplete1( ){
     return complete1;
  }
  public void setComplete2(boolean complete2){
     this.complete2=complete2;
  }
  public boolean  getComplete2( ){
     return complete2;
  }
  public void setComplete3(boolean complete3){
     this.complete3=complete3;
  }
  public boolean  getComplete3( ){
     return complete3;
  }
  public void setComplete4(boolean complete4){
     this.complete4=complete4;
  }
  public boolean  getComplete4( ){
     return complete4;
  }
  public void setComplete5(boolean complete5){
     this.complete5=complete5;
  }
  public boolean  getComplete5( ){
     return complete5;
  }
  public void setComplete6(boolean complete6){
     this.complete6=complete6;
  }
  public boolean  getComplete6( ){
     return complete6;
  }
  public void setComplete7(boolean complete7){
     this.complete7=complete7;
  }
  public boolean  getComplete7( ){
     return complete7;
  }
  public void setComplete8(boolean complete8){
     this.complete8=complete8;
  }
  public boolean  getComplete8( ){
     return complete8;
  }
  public void setComplete9(boolean complete9){
     this.complete9=complete9;
  }
  public boolean  getComplete9( ){
     return complete9;
  }
  public void setComplete10(boolean complete10){
     this.complete10=complete10;
  }
  public boolean  getComplete10( ){
     return complete10;
  }
  public void setComplete11(boolean complete11){
     this.complete11=complete11;
  }
  public boolean  getComplete11( ){
     return complete11;
  }
  public void setComplete12(boolean complete12){
     this.complete12=complete12;
  }
  public boolean  getComplete12( ){
     return complete12;
  }
  public void setComplete13(boolean complete13){
     this.complete13=complete13;
  }
  public boolean  getComplete13( ){
     return complete13;
  }
  public void setComplete14(boolean complete14){
     this.complete14=complete14;
  }
  public boolean  getComplete14( ){
     return complete14;
  }
  public void setComplete15(boolean complete15){
     this.complete15=complete15;
  }
  public boolean  getComplete15( ){
     return complete15;
  }
  public void setComplete16(boolean complete16){
     this.complete16=complete16;
  }
  public boolean  getComplete16( ){
     return complete16;
  }
  public void setComplete17(boolean complete17){
     this.complete17=complete17;
  }
  public boolean  getComplete17( ){
     return complete17;
  }
  public void setComplete18(boolean complete18){
     this.complete18=complete18;
  }
  public boolean  getComplete18( ){
     return complete18;
  }
  public void setComplete19(boolean complete19){
     this.complete19=complete19;
  }
  public boolean  getComplete19( ){
     return complete19;
  }
  public void setComplete20(boolean complete20){
     this.complete20=complete20;
  }
  public boolean  getComplete20( ){
     return complete20;
  }
  public void setComplete21(boolean complete21){
     this.complete21=complete21;
  }
  public boolean  getComplete21( ){
     return complete21;
  }
  public void setComplete22(boolean complete22){
     this.complete22=complete22;
  }
  public boolean  getComplete22( ){
     return complete22;
  }
  public void setComplete23(boolean complete23){
     this.complete23=complete23;
  }
  public boolean  getComplete23( ){
     return complete23;
  }
  public void setEnterenable0(boolean enterenable0){
     this.enterenable0=enterenable0;
  }
  public boolean  getEnterenable0( ){
     return enterenable0;
  }
  public void setEnterenable1(boolean enterenable1){
     this.enterenable1=enterenable1;
  }
  public boolean  getEnterenable1( ){
     return enterenable1;
  }
  public void setEnterenable2(boolean enterenable2){
     this.enterenable2=enterenable2;
  }
  public boolean  getEnterenable2( ){
     return enterenable2;
  }
  public void setEnterenable3(boolean enterenable3){
     this.enterenable3=enterenable3;
  }
  public boolean  getEnterenable3( ){
     return enterenable3;
  }
  public void setEnterenable4(boolean enterenable4){
     this.enterenable4=enterenable4;
  }
  public boolean  getEnterenable4( ){
     return enterenable4;
  }
  public void setEnterenable5(boolean enterenable5){
     this.enterenable5=enterenable5;
  }
  public boolean  getEnterenable5( ){
     return enterenable5;
  }
  public void setEnterenable6(boolean enterenable6){
     this.enterenable6=enterenable6;
  }
  public boolean  getEnterenable6( ){
     return enterenable6;
  }
  public void setEnterenable7(boolean enterenable7){
     this.enterenable7=enterenable7;
  }
  public boolean  getEnterenable7( ){
     return enterenable7;
  }
  public void setEnterenable8(boolean enterenable8){
     this.enterenable8=enterenable8;
  }
  public boolean  getEnterenable8( ){
     return enterenable8;
  }
  public void setEnterenable9(boolean enterenable9){
     this.enterenable9=enterenable9;
  }
  public boolean  getEnterenable9( ){
     return enterenable9;
  }
  public void setEnterenable10(boolean enterenable10){
     this.enterenable10=enterenable10;
  }
  public boolean  getEnterenable10( ){
     return enterenable10;
  }
  public void setEnterenable11(boolean enterenable11){
     this.enterenable11=enterenable11;
  }
  public boolean  getEnterenable11( ){
     return enterenable11;
  }
  public void setEnterenable12(boolean enterenable12){
     this.enterenable12=enterenable12;
  }
  public boolean  getEnterenable12( ){
     return enterenable12;
  }
  public void setEnterenable13(boolean enterenable13){
     this.enterenable13=enterenable13;
  }
  public boolean  getEnterenable13( ){
     return enterenable13;
  }
  public void setEnterenable14(boolean enterenable14){
     this.enterenable14=enterenable14;
  }
  public boolean  getEnterenable14( ){
     return enterenable14;
  }
  public void setEnterenable15(boolean enterenable15){
     this.enterenable15=enterenable15;
  }
  public boolean  getEnterenable15( ){
     return enterenable15;
  }
  public void setEnterenable16(boolean enterenable16){
     this.enterenable16=enterenable16;
  }
  public boolean  getEnterenable16( ){
     return enterenable16;
  }
  public void setEnterenable17(boolean enterenable17){
     this.enterenable17=enterenable17;
  }
  public boolean  getEnterenable17( ){
     return enterenable17;
  }
  public void setEnterenable18(boolean enterenable18){
     this.enterenable18=enterenable18;
  }
  public boolean  getEnterenable18( ){
     return enterenable18;
  }
  public void setEnterenable19(boolean enterenable19){
     this.enterenable19=enterenable19;
  }
  public boolean  getEnterenable19( ){
     return enterenable19;
  }
  public void setEnterenable20(boolean enterenable20){
     this.enterenable20=enterenable20;
  }
  public boolean  getEnterenable20( ){
     return enterenable20;
  }
  public void setEnterenable21(boolean enterenable21){
     this.enterenable21=enterenable21;
  }
  public boolean  getEnterenable21( ){
     return enterenable21;
  }
  public void setEnterenable22(boolean enterenable22){
     this.enterenable22=enterenable22;
  }
  public boolean  getEnterenable22( ){
     return enterenable22;
  }
  public void setEnterenable23(boolean enterenable23){
     this.enterenable23=enterenable23;
  }
  public boolean  getEnterenable23( ){
     return enterenable23;
  }
  public void setExitenable0(boolean exitenable0){
     this.exitenable0=exitenable0;
  }
  public boolean  getExitenable0( ){
     return exitenable0;
  }
  public void setExitenable1(boolean exitenable1){
     this.exitenable1=exitenable1;
  }
  public boolean  getExitenable1( ){
     return exitenable1;
  }
  public void setExitenable2(boolean exitenable2){
     this.exitenable2=exitenable2;
  }
  public boolean  getExitenable2( ){
     return exitenable2;
  }
  public void setExitenable3(boolean exitenable3){
     this.exitenable3=exitenable3;
  }
  public boolean  getExitenable3( ){
     return exitenable3;
  }
  public void setExitenable4(boolean exitenable4){
     this.exitenable4=exitenable4;
  }
  public boolean  getExitenable4( ){
     return exitenable4;
  }
  public void setExitenable5(boolean exitenable5){
     this.exitenable5=exitenable5;
  }
  public boolean  getExitenable5( ){
     return exitenable5;
  }
  public void setExitenable6(boolean exitenable6){
     this.exitenable6=exitenable6;
  }
  public boolean  getExitenable6( ){
     return exitenable6;
  }
  public void setExitenable7(boolean exitenable7){
     this.exitenable7=exitenable7;
  }
  public boolean  getExitenable7( ){
     return exitenable7;
  }
  public void setExitenable8(boolean exitenable8){
     this.exitenable8=exitenable8;
  }
  public boolean  getExitenable8( ){
     return exitenable8;
  }
  public void setExitenable9(boolean exitenable9){
     this.exitenable9=exitenable9;
  }
  public boolean  getExitenable9( ){
     return exitenable9;
  }
  public void setExitenable10(boolean exitenable10){
     this.exitenable10=exitenable10;
  }
  public boolean  getExitenable10( ){
     return exitenable10;
  }
  public void setExitenable11(boolean exitenable11){
     this.exitenable11=exitenable11;
  }
  public boolean  getExitenable11( ){
     return exitenable11;
  }
  public void setExitenable12(boolean exitenable12){
     this.exitenable12=exitenable12;
  }
  public boolean  getExitenable12( ){
     return exitenable12;
  }
  public void setExitenable13(boolean exitenable13){
     this.exitenable13=exitenable13;
  }
  public boolean  getExitenable13( ){
     return exitenable13;
  }
  public void setExitenable14(boolean exitenable14){
     this.exitenable14=exitenable14;
  }
  public boolean  getExitenable14( ){
     return exitenable14;
  }
  public void setExitenable15(boolean exitenable15){
     this.exitenable15=exitenable15;
  }
  public boolean  getExitenable15( ){
     return exitenable15;
  }
  public void setExitenable16(boolean exitenable16){
     this.exitenable16=exitenable16;
  }
  public boolean  getExitenable16( ){
     return exitenable16;
  }
  public void setExitenable17(boolean exitenable17){
     this.exitenable17=exitenable17;
  }
  public boolean  getExitenable17( ){
     return exitenable17;
  }
  public void setExitenable18(boolean exitenable18){
     this.exitenable18=exitenable18;
  }
  public boolean  getExitenable18( ){
     return exitenable18;
  }
  public void setExitenable19(boolean exitenable19){
     this.exitenable19=exitenable19;
  }
  public boolean  getExitenable19( ){
     return exitenable19;
  }
  public void setExitenable20(boolean exitenable20){
     this.exitenable20=exitenable20;
  }
  public boolean  getExitenable20( ){
     return exitenable20;
  }
  public void setExitenable21(boolean exitenable21){
     this.exitenable21=exitenable21;
  }
  public boolean  getExitenable21( ){
     return exitenable21;
  }
  public void setExitenable22(boolean exitenable22){
     this.exitenable22=exitenable22;
  }
  public boolean  getExitenable22( ){
     return exitenable22;
  }
  public void setExitenable23(boolean exitenable23){
     this.exitenable23=exitenable23;
  }
  public boolean  getExitenable23( ){
     return exitenable23;
  }
  public void setExitongoing0(boolean exitongoing0){
     this.exitongoing0=exitongoing0;
  }
  public boolean  getExitongoing0( ){
     return exitongoing0;
  }
  public void setExitongoing1(boolean exitongoing1){
     this.exitongoing1=exitongoing1;
  }
  public boolean  getExitongoing1( ){
     return exitongoing1;
  }
  public void setExitongoing2(boolean exitongoing2){
     this.exitongoing2=exitongoing2;
  }
  public boolean  getExitongoing2( ){
     return exitongoing2;
  }
  public void setExitongoing3(boolean exitongoing3){
     this.exitongoing3=exitongoing3;
  }
  public boolean  getExitongoing3( ){
     return exitongoing3;
  }
  public void setExitongoing4(boolean exitongoing4){
     this.exitongoing4=exitongoing4;
  }
  public boolean  getExitongoing4( ){
     return exitongoing4;
  }
  public void setExitongoing5(boolean exitongoing5){
     this.exitongoing5=exitongoing5;
  }
  public boolean  getExitongoing5( ){
     return exitongoing5;
  }
  public void setExitongoing6(boolean exitongoing6){
     this.exitongoing6=exitongoing6;
  }
  public boolean  getExitongoing6( ){
     return exitongoing6;
  }
  public void setExitongoing7(boolean exitongoing7){
     this.exitongoing7=exitongoing7;
  }
  public boolean  getExitongoing7( ){
     return exitongoing7;
  }
  public void setExitongoing8(boolean exitongoing8){
     this.exitongoing8=exitongoing8;
  }
  public boolean  getExitongoing8( ){
     return exitongoing8;
  }
  public void setExitongoing9(boolean exitongoing9){
     this.exitongoing9=exitongoing9;
  }
  public boolean  getExitongoing9( ){
     return exitongoing9;
  }
  public void setExitongoing10(boolean exitongoing10){
     this.exitongoing10=exitongoing10;
  }
  public boolean  getExitongoing10( ){
     return exitongoing10;
  }
  public void setExitongoing11(boolean exitongoing11){
     this.exitongoing11=exitongoing11;
  }
  public boolean  getExitongoing11( ){
     return exitongoing11;
  }
  public void setExitongoing12(boolean exitongoing12){
     this.exitongoing12=exitongoing12;
  }
  public boolean  getExitongoing12( ){
     return exitongoing12;
  }
  public void setExitongoing13(boolean exitongoing13){
     this.exitongoing13=exitongoing13;
  }
  public boolean  getExitongoing13( ){
     return exitongoing13;
  }
  public void setExitongoing14(boolean exitongoing14){
     this.exitongoing14=exitongoing14;
  }
  public boolean  getExitongoing14( ){
     return exitongoing14;
  }
  public void setExitongoing15(boolean exitongoing15){
     this.exitongoing15=exitongoing15;
  }
  public boolean  getExitongoing15( ){
     return exitongoing15;
  }
  public void setExitongoing16(boolean exitongoing16){
     this.exitongoing16=exitongoing16;
  }
  public boolean  getExitongoing16( ){
     return exitongoing16;
  }
  public void setExitongoing17(boolean exitongoing17){
     this.exitongoing17=exitongoing17;
  }
  public boolean  getExitongoing17( ){
     return exitongoing17;
  }
  public void setExitongoing18(boolean exitongoing18){
     this.exitongoing18=exitongoing18;
  }
  public boolean  getExitongoing18( ){
     return exitongoing18;
  }
  public void setExitongoing19(boolean exitongoing19){
     this.exitongoing19=exitongoing19;
  }
  public boolean  getExitongoing19( ){
     return exitongoing19;
  }
  public void setExitongoing20(boolean exitongoing20){
     this.exitongoing20=exitongoing20;
  }
  public boolean  getExitongoing20( ){
     return exitongoing20;
  }
  public void setExitongoing21(boolean exitongoing21){
     this.exitongoing21=exitongoing21;
  }
  public boolean  getExitongoing21( ){
     return exitongoing21;
  }
  public void setExitongoing22(boolean exitongoing22){
     this.exitongoing22=exitongoing22;
  }
  public boolean  getExitongoing22( ){
     return exitongoing22;
  }
  public void setExitongoing23(boolean exitongoing23){
     this.exitongoing23=exitongoing23;
  }
  public boolean  getExitongoing23( ){
     return exitongoing23;
  }
  public void setWorkstationoverload0(boolean workstationoverload0){
     this.workstationoverload0=workstationoverload0;
  }
  public boolean  getWorkstationoverload0( ){
     return workstationoverload0;
  }
  public void setWorkstationoverload1(boolean workstationoverload1){
     this.workstationoverload1=workstationoverload1;
  }
  public boolean  getWorkstationoverload1( ){
     return workstationoverload1;
  }
  public void setWorkstationoverload2(boolean workstationoverload2){
     this.workstationoverload2=workstationoverload2;
  }
  public boolean  getWorkstationoverload2( ){
     return workstationoverload2;
  }
  public void setWorkstationoverload3(boolean workstationoverload3){
     this.workstationoverload3=workstationoverload3;
  }
  public boolean  getWorkstationoverload3( ){
     return workstationoverload3;
  }
  public void setWorkstationoverload4(boolean workstationoverload4){
     this.workstationoverload4=workstationoverload4;
  }
  public boolean  getWorkstationoverload4( ){
     return workstationoverload4;
  }
  public void setWorkstationoverload5(boolean workstationoverload5){
     this.workstationoverload5=workstationoverload5;
  }
  public boolean  getWorkstationoverload5( ){
     return workstationoverload5;
  }
  public void setWorkstationoverload6(boolean workstationoverload6){
     this.workstationoverload6=workstationoverload6;
  }
  public boolean  getWorkstationoverload6( ){
     return workstationoverload6;
  }
  public void setWorkstationoverload7(boolean workstationoverload7){
     this.workstationoverload7=workstationoverload7;
  }
  public boolean  getWorkstationoverload7( ){
     return workstationoverload7;
  }
  public void setWorkstationoverload8(boolean workstationoverload8){
     this.workstationoverload8=workstationoverload8;
  }
  public boolean  getWorkstationoverload8( ){
     return workstationoverload8;
  }
  public void setWorkstationoverload9(boolean workstationoverload9){
     this.workstationoverload9=workstationoverload9;
  }
  public boolean  getWorkstationoverload9( ){
     return workstationoverload9;
  }
  public void setWorkstationoverload10(boolean workstationoverload10){
     this.workstationoverload10=workstationoverload10;
  }
  public boolean  getWorkstationoverload10( ){
     return workstationoverload10;
  }
  public void setWorkstationoverload11(boolean workstationoverload11){
     this.workstationoverload11=workstationoverload11;
  }
  public boolean  getWorkstationoverload11( ){
     return workstationoverload11;
  }
  public void setWorkstationoverload12(boolean workstationoverload12){
     this.workstationoverload12=workstationoverload12;
  }
  public boolean  getWorkstationoverload12( ){
     return workstationoverload12;
  }
  public void setWorkstationoverload13(boolean workstationoverload13){
     this.workstationoverload13=workstationoverload13;
  }
  public boolean  getWorkstationoverload13( ){
     return workstationoverload13;
  }
  public void setWorkstationoverload14(boolean workstationoverload14){
     this.workstationoverload14=workstationoverload14;
  }
  public boolean  getWorkstationoverload14( ){
     return workstationoverload14;
  }
  public void setWorkstationoverload15(boolean workstationoverload15){
     this.workstationoverload15=workstationoverload15;
  }
  public boolean  getWorkstationoverload15( ){
     return workstationoverload15;
  }
  public void setWorkstationoverload16(boolean workstationoverload16){
     this.workstationoverload16=workstationoverload16;
  }
  public boolean  getWorkstationoverload16( ){
     return workstationoverload16;
  }
  public void setWorkstationoverload17(boolean workstationoverload17){
     this.workstationoverload17=workstationoverload17;
  }
  public boolean  getWorkstationoverload17( ){
     return workstationoverload17;
  }
  public void setWorkstationoverload18(boolean workstationoverload18){
     this.workstationoverload18=workstationoverload18;
  }
  public boolean  getWorkstationoverload18( ){
     return workstationoverload18;
  }
  public void setWorkstationoverload19(boolean workstationoverload19){
     this.workstationoverload19=workstationoverload19;
  }
  public boolean  getWorkstationoverload19( ){
     return workstationoverload19;
  }
  public void setWorkstationoverload20(boolean workstationoverload20){
     this.workstationoverload20=workstationoverload20;
  }
  public boolean  getWorkstationoverload20( ){
     return workstationoverload20;
  }
  public void setWorkstationoverload21(boolean workstationoverload21){
     this.workstationoverload21=workstationoverload21;
  }
  public boolean  getWorkstationoverload21( ){
     return workstationoverload21;
  }
  public void setWorkstationoverload22(boolean workstationoverload22){
     this.workstationoverload22=workstationoverload22;
  }
  public boolean  getWorkstationoverload22( ){
     return workstationoverload22;
  }
  public void setWorkstationoverload23(boolean workstationoverload23){
     this.workstationoverload23=workstationoverload23;
  }
  public boolean  getWorkstationoverload23( ){
     return workstationoverload23;
  }
  public void setRailwarning0(boolean railwarning0){
     this.railwarning0=railwarning0;
  }
  public boolean  getRailwarning0( ){
     return railwarning0;
  }
  public void setRailwarning1(boolean railwarning1){
     this.railwarning1=railwarning1;
  }
  public boolean  getRailwarning1( ){
     return railwarning1;
  }
  public void setRailwarning2(boolean railwarning2){
     this.railwarning2=railwarning2;
  }
  public boolean  getRailwarning2( ){
     return railwarning2;
  }
  public void setRailwarning3(boolean railwarning3){
     this.railwarning3=railwarning3;
  }
  public boolean  getRailwarning3( ){
     return railwarning3;
  }
  public void setRailwarning4(boolean railwarning4){
     this.railwarning4=railwarning4;
  }
  public boolean  getRailwarning4( ){
     return railwarning4;
  }
  public void setRailwarning5(boolean railwarning5){
     this.railwarning5=railwarning5;
  }
  public boolean  getRailwarning5( ){
     return railwarning5;
  }
  public void setRailwarning6(boolean railwarning6){
     this.railwarning6=railwarning6;
  }
  public boolean  getRailwarning6( ){
     return railwarning6;
  }
  public void setRailwarning7(boolean railwarning7){
     this.railwarning7=railwarning7;
  }
  public boolean  getRailwarning7( ){
     return railwarning7;
  }
  public void setRailwarning8(boolean railwarning8){
     this.railwarning8=railwarning8;
  }
  public boolean  getRailwarning8( ){
     return railwarning8;
  }
  public void setRailwarning9(boolean railwarning9){
     this.railwarning9=railwarning9;
  }
  public boolean  getRailwarning9( ){
     return railwarning9;
  }
  public void setRailwarning10(boolean railwarning10){
     this.railwarning10=railwarning10;
  }
  public boolean  getRailwarning10( ){
     return railwarning10;
  }
  public void setRailwarning11(boolean railwarning11){
     this.railwarning11=railwarning11;
  }
  public boolean  getRailwarning11( ){
     return railwarning11;
  }
  public void setRailwarning12(boolean railwarning12){
     this.railwarning12=railwarning12;
  }
  public boolean  getRailwarning12( ){
     return railwarning12;
  }
  public void setRailwarning13(boolean railwarning13){
     this.railwarning13=railwarning13;
  }
  public boolean  getRailwarning13( ){
     return railwarning13;
  }
  public void setRailwarning14(boolean railwarning14){
     this.railwarning14=railwarning14;
  }
  public boolean  getRailwarning14( ){
     return railwarning14;
  }
  public void setRailwarning15(boolean railwarning15){
     this.railwarning15=railwarning15;
  }
  public boolean  getRailwarning15( ){
     return railwarning15;
  }
  public void setRailwarning16(boolean railwarning16){
     this.railwarning16=railwarning16;
  }
  public boolean  getRailwarning16( ){
     return railwarning16;
  }
  public void setRailwarning17(boolean railwarning17){
     this.railwarning17=railwarning17;
  }
  public boolean  getRailwarning17( ){
     return railwarning17;
  }
  public void setRailwarning18(boolean railwarning18){
     this.railwarning18=railwarning18;
  }
  public boolean  getRailwarning18( ){
     return railwarning18;
  }
  public void setRailwarning19(boolean railwarning19){
     this.railwarning19=railwarning19;
  }
  public boolean  getRailwarning19( ){
     return railwarning19;
  }
  public void setRailwarning20(boolean railwarning20){
     this.railwarning20=railwarning20;
  }
  public boolean  getRailwarning20( ){
     return railwarning20;
  }
  public void setRailwarning21(boolean railwarning21){
     this.railwarning21=railwarning21;
  }
  public boolean  getRailwarning21( ){
     return railwarning21;
  }
  public void setRailwarning22(boolean railwarning22){
     this.railwarning22=railwarning22;
  }
  public boolean  getRailwarning22( ){
     return railwarning22;
  }
  public void setRailwarning23(boolean railwarning23){
     this.railwarning23=railwarning23;
  }
  public boolean  getRailwarning23( ){
     return railwarning23;
  }
  public void setUrgentstop0(boolean urgentstop0){
     this.urgentstop0=urgentstop0;
  }
  public boolean  getUrgentstop0( ){
     return urgentstop0;
  }
  public void setUrgentstop1(boolean urgentstop1){
     this.urgentstop1=urgentstop1;
  }
  public boolean  getUrgentstop1( ){
     return urgentstop1;
  }
  public void setUrgentstop2(boolean urgentstop2){
     this.urgentstop2=urgentstop2;
  }
  public boolean  getUrgentstop2( ){
     return urgentstop2;
  }
  public void setUrgentstop3(boolean urgentstop3){
     this.urgentstop3=urgentstop3;
  }
  public boolean  getUrgentstop3( ){
     return urgentstop3;
  }
  public void setUrgentstop4(boolean urgentstop4){
     this.urgentstop4=urgentstop4;
  }
  public boolean  getUrgentstop4( ){
     return urgentstop4;
  }
  public void setUrgentstop5(boolean urgentstop5){
     this.urgentstop5=urgentstop5;
  }
  public boolean  getUrgentstop5( ){
     return urgentstop5;
  }
  public void setUrgentstop6(boolean urgentstop6){
     this.urgentstop6=urgentstop6;
  }
  public boolean  getUrgentstop6( ){
     return urgentstop6;
  }
  public void setUrgentstop7(boolean urgentstop7){
     this.urgentstop7=urgentstop7;
  }
  public boolean  getUrgentstop7( ){
     return urgentstop7;
  }
  public void setUrgentstop8(boolean urgentstop8){
     this.urgentstop8=urgentstop8;
  }
  public boolean  getUrgentstop8( ){
     return urgentstop8;
  }
  public void setUrgentstop9(boolean urgentstop9){
     this.urgentstop9=urgentstop9;
  }
  public boolean  getUrgentstop9( ){
     return urgentstop9;
  }
  public void setUrgentstop10(boolean urgentstop10){
     this.urgentstop10=urgentstop10;
  }
  public boolean  getUrgentstop10( ){
     return urgentstop10;
  }
  public void setUrgentstop11(boolean urgentstop11){
     this.urgentstop11=urgentstop11;
  }
  public boolean  getUrgentstop11( ){
     return urgentstop11;
  }
  public void setUrgentstop12(boolean urgentstop12){
     this.urgentstop12=urgentstop12;
  }
  public boolean  getUrgentstop12( ){
     return urgentstop12;
  }
  public void setUrgentstop13(boolean urgentstop13){
     this.urgentstop13=urgentstop13;
  }
  public boolean  getUrgentstop13( ){
     return urgentstop13;
  }
  public void setUrgentstop14(boolean urgentstop14){
     this.urgentstop14=urgentstop14;
  }
  public boolean  getUrgentstop14( ){
     return urgentstop14;
  }
  public void setUrgentstop15(boolean urgentstop15){
     this.urgentstop15=urgentstop15;
  }
  public boolean  getUrgentstop15( ){
     return urgentstop15;
  }
  public void setUrgentstop16(boolean urgentstop16){
     this.urgentstop16=urgentstop16;
  }
  public boolean  getUrgentstop16( ){
     return urgentstop16;
  }
  public void setUrgentstop17(boolean urgentstop17){
     this.urgentstop17=urgentstop17;
  }
  public boolean  getUrgentstop17( ){
     return urgentstop17;
  }
  public void setUrgentstop18(boolean urgentstop18){
     this.urgentstop18=urgentstop18;
  }
  public boolean  getUrgentstop18( ){
     return urgentstop18;
  }
  public void setUrgentstop19(boolean urgentstop19){
     this.urgentstop19=urgentstop19;
  }
  public boolean  getUrgentstop19( ){
     return urgentstop19;
  }
  public void setUrgentstop20(boolean urgentstop20){
     this.urgentstop20=urgentstop20;
  }
  public boolean  getUrgentstop20( ){
     return urgentstop20;
  }
  public void setUrgentstop21(boolean urgentstop21){
     this.urgentstop21=urgentstop21;
  }
  public boolean  getUrgentstop21( ){
     return urgentstop21;
  }
  public void setUrgentstop22(boolean urgentstop22){
     this.urgentstop22=urgentstop22;
  }
  public boolean  getUrgentstop22( ){
     return urgentstop22;
  }
  public void setUrgentstop23(boolean urgentstop23){
     this.urgentstop23=urgentstop23;
  }
  public boolean  getUrgentstop23( ){
     return urgentstop23;
  }
  public void setIostatus0(boolean iostatus0){
     this.iostatus0=iostatus0;
  }
  public boolean  getIostatus0( ){
     return iostatus0;
  }
  public void setIostatus1(boolean iostatus1){
     this.iostatus1=iostatus1;
  }
  public boolean  getIostatus1( ){
     return iostatus1;
  }
  public void setIostatus2(boolean iostatus2){
     this.iostatus2=iostatus2;
  }
  public boolean  getIostatus2( ){
     return iostatus2;
  }
  public void setIostatus3(boolean iostatus3){
     this.iostatus3=iostatus3;
  }
  public boolean  getIostatus3( ){
     return iostatus3;
  }
  public void setIostatus4(boolean iostatus4){
     this.iostatus4=iostatus4;
  }
  public boolean  getIostatus4( ){
     return iostatus4;
  }
  public void setIostatus5(boolean iostatus5){
     this.iostatus5=iostatus5;
  }
  public boolean  getIostatus5( ){
     return iostatus5;
  }
  public void setIostatus6(boolean iostatus6){
     this.iostatus6=iostatus6;
  }
  public boolean  getIostatus6( ){
     return iostatus6;
  }
  public void setIostatus7(boolean iostatus7){
     this.iostatus7=iostatus7;
  }
  public boolean  getIostatus7( ){
     return iostatus7;
  }
  public void setIostatus8(boolean iostatus8){
     this.iostatus8=iostatus8;
  }
  public boolean  getIostatus8( ){
     return iostatus8;
  }
  public void setIostatus9(boolean iostatus9){
     this.iostatus9=iostatus9;
  }
  public boolean  getIostatus9( ){
     return iostatus9;
  }
  public void setIostatus10(boolean iostatus10){
     this.iostatus10=iostatus10;
  }
  public boolean  getIostatus10( ){
     return iostatus10;
  }
  public void setIostatus11(boolean iostatus11){
     this.iostatus11=iostatus11;
  }
  public boolean  getIostatus11( ){
     return iostatus11;
  }
  public void setIostatus12(boolean iostatus12){
     this.iostatus12=iostatus12;
  }
  public boolean  getIostatus12( ){
     return iostatus12;
  }
  public void setIostatus13(boolean iostatus13){
     this.iostatus13=iostatus13;
  }
  public boolean  getIostatus13( ){
     return iostatus13;
  }
  public void setRgventerexitoverload(boolean rgventerexitoverload){
     this.rgventerexitoverload=rgventerexitoverload;
  }
  public boolean  getRgventerexitoverload( ){
     return rgventerexitoverload;
  }
  public void setRgvmoveoverload(boolean rgvmoveoverload){
     this.rgvmoveoverload=rgvmoveoverload;
  }
  public boolean  getRgvmoveoverload( ){
     return rgvmoveoverload;
  }
  public void setRgvrailwarn(boolean rgvrailwarn){
     this.rgvrailwarn=rgvrailwarn;
  }
  public boolean  getRgvrailwarn( ){
     return rgvrailwarn;
  }
  public void setRgvservomoterwarn(boolean rgvservomoterwarn){
     this.rgvservomoterwarn=rgvservomoterwarn;
  }
  public boolean  getRgvservomoterwarn( ){
     return rgvservomoterwarn;
  }
  public void setRgvprezonewarn(boolean rgvprezonewarn){
     this.rgvprezonewarn=rgvprezonewarn;
  }
  public boolean  getRgvprezonewarn( ){
     return rgvprezonewarn;
  }
  public void setRgvbackzonewarn(boolean rgvbackzonewarn){
     this.rgvbackzonewarn=rgvbackzonewarn;
  }
  public boolean  getRgvbackzonewarn( ){
     return rgvbackzonewarn;
  }
  public void setRgvlightcovered(boolean rgvlightcovered){
     this.rgvlightcovered=rgvlightcovered;
  }
  public boolean  getRgvlightcovered( ){
     return rgvlightcovered;
  }
  public void setRgvfull(boolean rgvfull){
     this.rgvfull=rgvfull;
  }
  public boolean  getRgvfull( ){
     return rgvfull;
  }
  public void setRgvruning(boolean rgvruning){
     this.rgvruning=rgvruning;
  }
  public boolean  getRgvruning( ){
     return rgvruning;
  }
  public void setRgvcurrentpos(int rgvcurrentpos){
     this.rgvcurrentpos=rgvcurrentpos;
  }
  public int  getRgvcurrentpos( ){
     return rgvcurrentpos;
  }
  public void setRgvdestpos(int rgvdestpos){
     this.rgvdestpos=rgvdestpos;
  }
  public int  getRgvdestpos( ){
     return rgvdestpos;
  }
  public void setPlcsystemrunning(boolean plcsystemrunning){
     this.plcsystemrunning=plcsystemrunning;
  }
  public boolean  getPlcsystemrunning( ){
     return plcsystemrunning;
  }
  public void setPlcbysoftware(boolean plcbysoftware){
     this.plcbysoftware=plcbysoftware;
  }
  public boolean  getPlcbysoftware( ){
     return plcbysoftware;
  }
  public void setPlconautocontroll(boolean plconautocontroll){
     this.plconautocontroll=plconautocontroll;
  }
  public boolean  getPlconautocontroll( ){
     return plconautocontroll;
  }
  public void setCombinateurgent(boolean combinateurgent){
     this.combinateurgent=combinateurgent;
  }
  public boolean  getCombinateurgent( ){
     return combinateurgent;
  }
  public void setOilpumpoverload(boolean oilpumpoverload){
     this.oilpumpoverload=oilpumpoverload;
  }
  public boolean  getOilpumpoverload( ){
     return oilpumpoverload;
  }
  public void setConnectpoweroverload(boolean connectpoweroverload){
     this.connectpoweroverload=connectpoweroverload;
  }
  public boolean  getConnectpoweroverload( ){
     return connectpoweroverload;
  }
  public void setLiftpoweroverload(boolean liftpoweroverload){
     this.liftpoweroverload=liftpoweroverload;
  }
  public boolean  getLiftpoweroverload( ){
     return liftpoweroverload;
  }
  public void setPhrasefailed(boolean phrasefailed){
     this.phrasefailed=phrasefailed;
  }
  public boolean  getPhrasefailed( ){
     return phrasefailed;
  }
  public void setMaintaindooropen(boolean maintaindooropen){
     this.maintaindooropen=maintaindooropen;
  }
  public boolean  getMaintaindooropen( ){
     return maintaindooropen;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setNameCn(String nameCn){
     this.nameCn=nameCn;
  }
  public String  getNameCn( ){
     return nameCn;
  }
  public void setNameEn(String nameEn){
     this.nameEn=nameEn;
  }
  public String  getNameEn( ){
     return nameEn;
  }
   public boolean getEntering0() {
	return entering0;
}
public boolean getEntering1() {
	return entering1;
}
public boolean getEntering2() {
	return entering2;
}
public boolean getEntering3() {
	return entering3;
}
public boolean getEntering4() {
	return entering4;
}
public boolean getEntering5() {
	return entering5;
}
public boolean getEntering6() {
	return entering6;
}
public boolean getEntering7() {
	return entering7;
}
public boolean getEntering8() {
	return entering8;
}
public boolean getEntering9() {
	return entering9;
}
public boolean getEntering10() {
	return entering10;
}
public boolean getEntering11() {
	return entering11;
}
public boolean getEntering12() {
	return entering12;
}
public boolean getEntering13() {
	return entering13;
}
public boolean getEntering14() {
	return entering14;
}
public boolean getEntering15() {
	return entering15;
}
public boolean getEntering16() {
	return entering16;
}
public boolean getEntering17() {
	return entering17;
}
public boolean getEntering18() {
	return entering18;
}
public boolean getEntering19() {
	return entering19;
}
public boolean getEntering20() {
	return entering20;
}

public boolean getEntering21() {
	return entering21;
}
public boolean getEntering22() {
	return entering22;
}
public boolean getEntering23() {
	return entering23;
}
public boolean getSt0Outing() {
	return st0Outing;
}
public void setEntering0(boolean entering0) {
	this.entering0 = entering0;
}
public void setEntering1(boolean entering1) {
	this.entering1 = entering1;
}
public void setEntering2(boolean entering2) {
	this.entering2 = entering2;
}
public void setEntering3(boolean entering3) {
	this.entering3 = entering3;
}
public void setEntering4(boolean entering4) {
	this.entering4 = entering4;
}
public void setEntering5(boolean entering5) {
	this.entering5 = entering5;
}
public void setEntering6(boolean entering6) {
	this.entering6 = entering6;
}
public void setEntering7(boolean entering7) {
	this.entering7 = entering7;
}
public void setEntering8(boolean entering8) {
	this.entering8 = entering8;
}
public void setEntering9(boolean entering9) {
	this.entering9 = entering9;
}
public void setEntering10(boolean entering10) {
	this.entering10 = entering10;
}
public void setEntering11(boolean entering11) {
	this.entering11 = entering11;
}
public void setEntering12(boolean entering12) {
	this.entering12 = entering12;
}
public void setEntering13(boolean entering13) {
	this.entering13 = entering13;
}
public void setEntering14(boolean entering14) {
	this.entering14 = entering14;
}
public void setEntering15(boolean entering15) {
	this.entering15 = entering15;
}
public void setEntering16(boolean entering16) {
	this.entering16 = entering16;
}
public void setEntering17(boolean entering17) {
	this.entering17 = entering17;
}
public void setEntering18(boolean entering18) {
	this.entering18 = entering18;
}
public void setEntering19(boolean entering19) {
	this.entering19 = entering19;
}
public void setEntering20(boolean entering20) {
	this.entering20 = entering20;
}
public void setEntering21(boolean entering21) {
	this.entering21 = entering21;
}
public void setEntering22(boolean entering22) {
	this.entering22 = entering22;
}
public void setEntering23(boolean entering23) {
	this.entering23 = entering23;
}
public void setSt0Outing(boolean st0Outing) {
	this.st0Outing = st0Outing;
}
public boolean getIostatus14() {
	return iostatus14;
}
public void setIostatus14(boolean iostatus14) {
	this.iostatus14 = iostatus14;
}
public boolean getSt1Lift() {
	return st1Lift;
}
public boolean getSt1Down() {
	return st1Down;
}
public boolean getSt1Load() {
	return st1Load;
}
public boolean getSt1Unload() {
	return st1Unload;
}
public boolean getSt14Lift() {
	return st14Lift;
}
public boolean getSt14Down() {
	return st14Down;
}
public boolean getSt14Load() {
	return st14Load;
}
public boolean getSt14Unload() {
	return st14Unload;
}
public boolean getSt22Moveout() {
	return st22Moveout;
}
public boolean getSt22Movein() {
	return st22Movein;
}
public boolean getSt22Dooropen() {
	return st22Dooropen;
}
public boolean getSt22Doorclose() {
	return st22Doorclose;
}
public void setSt1Lift(boolean st1Lift) {
	this.st1Lift = st1Lift;
}
public void setSt1Down(boolean st1Down) {
	this.st1Down = st1Down;
}
public void setSt1Load(boolean st1Load) {
	this.st1Load = st1Load;
}
public void setSt1Unload(boolean st1Unload) {
	this.st1Unload = st1Unload;
}
public void setSt14Lift(boolean st14Lift) {
	this.st14Lift = st14Lift;
}
public void setSt14Down(boolean st14Down) {
	this.st14Down = st14Down;
}
public void setSt14Load(boolean st14Load) {
	this.st14Load = st14Load;
}
public void setSt14Unload(boolean st14Unload) {
	this.st14Unload = st14Unload;
}
public void setSt22Moveout(boolean st22Moveout) {
	this.st22Moveout = st22Moveout;
}
public void setSt22Movein(boolean st22Movein) {
	this.st22Movein = st22Movein;
}
public void setSt22Dooropen(boolean st22Dooropen) {
	this.st22Dooropen = st22Dooropen;
}
public void setSt22Doorclose(boolean st22Doorclose) {
	this.st22Doorclose = st22Doorclose;
}
public boolean getMenter0() {
	return menter0;
}

public boolean getMenter1() {
	return menter1;
}
public boolean getMenter2() {
	return menter2;
}
public boolean getMenter3() {
	return menter3;
}
public boolean getMenter4() {
	return menter4;
}
public boolean getMenter5() {
	return menter5;
}
public boolean getMenter6() {
	return menter6;
}
public boolean getMenter7() {
	return menter7;
}
public boolean getMenter8() {
	return menter8;
}
public boolean getMenter9() {
	return menter9;
}
public boolean getMenter10() {
	return menter10;
}
public boolean getMenter11() {
	return menter11;
}
public boolean getMenter12() {
	return menter12;
}
public boolean getMenter13() {
	return menter13;
}
public boolean getMenter14() {
	return menter14;
}
public boolean getMenter15() {
	return menter15;
}
public boolean getMenter16() {
	return menter16;
}
public boolean getMenter17() {
	return menter17;
}
public boolean getMenter18() {
	return menter18;
}
public boolean getMenter19() {
	return menter19;
}
public boolean getMenter20() {
	return menter20;
}
public boolean getMenter21() {
	return menter21;
}
public boolean getMenter22() {
	return menter22;
}
public boolean getMenter23() {
	return menter23;
}
public void setMenter0(boolean menter0) {
	this.menter0 = menter0;
}

public void setMenter1(boolean menter1) {
	this.menter1 = menter1;
}
public void setMenter2(boolean menter2) {
	this.menter2 = menter2;
}
public void setMenter3(boolean menter3) {
	this.menter3 = menter3;
}
public void setMenter4(boolean menter4) {
	this.menter4 = menter4;
}
public void setMenter5(boolean menter5) {
	this.menter5 = menter5;
}
public void setMenter6(boolean menter6) {
	this.menter6 = menter6;
}
public void setMenter7(boolean menter7) {
	this.menter7 = menter7;
}
public void setMenter8(boolean menter8) {
	this.menter8 = menter8;
}
public void setMenter9(boolean menter9) {
	this.menter9 = menter9;
}
public void setMenter10(boolean menter10) {
	this.menter10 = menter10;
}
public void setMenter11(boolean menter11) {
	this.menter11 = menter11;
}
public void setMenter12(boolean menter12) {
	this.menter12 = menter12;
}
public void setMenter13(boolean menter13) {
	this.menter13 = menter13;
}
public void setMenter14(boolean menter14) {
	this.menter14 = menter14;
}
public void setMenter15(boolean menter15) {
	this.menter15 = menter15;
}
public void setMenter16(boolean menter16) {
	this.menter16 = menter16;
}
public void setMenter17(boolean menter17) {
	this.menter17 = menter17;
}
public void setMenter18(boolean menter18) {
	this.menter18 = menter18;
}
public void setMenter19(boolean menter19) {
	this.menter19 = menter19;
}
public void setMenter20(boolean menter20) {
	this.menter20 = menter20;
}
public void setMenter21(boolean menter21) {
	this.menter21 = menter21;
}
public void setMenter22(boolean menter22) {
	this.menter22 = menter22;
}
public void setMenter23(boolean menter23) {
	this.menter23 = menter23;
}
public boolean getMexit0() {
	return mexit0;
}
public boolean getMexit1() {
	return mexit1;
}
public boolean getMexit2() {
	return mexit2;
}
public boolean getMexit3() {
	return mexit3;
}
public boolean getMexit4() {
	return mexit4;
}
public boolean getMexit5() {
	return mexit5;
}
public boolean getMexit6() {
	return mexit6;
}
public boolean getMexit7() {
	return mexit7;
}
public boolean getMexit8() {
	return mexit8;
}
public boolean getMexit9() {
	return mexit9;
}
public boolean getMexit10() {
	return mexit10;
}
public boolean getMexit11() {
	return mexit11;
}
public boolean getMexit12() {
	return mexit12;
}
public boolean getMexit13() {
	return mexit13;
}
public boolean getMexit14() {
	return mexit14;
}
public boolean getMexit15() {
	return mexit15;
}
public boolean getMexit16() {
	return mexit16;
}
public boolean getMexit17() {
	return mexit17;
}
public boolean getMexit18() {
	return mexit18;
}
public boolean getMexit19() {
	return mexit19;
}
public boolean getMexit20() {
	return mexit20;
}
public boolean getMexit21() {
	return mexit21;
}
public boolean getMexit22() {
	return mexit22;
}
public boolean getMexit23() {
	return mexit23;
}
public void setMexit0(boolean mexit0) {
	this.mexit0 = mexit0;
}
public void setMexit1(boolean mexit1) {
	this.mexit1 = mexit1;
}
public void setMexit2(boolean mexit2) {
	this.mexit2 = mexit2;
}
public void setMexit3(boolean mexit3) {
	this.mexit3 = mexit3;
}
public void setMexit4(boolean mexit4) {
	this.mexit4 = mexit4;
}
public void setMexit5(boolean mexit5) {
	this.mexit5 = mexit5;
}
public void setMexit6(boolean mexit6) {
	this.mexit6 = mexit6;
}
public void setMexit7(boolean mexit7) {
	this.mexit7 = mexit7;
}
public void setMexit8(boolean mexit8) {
	this.mexit8 = mexit8;
}
public void setMexit9(boolean mexit9) {
	this.mexit9 = mexit9;
}
public void setMexit10(boolean mexit10) {
	this.mexit10 = mexit10;
}
public void setMexit11(boolean mexit11) {
	this.mexit11 = mexit11;
}
public void setMexit12(boolean mexit12) {
	this.mexit12 = mexit12;
}
public void setMexit13(boolean mexit13) {
	this.mexit13 = mexit13;
}
public void setMexit14(boolean mexit14) {
	this.mexit14 = mexit14;
}
public void setMexit15(boolean mexit15) {
	this.mexit15 = mexit15;
}
public void setMexit16(boolean mexit16) {
	this.mexit16 = mexit16;
}
public void setMexit17(boolean mexit17) {
	this.mexit17 = mexit17;
}
public void setMexit18(boolean mexit18) {
	this.mexit18 = mexit18;
}
public void setMexit19(boolean mexit19) {
	this.mexit19 = mexit19;
}
public void setMexit20(boolean mexit20) {
	this.mexit20 = mexit20;
}
public void setMexit21(boolean mexit21) {
	this.mexit21 = mexit21;
}
public void setMexit22(boolean mexit22) {
	this.mexit22 = mexit22;
}
public void setMexit23(boolean mexit23) {
	this.mexit23 = mexit23;
}
public boolean getMreset0() {
	return mreset0;
}
public boolean getMreset1() {
	return mreset1;
}
public boolean getMreset2() {
	return mreset2;
}
public boolean getMreset3() {
	return mreset3;
}
public boolean getMreset4() {
	return mreset4;
}
public boolean getMreset5() {
	return mreset5;
}
public boolean getMreset6() {
	return mreset6;
}
public boolean getMreset7() {
	return mreset7;
}
public boolean getMreset8() {
	return mreset8;
}
public boolean getMreset9() {
	return mreset9;
}
public boolean getMreset10() {
	return mreset10;
}
public boolean getMreset11() {
	return mreset11;
}
public boolean getMreset12() {
	return mreset12;
}
public boolean getMreset13() {
	return mreset13;
}
public boolean getMreset14() {
	return mreset14;
}
public boolean getMreset15() {
	return mreset15;
}
public boolean getMreset16() {
	return mreset16;
}
public boolean getMreset17() {
	return mreset17;
}
public boolean getMreset18() {
	return mreset18;
}
public boolean getMreset19() {
	return mreset19;
}
public boolean getMreset20() {
	return mreset20;
}
public boolean getMreset21() {
	return mreset21;
}
public boolean getMreset22() {
	return mreset22;
}
public boolean getMreset23() {
	return mreset23;
}
public void setMreset0(boolean mreset0) {
	this.mreset0 = mreset0;
}
public void setMreset1(boolean mreset1) {
	this.mreset1 = mreset1;
}
public void setMreset2(boolean mreset2) {
	this.mreset2 = mreset2;
}
public void setMreset3(boolean mreset3) {
	this.mreset3 = mreset3;
}
public void setMreset4(boolean mreset4) {
	this.mreset4 = mreset4;
}
public void setMreset5(boolean mreset5) {
	this.mreset5 = mreset5;
}
public void setMreset6(boolean mreset6) {
	this.mreset6 = mreset6;
}
public void setMreset7(boolean mreset7) {
	this.mreset7 = mreset7;
}
public void setMreset8(boolean mreset8) {
	this.mreset8 = mreset8;
}
public void setMreset9(boolean mreset9) {
	this.mreset9 = mreset9;
}
public void setMreset10(boolean mreset10) {
	this.mreset10 = mreset10;
}
public void setMreset11(boolean mreset11) {
	this.mreset11 = mreset11;
}
public void setMreset12(boolean mreset12) {
	this.mreset12 = mreset12;
}
public void setMreset13(boolean mreset13) {
	this.mreset13 = mreset13;
}
public void setMreset14(boolean mreset14) {
	this.mreset14 = mreset14;
}
public void setMreset15(boolean mreset15) {
	this.mreset15 = mreset15;
}
public void setMreset16(boolean mreset16) {
	this.mreset16 = mreset16;
}
public void setMreset17(boolean mreset17) {
	this.mreset17 = mreset17;
}
public void setMreset18(boolean mreset18) {
	this.mreset18 = mreset18;
}
public void setMreset19(boolean mreset19) {
	this.mreset19 = mreset19;
}
public void setMreset20(boolean mreset20) {
	this.mreset20 = mreset20;
}
public void setMreset21(boolean mreset21) {
	this.mreset21 = mreset21;
}
public void setMreset22(boolean mreset22) {
	this.mreset22 = mreset22;
}
public void setMreset23(boolean mreset23) {
	this.mreset23 = mreset23;
}
public String toString( ){
    return "className=RgvStatus"+
      ",dest0="+getDest0( )+
      ",dest1="+getDest1( )+
      ",dest2="+getDest2( )+
      ",dest3="+getDest3( )+
      ",dest4="+getDest4( )+
      ",dest5="+getDest5( )+
      ",dest6="+getDest6( )+
      ",dest7="+getDest7( )+
      ",dest8="+getDest8( )+
      ",dest9="+getDest9( )+
      ",dest10="+getDest10( )+
      ",dest11="+getDest11( )+
      ",dest12="+getDest12( )+
      ",dest13="+getDest13( )+
      ",dest14="+getDest14( )+
      ",dest15="+getDest15( )+
      ",dest16="+getDest16( )+
      ",dest17="+getDest17( )+
      ",dest18="+getDest18( )+
      ",dest19="+getDest19( )+
      ",dest20="+getDest20( )+
      ",dest21="+getDest21( )+
      ",dest22="+getDest22( )+
      ",dest23="+getDest23( )+
      ",online0="+getOnline0( )+
      ",online1="+getOnline1( )+
      ",online2="+getOnline2( )+
      ",online3="+getOnline3( )+
      ",online4="+getOnline4( )+
      ",online5="+getOnline5( )+
      ",online6="+getOnline6( )+
      ",online7="+getOnline7( )+
      ",online8="+getOnline8( )+
      ",online9="+getOnline9( )+
      ",online10="+getOnline10( )+
      ",online11="+getOnline11( )+
      ",online12="+getOnline12( )+
      ",online13="+getOnline13( )+
      ",online14="+getOnline14( )+
      ",online15="+getOnline15( )+
      ",online16="+getOnline16( )+
      ",online17="+getOnline17( )+
      ",online18="+getOnline18( )+
      ",online19="+getOnline19( )+
      ",online20="+getOnline20( )+
      ",online21="+getOnline21( )+
      ",online22="+getOnline22( )+
      ",online23="+getOnline23( )+
      ",complete0="+getComplete0( )+
      ",complete1="+getComplete1( )+
      ",complete2="+getComplete2( )+
      ",complete3="+getComplete3( )+
      ",complete4="+getComplete4( )+
      ",complete5="+getComplete5( )+
      ",complete6="+getComplete6( )+
      ",complete7="+getComplete7( )+
      ",complete8="+getComplete8( )+
      ",complete9="+getComplete9( )+
      ",complete10="+getComplete10( )+
      ",complete11="+getComplete11( )+
      ",complete12="+getComplete12( )+
      ",complete13="+getComplete13( )+
      ",complete14="+getComplete14( )+
      ",complete15="+getComplete15( )+
      ",complete16="+getComplete16( )+
      ",complete17="+getComplete17( )+
      ",complete18="+getComplete18( )+
      ",complete19="+getComplete19( )+
      ",complete20="+getComplete20( )+
      ",complete21="+getComplete21( )+
      ",complete22="+getComplete22( )+
      ",complete23="+getComplete23( )+
      ",enterenable0="+getEnterenable0( )+
      ",enterenable1="+getEnterenable1( )+
      ",enterenable2="+getEnterenable2( )+
      ",enterenable3="+getEnterenable3( )+
      ",enterenable4="+getEnterenable4( )+
      ",enterenable5="+getEnterenable5( )+
      ",enterenable6="+getEnterenable6( )+
      ",enterenable7="+getEnterenable7( )+
      ",enterenable8="+getEnterenable8( )+
      ",enterenable9="+getEnterenable9( )+
      ",enterenable10="+getEnterenable10( )+
      ",enterenable11="+getEnterenable11( )+
      ",enterenable12="+getEnterenable12( )+
      ",enterenable13="+getEnterenable13( )+
      ",enterenable14="+getEnterenable14( )+
      ",enterenable15="+getEnterenable15( )+
      ",enterenable16="+getEnterenable16( )+
      ",enterenable17="+getEnterenable17( )+
      ",enterenable18="+getEnterenable18( )+
      ",enterenable19="+getEnterenable19( )+
      ",enterenable20="+getEnterenable20( )+
      ",enterenable21="+getEnterenable21( )+
      ",enterenable22="+getEnterenable22( )+
      ",enterenable23="+getEnterenable23( )+
      ",exitenable0="+getExitenable0( )+
      ",exitenable1="+getExitenable1( )+
      ",exitenable2="+getExitenable2( )+
      ",exitenable3="+getExitenable3( )+
      ",exitenable4="+getExitenable4( )+
      ",exitenable5="+getExitenable5( )+
      ",exitenable6="+getExitenable6( )+
      ",exitenable7="+getExitenable7( )+
      ",exitenable8="+getExitenable8( )+
      ",exitenable9="+getExitenable9( )+
      ",exitenable10="+getExitenable10( )+
      ",exitenable11="+getExitenable11( )+
      ",exitenable12="+getExitenable12( )+
      ",exitenable13="+getExitenable13( )+
      ",exitenable14="+getExitenable14( )+
      ",exitenable15="+getExitenable15( )+
      ",exitenable16="+getExitenable16( )+
      ",exitenable17="+getExitenable17( )+
      ",exitenable18="+getExitenable18( )+
      ",exitenable19="+getExitenable19( )+
      ",exitenable20="+getExitenable20( )+
      ",exitenable21="+getExitenable21( )+
      ",exitenable22="+getExitenable22( )+
      ",exitenable23="+getExitenable23( )+
      ",exitongoing0="+getExitongoing0( )+
      ",exitongoing1="+getExitongoing1( )+
      ",exitongoing2="+getExitongoing2( )+
      ",exitongoing3="+getExitongoing3( )+
      ",exitongoing4="+getExitongoing4( )+
      ",exitongoing5="+getExitongoing5( )+
      ",exitongoing6="+getExitongoing6( )+
      ",exitongoing7="+getExitongoing7( )+
      ",exitongoing8="+getExitongoing8( )+
      ",exitongoing9="+getExitongoing9( )+
      ",exitongoing10="+getExitongoing10( )+
      ",exitongoing11="+getExitongoing11( )+
      ",exitongoing12="+getExitongoing12( )+
      ",exitongoing13="+getExitongoing13( )+
      ",exitongoing14="+getExitongoing14( )+
      ",exitongoing15="+getExitongoing15( )+
      ",exitongoing16="+getExitongoing16( )+
      ",exitongoing17="+getExitongoing17( )+
      ",exitongoing18="+getExitongoing18( )+
      ",exitongoing19="+getExitongoing19( )+
      ",exitongoing20="+getExitongoing20( )+
      ",exitongoing21="+getExitongoing21( )+
      ",exitongoing22="+getExitongoing22( )+
      ",exitongoing23="+getExitongoing23( )+
      ",workstationoverload0="+getWorkstationoverload0( )+
      ",workstationoverload1="+getWorkstationoverload1( )+
      ",workstationoverload2="+getWorkstationoverload2( )+
      ",workstationoverload3="+getWorkstationoverload3( )+
      ",workstationoverload4="+getWorkstationoverload4( )+
      ",workstationoverload5="+getWorkstationoverload5( )+
      ",workstationoverload6="+getWorkstationoverload6( )+
      ",workstationoverload7="+getWorkstationoverload7( )+
      ",workstationoverload8="+getWorkstationoverload8( )+
      ",workstationoverload9="+getWorkstationoverload9( )+
      ",workstationoverload10="+getWorkstationoverload10( )+
      ",workstationoverload11="+getWorkstationoverload11( )+
      ",workstationoverload12="+getWorkstationoverload12( )+
      ",workstationoverload13="+getWorkstationoverload13( )+
      ",workstationoverload14="+getWorkstationoverload14( )+
      ",workstationoverload15="+getWorkstationoverload15( )+
      ",workstationoverload16="+getWorkstationoverload16( )+
      ",workstationoverload17="+getWorkstationoverload17( )+
      ",workstationoverload18="+getWorkstationoverload18( )+
      ",workstationoverload19="+getWorkstationoverload19( )+
      ",workstationoverload20="+getWorkstationoverload20( )+
      ",workstationoverload21="+getWorkstationoverload21( )+
      ",workstationoverload22="+getWorkstationoverload22( )+
      ",workstationoverload23="+getWorkstationoverload23( )+
      ",railwarning0="+getRailwarning0( )+
      ",railwarning1="+getRailwarning1( )+
      ",railwarning2="+getRailwarning2( )+
      ",railwarning3="+getRailwarning3( )+
      ",railwarning4="+getRailwarning4( )+
      ",railwarning5="+getRailwarning5( )+
      ",railwarning6="+getRailwarning6( )+
      ",railwarning7="+getRailwarning7( )+
      ",railwarning8="+getRailwarning8( )+
      ",railwarning9="+getRailwarning9( )+
      ",railwarning10="+getRailwarning10( )+
      ",railwarning11="+getRailwarning11( )+
      ",railwarning12="+getRailwarning12( )+
      ",railwarning13="+getRailwarning13( )+
      ",railwarning14="+getRailwarning14( )+
      ",railwarning15="+getRailwarning15( )+
      ",railwarning16="+getRailwarning16( )+
      ",railwarning17="+getRailwarning17( )+
      ",railwarning18="+getRailwarning18( )+
      ",railwarning19="+getRailwarning19( )+
      ",railwarning20="+getRailwarning20( )+
      ",railwarning21="+getRailwarning21( )+
      ",railwarning22="+getRailwarning22( )+
      ",railwarning23="+getRailwarning23( )+
      ",urgentstop0="+getUrgentstop0( )+
      ",urgentstop1="+getUrgentstop1( )+
      ",urgentstop2="+getUrgentstop2( )+
      ",urgentstop3="+getUrgentstop3( )+
      ",urgentstop4="+getUrgentstop4( )+
      ",urgentstop5="+getUrgentstop5( )+
      ",urgentstop6="+getUrgentstop6( )+
      ",urgentstop7="+getUrgentstop7( )+
      ",urgentstop8="+getUrgentstop8( )+
      ",urgentstop9="+getUrgentstop9( )+
      ",urgentstop10="+getUrgentstop10( )+
      ",urgentstop11="+getUrgentstop11( )+
      ",urgentstop12="+getUrgentstop12( )+
      ",urgentstop13="+getUrgentstop13( )+
      ",urgentstop14="+getUrgentstop14( )+
      ",urgentstop15="+getUrgentstop15( )+
      ",urgentstop16="+getUrgentstop16( )+
      ",urgentstop17="+getUrgentstop17( )+
      ",urgentstop18="+getUrgentstop18( )+
      ",urgentstop19="+getUrgentstop19( )+
      ",urgentstop20="+getUrgentstop20( )+
      ",urgentstop21="+getUrgentstop21( )+
      ",urgentstop22="+getUrgentstop22( )+
      ",urgentstop23="+getUrgentstop23( )+
      ",iostatus0="+getIostatus0( )+
      ",iostatus1="+getIostatus1( )+
      ",iostatus2="+getIostatus2( )+
      ",iostatus3="+getIostatus3( )+
      ",iostatus4="+getIostatus4( )+
      ",iostatus5="+getIostatus5( )+
      ",iostatus6="+getIostatus6( )+
      ",iostatus7="+getIostatus7( )+
      ",iostatus8="+getIostatus8( )+
      ",iostatus9="+getIostatus9( )+
      ",iostatus10="+getIostatus10( )+
      ",iostatus11="+getIostatus11( )+
      ",iostatus12="+getIostatus12( )+
      ",iostatus13="+getIostatus13( )+
      ",rgventerexitoverload="+getRgventerexitoverload( )+
      ",rgvmoveoverload="+getRgvmoveoverload( )+
      ",rgvrailwarn="+getRgvrailwarn( )+
      ",rgvservomoterwarn="+getRgvservomoterwarn( )+
      ",rgvprezonewarn="+getRgvprezonewarn( )+
      ",rgvbackzonewarn="+getRgvbackzonewarn( )+
      ",rgvlightcovered="+getRgvlightcovered( )+
      ",rgvfull="+getRgvfull( )+
      ",rgvruning="+getRgvruning( )+
      ",rgvcurrentpos="+getRgvcurrentpos( )+
      ",rgvdestpos="+getRgvdestpos( )+
      ",plcsystemrunning="+getPlcsystemrunning( )+
      ",plcbysoftware="+getPlcbysoftware( )+
      ",plconautocontroll="+getPlconautocontroll( )+
      ",combinateurgent="+getCombinateurgent( )+
      ",oilpumpoverload="+getOilpumpoverload( )+
      ",connectpoweroverload="+getConnectpoweroverload( )+
      ",liftpoweroverload="+getLiftpoweroverload( )+
      ",phrasefailed="+getPhrasefailed( )+
      ",maintaindooropen="+getMaintaindooropen( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( ) ;
 }
}