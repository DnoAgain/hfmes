package com.proiot.utils.database;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.DefaultResourceLoader;

import com.proiot.utils.file.FileUtils;

public class GenerateDomain {
	public String getEntityHeader(String moduleBase, String className,
			String tableName) {
		StringBuffer strbf = new StringBuffer();
		strbf.append("package " + moduleBase + ".domain;\n")
				.append("import java.io.Serializable;\n")
				.append("import java.util.Date;\n")
				.append("import java.io.Serializable;\n")
				.append("import javax.persistence.Column;\n")
				.append("import javax.persistence.Id;\n")
				.append("import javax.persistence.Entity;\n")
				.append("import javax.persistence.FetchType;\n")
				.append("import javax.persistence.JoinColumn;\n")
				.append("import javax.persistence.JoinTable;\n")
				.append("import javax.persistence.ManyToMany;\n")
				.append("import javax.persistence.ManyToOne;\n")
				.append("import javax.persistence.OrderBy;\n")
				.append("import javax.persistence.Table;\n")
				.append("import javax.persistence.Transient;\n")
				.append("import javax.validation.constraints.NotNull;\n")
				.append("import javax.validation.constraints.Pattern;\n")
				.append("import javax.validation.constraints.Size;\n")
				.append("import org.hibernate.annotations.Cache;\n")
				.append("import org.hibernate.annotations.CacheConcurrencyStrategy;\n")
				.append("import org.hibernate.annotations.DynamicInsert;\n")
				.append("import org.hibernate.annotations.DynamicUpdate;\n")
				.append("import org.hibernate.annotations.Fetch;\n")
				.append("import org.hibernate.annotations.FetchMode;\n")
				.append("import org.hibernate.annotations.NotFound;\n")
				.append("import org.hibernate.annotations.NotFoundAction;\n")
				.append("import org.hibernate.annotations.Where;\n")
				.append("import com.proiot.frame.domain.BaseObject;\n")
				.append("import javax.persistence.GeneratedValue;\n")
				.append("import javax.persistence.GenerationType;\n")
				.append("import javax.persistence.SequenceGenerator;\n")
				.append("@Entity\n")
				.append("@Table(name = \"" + tableName + "\")\n")
				.append("public class " + className + "  extends BaseObject<"
						+ className + ">").append("{\n");

		return strbf.toString();
	}

	public String getDataType(int dataType) {
		
		String ds = "";
		switch (dataType) {
		case java.sql.Types.CHAR:
		case java.sql.Types.VARCHAR:
			ds = "String";
			break;
		case java.sql.Types.INTEGER:
		case java.sql.Types.SMALLINT:
			ds = "int";
			break;
		case java.sql.Types.DATE:
		case java.sql.Types.TIMESTAMP:
			ds = "Date";
			break;
		case java.sql.Types.DECIMAL:
		case java.sql.Types.NUMERIC:
			ds = "double";
			break;
		case java.sql.Types.BOOLEAN:
		case java.sql.Types.BIT:	
			ds="boolean";
			break;
		case java.sql.Types.REAL:
			ds="float";
			break;
		default:
			ds = "notDefine=" + dataType;
		}
		return ds;
	}

	/*public String getDataName(String fieldName) {
		String dataName = "";
		if (fieldName.indexOf("_") > 0) {
			String ds[] = StringUtils.split(fieldName, "_");
			dataName = ds[0] + captureName(ds[1]);
		} else {
			dataName = fieldName;
		}

		return dataName;
	}*/
	
	
	public String getDataName(String fieldName) {
		String dataName = "";
		if (fieldName.indexOf("_") > 0) {
			String ds[] = StringUtils.split(fieldName, "_");
			dataName = ds[0];
			for(int i=1;i<ds.length;i++)
			dataName = dataName + captureName(ds[i]);
		} else {
			dataName = fieldName;
		}

		return dataName;
	}

	/** 首字母变成大写 */
	public String captureName(String name) {
		char[] cs = name.toCharArray();
		if (cs[0] > 96)
			cs[0] -= 32;
		return String.valueOf(cs);
	}

	public String getIdAnnotation(String tableName) {
		StringBuffer bf = new StringBuffer();
		bf.append("  @Id\n");
		bf.append("  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator=\""
				+ tableName + "_ID_SEQ\")\n");
		bf.append("  @SequenceGenerator(name=\"" + tableName
				+ "_ID_SEQ\",sequenceName=\"" + tableName
				+ "_id_seq\",allocationSize=1)\n");
		return bf.toString();
		// @Id
		// @GeneratedValue(strategy=GenerationType.SEQUENCE,
		// generator="Organization_ID_SEQ" )
		// @SequenceGenerator(name="Organization_ID_SEQ",sequenceName="organization_id_seq",
		// allocationSize=1)
	}

