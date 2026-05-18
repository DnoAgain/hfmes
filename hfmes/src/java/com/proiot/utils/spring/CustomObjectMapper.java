package com.proiot.utils.spring;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

//import org.codehaus.jackson.JsonGenerator;
//import org.codehaus.jackson.JsonProcessingException;
//import org.codehaus.jackson.map.JsonSerializer;
//import org.codehaus.jackson.map.SerializerProvider;
//import org.codehaus.jackson.map.ser.CustomSerializerFactory;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ser.SerializerFactory;

/****** 将Json返回的日期长数据转换成YYYY-DD-MM 日期格式 **/
public class CustomObjectMapper extends ObjectMapper {

	/*public CustomObjectMapper() {
		CustomSerializerFactory factory = new CustomSerializerFactory();
		factory.addGenericMapping(Date.class, new JsonSerializer<Date>() {
			@Override
			public void serialize(Date value, JsonGenerator jsonGenerator,
					SerializerProvider provider) throws IOException,
					JsonProcessingException {
				SimpleDateFormat sdf = new SimpleDateFormat(
						"yyyy-MM-dd HH:mm:ss");
				jsonGenerator.writeString(sdf.format(value));
			}
		});
		this.setSerializerFactory(factory);
	}*/
	public CustomObjectMapper(){
		this.setDateFormat( new SimpleDateFormat(
				"yyyy-MM-dd HH:mm:ss"));
		
	  	
	}
}