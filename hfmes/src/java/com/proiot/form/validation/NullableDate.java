package com.proiot.form.validation; 
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
 

import javax.validation.Constraint;
import javax.validation.Payload;
 /***可以叠加，但不可以覆盖***/
@Documented
@Constraint(validatedBy = NuallableDateValidator.class)
@Target( { ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface NullableDate {
  
	
    String message() default "{NullableDate.nullable}";
      
    Class<?>[] groups() default {};
      
    Class<? extends Payload>[] payload() default {};
       
}