	// @Column(name="USER_NAME_CN")
	public String getFieldString(DataField field) {
		StringBuffer bf = new StringBuffer();		
		bf.append("  @Column(name=\"" + field.getFieldName() + "\")\n");
		bf.append("  private ");
		bf.append(getDataType(field.getDataType()));
		bf.append(" ");
		bf.append(getDataName(field.getFieldName()));
		bf.append(";\n");
		return bf.toString();
	}

	public String getFieldSetter(DataField field) {
		StringBuffer bf = new StringBuffer();
		bf.append("  public void set"
				+ captureName(getDataName(field.getFieldName())));
		bf.append("(");
		bf.append(getDataType(field.getDataType()));
		bf.append(" ");
		bf.append(getDataName(field.getFieldName()));
		bf.append("){\n");
		bf.append("     this." + getDataName(field.getFieldName()) + "="
				+ getDataName(field.getFieldName()) + ";\n");
		bf.append("  }\n");
		return bf.toString();
	}

	public String getFieldGetter(DataField field) {
		StringBuffer bf = new StringBuffer();
		bf.append("  public " + getDataType(field.getDataType()) + "  get"
				+ captureName(getDataName(field.getFieldName())));
		bf.append("( ){\n");
		bf.append("     return " + getDataName(field.getFieldName()) + ";\n");
		bf.append("  }\n");
		return bf.toString();
	}

	public String getToString(String className, ArrayList<DataField> fields) {
		StringBuffer bf = new StringBuffer();
		bf.append("   public String toString( ){\n");
		bf.append("    return " + "\"className=" + className + "\"");
		for (DataField field : fields) {
			bf.append("+\n      \"," + getDataName(field.getFieldName())
					+ "=\"+" + "get"
					+ captureName(getDataName(field.getFieldName())) + "( )");
		}
		bf.append(" ;\n }\n");
		return bf.toString();

	}

	public String getFileFullPath(String moduleBase, String className)
			throws Exception {
		File projectPath = new DefaultResourceLoader().getResource("")
				.getFile();
		String separator = File.separator;
		while (!new File(projectPath.getPath() + separator + "src" + separator
				+ "java").exists()) {
			projectPath = projectPath.getParentFile();
		}
		System.out.println("projectPath:" + projectPath.getPath());

		String tplPath = StringUtils.replace(projectPath
				+ "/src/java/com/proiot/utils/database/template", "/",
				separator);

		String daoPath = StringUtils.replaceEach(projectPath + "/src/java/"
				+ StringUtils.lowerCase(moduleBase) + "/domain", new String[] {
				"/", "." }, new String[] { separator, separator });
		// String fileName = "g:/temp/javaFiles/" + className + "Dao.java";
		String fileName = daoPath + separator + className + ".java";
		return fileName;
	}

	public boolean checkNeedField(String column_name) {
		if (column_name.equalsIgnoreCase("create_by")
				|| column_name.equalsIgnoreCase("update_by")
				|| column_name.equalsIgnoreCase("version")
				|| column_name.equalsIgnoreCase("create_datetime")
				|| column_name.equalsIgnoreCase("update_datetime"))
			return false;
		return true;
	}

	public void getJavaDomain(String moduleBase, String className,
			String tableName, ArrayList<DataField> fields) throws Exception {
		String fileName = getFileFullPath(moduleBase, className);
		
		if(!FileUtils.createFile(fileName))return ;
		
		BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
		String header = getEntityHeader(moduleBase, className, tableName);
		writer.write(header);
		for (DataField field : fields) {
			if (field.getFieldName().equalsIgnoreCase("id")) {
				writer.write(getIdAnnotation(tableName));
				
			}
			if(field.getFieldName().equalsIgnoreCase("code")){
				writer.write("@Size(min = 3, max = 6)\n");
				writer.write("@Pattern(regexp=\"[a-z,A-Z]\\\\w{2,5}\")\n");				
			}
			if (checkNeedField(field.getFieldName()))
				writer.write(getFieldString(field));
		}
		for (DataField field : fields) {
			if (checkNeedField(field.getFieldName())) {
				writer.write(getFieldSetter(field));
				writer.write(getFieldGetter(field));
			}
		}
		writer.write(getToString(className, fields));
		writer.write("}");
		writer.close();
	}
	
	

}
