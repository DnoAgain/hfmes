package com.proiot.form.validation;




import java.util.Date;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
 /***字段级别，日期进行验证 ***/
public class NuallableDateValidator implements ConstraintValidator<NullableDate, Date> {
 
    @Override
    public void initialize(NullableDate paramA) {
    }
 
    @Override
    public boolean isValid(Date date, ConstraintValidatorContext ctx) {
    	System.out.println("NuallableDateValidator validate running");
        if(date == null){
            return true;
        }
        
        return true;
       
    }
 
}
