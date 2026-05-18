-- Function: auto_generatetask()

-- DROP FUNCTION auto_generatetask(); 
/****自动产生任务*clark rao**/
CREATE OR REPLACE FUNCTION auto_generatetask()
  RETURNS integer AS
$BODY$
declare 

deviceCode DEVICE_CHECKRULE.DEVICE_CODE%TYPE;
createDate DEVICE_CHECKRULE. create_datetime%TYPE;
txtCreateDate text;
TASK_CODE text;
TASKCOUNT integer;
RULE_ROW DEVICE_CHECKRULE%ROWTYPE;
DEVICE_ROW DEVICE%ROWTYPE;
FACTORY_CODE  DEVICE.FACTORY_CODE%TYPE;
GIS_LOCATION DEVICE.LOCATION_CODE%TYPE;
PLANSTART_DATETIME WORK_TASK.PLANSTART_DATETIME%TYPE;
PLANEND_DATETIME WORK_TASK.PLANEND_DATETIME%TYPE;
CHECKRUKE_CODE VARCHAR(50);
todaytaskno NUMERIC(19,0);
tempCount integer;


ruleCursor CURSOR FOR  SELECT * FROM DEVICE_CHECKRULE;
     BEGIN         
        /*FOR  RULE_ROW IN ( SELECT * FROM DEVICE_CHECKRULE)        
         LOOP*/
        /*OPEN ruleCursor;*/
        FOR   RULE_ROW  IN ruleCursor 
        LOOP
         SELECT WORK_TASK.PLANEND_DATETIME  INTO PLANEND_DATETIME FROM WORK_TASK WHERE WORK_TASK.DEVICE_CODE=RULE_ROW.DEVICE_CODE 
             AND WORK_TASK.SPEC_CODE=  RULE_ROW.CODE ORDER BY  WORK_TASK.PLANEND_DATETIME DESC LIMIT 1;
         IF FOUND THEN   
            IF PLANEND_DATETIME> NOW() THEN
              CONTINUE;
            END IF;  
         END IF;   
            PLANSTART_DATETIME= NOW();
            CASE 
               WHEN RULE_ROW.PERIOD_UNIT='minute' THEN
                    PLANEND_DATETIME=  NOW() + cast(RULE_ROW.PERIOD||' minute' as interval);
               WHEN RULE_ROW.PERIOD_UNIT='hour' THEN
                    PLANEND_DATETIME=  NOW() + cast(RULE_ROW.PERIOD||' hour' as interval);
               WHEN RULE_ROW.PERIOD_UNIT='day' THEN
                    PLANEND_DATETIME=  NOW() + cast(RULE_ROW.PERIOD||' day' as interval);
            END CASE; 
         
        /* txtCreateDate :=to_char(NOW(), 'YYYY-MM-DD-HH24-MI-SS'); */
         txtCreateDate :=to_char(NOW(), 'YYYYMMDDHH24MI'); 

        select count(*) into tempCount  from work_task where create_datetime > current_date;
        if tempCount is null  or tempCount=0  then
            PERFORM setval('todaytaskno_seq', 1); 
        end if;
        select * into todaytaskno from nextval('todaytaskno_seq');
        todaytaskno=todaytaskno-1;
       
         
         TASK_CODE:=RULE_ROW.DEVICE_CODE || '-' || txtCreateDate  ||'-' ||  todaytaskno;         
         SELECT DEVICE.FACTORY_CODE, DEVICE.LOCATION_CODE INTO FACTORY_CODE, GIS_LOCATION FROM DEVICE WHERE DEVICE.CODE= RULE_ROW.DEVICE_CODE;
         INSERT INTO WORK_TASK(
            CODE, NAME_EN, NAME_CN, CREATE_BY, UPDATE_BY, CREATE_DATETIME, 
            UPDATE_DATETIME, VERSION, SPEC_CODE, INCHARGE, ASSIGN_BY, PRIORITY, 
            FACTORY_CODE, DEVICE_CODE,GIS_LOCATION,LOCATION_CODE, PLANSTART_DATETIME, PLANEND_DATETIME) values(TASK_CODE, 'EN', 'CN','SYSTEM','SYSTEM', NOW(), 
            NOW(), 1, RULE_ROW.CODE, RULE_ROW.INCHARGE, 'SYSTEM', 1, 
            FACTORY_CODE,RULE_ROW.DEVICE_CODE, GIS_LOCATION,RULE_ROW.LOCATION_CODE,PLANSTART_DATETIME,PLANEND_DATETIME);
       
         END LOOP;
        /* CLOSE    ruleCursor; */
          
        return null;
     END;
$BODY$
  LANGUAGE plpgsql VOLATILE
  COST 100;
ALTER FUNCTION auto_generatetask()
  OWNER TO postgres;
