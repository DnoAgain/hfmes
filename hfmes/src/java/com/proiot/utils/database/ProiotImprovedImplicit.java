package com.proiot.utils.database;

import org.hibernate.boot.model.naming.ImplicitBasicColumnNameSource;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.ArrayList;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.ImplicitAnyKeyColumnNameSource;

public class ProiotImprovedImplicit extends PhysicalNamingStrategyStandardImpl {

	public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment jdbcEnvironment) {
		String s = name.getText();
		
		
		int found = 0;
		int pre = 0;
		ArrayList<Integer> fs = new ArrayList<Integer>();
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
				fs.add(i);
			}
		}
		String columnName = "";
		if (fs.size() == 0) {
			columnName = s.toLowerCase();
			// return Identifier.toIdentifier(s.toLowerCase());
		} else {
			columnName="";
			
			columnName="";
			found = 0;
			pre = 0;
			for (int i = 0; i < fs.size(); i++) {
				found = fs.get(i).intValue();
				if (i == 0) {
					columnName = columnName + s.substring(pre, found);
				} else {
					columnName = columnName + "_" + s.substring(pre, found);
				}
				pre = found;
			}
			columnName=columnName+"_"+s.substring(pre);
		}
		columnName=columnName.toLowerCase();
		/*System.out.println("toPhysicalColumnName=" + name.getCanonicalName() + "," + name.getText() + ","
				+ name.render() + "," + columnName);*/

		return Identifier.toIdentifier(columnName);

	}

	

}
