package com.proiot.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLSererImageTest {
	
	
	
	
	private void getByteaFromSQL(String code)
	{  
	        Connection conn = null;
	        Statement stmt = null;
	        ResultSet rs = null;
	        try
	        {
	            String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
	            
	            //String  url = "jdbc:sqlserver://192.168.10.215:54364;databaseName=master;IntegratedSecurity=True";;
	            String  url = "jdbc:sqlserver://192.168.10.215:1433;databaseName=GY-MIS";
	            Class.forName(driver);
	            conn = DriverManager.getConnection(url, "sa", "123");
	            System.out.println("connected");
	            stmt = conn.createStatement();
	            String sql = "select 分闸图形 from testrecord  where 产品编号 = '"+code+"'";
	            rs = stmt.executeQuery(sql);
	            System.out.println("sql=" + sql);
	            while (rs.next())
	            {
	            	 
	                System.out.println(rs.getMetaData().getColumnTypeName(1));
	                OutputStream ops = null;
	                InputStream ips = null;
	                //String fpath="d:\\qc\\"+code+".jpg";
	                String fpath="/Users/raohanmin/Documents/rhm/"+code+"_off.jpg";
	                System.out.println("output file:"+fpath);
	                File file = new File(fpath);
	                try
	                {
	                   ips = rs.getBinaryStream(1);
	                   byte[] buffer = new byte[ips.available()];//or other value like 1024
	                   ops = new FileOutputStream(file);
	                   for (int i; (i = ips.read(buffer)) > 0;)
	                   {
	                        ops.write(buffer, 0, i);
	                        ops.flush();
	                   }
	                }
	                catch (Exception ex)
	                {
	                    ex.printStackTrace(System.out);
	                }
	                finally
	                {
	                    ips.close();
	                    ops.close();
	                }
	            }
	        }
	        catch (Exception ex)
	        {
	            ex.printStackTrace(System.out);
	        }
	        finally
	        {
	            try
	            {
	                if(rs!=null)
	                rs.close();
	                if(stmt!=null)
	                stmt.close();
	                if(conn!=null)
	                conn.close();
	            }
	            catch (SQLException ex)
	            {
	                 ex.printStackTrace(System.out);
	            }
	        }
	    }
	
	private void saveBytesToFile(String fileName, InputStream ips){
		String fpath="/Users/raohanmin/Documents/rhm/"+fileName;
		OutputStream ops = null;
		File file = new File(fpath);
        try
        {
           
           byte[] buffer = new byte[ips.available()];//or other value like 1024
           ops = new FileOutputStream(file);
           for (int i; (i = ips.read(buffer)) > 0;)
           {
                ops.write(buffer, 0, i);
                ops.flush();
           }
        }
        catch (Exception ex)
        {
            ex.printStackTrace(System.out);
        }finally{
        	try{
            ips.close();
            ops.close();
        	}catch(IOException e){
        		e.printStackTrace(System.out);
        	}
        }
		
	}
	private void getDateTimeFromSQL(String code)
	{  
	        Connection conn = null;
	        Statement stmt = null;
	        ResultSet rs = null;
	        try
	        {
	            String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
	            
	            //String  url = "jdbc:sqlserver://192.168.10.215:54364;databaseName=master;IntegratedSecurity=True";;
	            String  url = "jdbc:sqlserver://192.168.10.215:1433;databaseName=GY-MIS";
	            Class.forName(driver);
	            conn = DriverManager.getConnection(url, "sa", "123");
	            System.out.println("connected");
	            stmt = conn.createStatement();
	            String sql = "select 磨合开始时间,磨合结束时间,磨合OK, 磨合额定次数,磨合低压次数,磨合高压次数,磨合重合次数,"
	            		  +"特性开始时间,特性结束时间,特性OK,线路名称,操作员姓名,"
	            		  +"真空灭弧室编号A,真空灭弧室编号B,真空灭弧室编号C,"
	            		  +"动作电流,动作时间A,动作时间B,动作时间C,"
	            		  + "速度A,速度B,速度C,"
	            		  + "行程A,行程B,行程C,"
	            		  + "超行程A,超行程B,超行程C,"
	            		  + "开距A,开距B,开距C,"
	            		  + "过冲A,过冲B,过冲C,"
	            		  + "反弹A,反弹B,反弹C,"
	            		  + "弹跳A,弹跳B,弹跳C,"
	            		  + "同期,"
	            		  +"动作电流1,动作时间A1,动作时间B1,动作时间C1,"
	            		  + "速度A1,速度B1,速度C1,"
	            		  + "行程A1,行程B1,行程C1,"
	            		  + "超行程A1,超行程B1,超行程C1,"
	            		  + "开距A1,开距B1,开距C1,"
	            		  + "过冲A1,过冲B1,过冲C1,"
	            		  + "反弹A1,反弹B1,反弹C1,"
	            		  + "弹跳A1,弹跳B1,弹跳C1,"
	            		  + "同期1,"
	            		  + "合闸图形,分闸图形,"
	            		  +"终检开始时间,终检结束时间,"
	            		  +"终检耐压OK,终检电阻OK,终检合分OK,"
	            		  +"回路电阻A,回路电阻B,回路电阻C   "
	            		+" from testrecord  where 产品编号 = '"+code+"'";
	            rs = stmt.executeQuery(sql);
	            System.out.println("sql=" + sql);
	            while (rs.next())
	            {
	                /***磨合开始时间****/ 
	                System.out.println(rs.getMetaData().getColumnName(1)+":"+rs.getMetaData().getColumnTypeName(1)+"="+rs.getTimestamp(1));
	                /***磨合结束时间****/ 
	                System.out.println(rs.getMetaData().getColumnName(2)+":"+rs.getMetaData().getColumnTypeName(2)+"="+rs.getTimestamp(2));
	                /*****磨合OK *******/
	                System.out.println(rs.getMetaData().getColumnName(3)+":"+rs.getMetaData().getColumnTypeName(3)+"="+rs.getInt(3));
	                /****磨合额定次数***/
	                System.out.println(rs.getMetaData().getColumnName(4)+":"+rs.getMetaData().getColumnTypeName(4)+"="+rs.getInt(4));
	                /***磨合低压次数，85%的额定电压****/
	                System.out.println(rs.getMetaData().getColumnName(5)+":"+rs.getMetaData().getColumnTypeName(5)+"="+rs.getInt(5));
	                /***磨合高压次数，110%的额定电压****/
	                System.out.println(rs.getMetaData().getColumnName(6)+":"+rs.getMetaData().getColumnTypeName(6)+"="+rs.getInt(6));
	                /***磨合重合次数***/
	                System.out.println(rs.getMetaData().getColumnName(7)+":"+rs.getMetaData().getColumnTypeName(7)+"="+rs.getInt(7));
	               /***磨合结束,耐压开始***/
	                
	                /******特性开始****/
	                System.out.println(rs.getMetaData().getColumnName(8)+":"+rs.getMetaData().getColumnTypeName(8)+"="+rs.getTimestamp(8));
	                /**** 特性结束时间***/
	                System.out.println(rs.getMetaData().getColumnName(9)+":"+rs.getMetaData().getColumnTypeName(9)+"="+rs.getTimestamp(9));
	                /***** 特性OK ****/
	                System.out.println(rs.getMetaData().getColumnName(10)+":"+rs.getMetaData().getColumnTypeName(10)+"="+rs.getInt(10));
	                /********特性线路名称****/
	                System.out.println(rs.getMetaData().getColumnName(11)+":"+rs.getMetaData().getColumnTypeName(11)+"="+rs.getString(11));
	                /****特性操作员姓名****/
	                System.out.println(rs.getMetaData().getColumnName(12)+":"+rs.getMetaData().getColumnTypeName(12)+"="+rs.getString(12));
	                /*****灭弧室编号A****/
	                System.out.println(rs.getMetaData().getColumnName(13)+":"+rs.getMetaData().getColumnTypeName(13)+"="+rs.getString(13));
	                /*****灭弧室编号B****/
	                System.out.println(rs.getMetaData().getColumnName(14)+":"+rs.getMetaData().getColumnTypeName(14)+"="+rs.getString(14));
	                /*****灭弧室编号C****/
	                System.out.println(rs.getMetaData().getColumnName(15)+":"+rs.getMetaData().getColumnTypeName(15)+"="+rs.getString(15));
	                
	                /****动作电流*****/
	                System.out.println(rs.getMetaData().getColumnName(16)+":"+rs.getMetaData().getColumnTypeName(16)+"="+rs.getString(16));
	                
	                /***动作时间A**/
	                System.out.println(rs.getMetaData().getColumnName(17)+":"+rs.getMetaData().getColumnTypeName(17)+"="+rs.getFloat(17));
	                /***动作时间B**/
	                System.out.println(rs.getMetaData().getColumnName(18)+":"+rs.getMetaData().getColumnTypeName(18)+"="+rs.getFloat(18));
	                /***动作时间C**/
	                System.out.println(rs.getMetaData().getColumnName(19)+":"+rs.getMetaData().getColumnTypeName(18)+"="+rs.getFloat(19));
	                
	                /***速度A**/
	                System.out.println(rs.getMetaData().getColumnName(20)+":"+rs.getMetaData().getColumnTypeName(20)+"="+rs.getFloat(20));
	                /***速度B**/
	                System.out.println(rs.getMetaData().getColumnName(21)+":"+rs.getMetaData().getColumnTypeName(21)+"="+rs.getFloat(21));
	                /***速度C**/
	                System.out.println(rs.getMetaData().getColumnName(22)+":"+rs.getMetaData().getColumnTypeName(22)+"="+rs.getFloat(22));
	                /***行程A**/
	                System.out.println(rs.getMetaData().getColumnName(23)+":"+rs.getMetaData().getColumnTypeName(23)+"="+rs.getFloat(23));
	                /***行程B**/
	                System.out.println(rs.getMetaData().getColumnName(24)+":"+rs.getMetaData().getColumnTypeName(24)+"="+rs.getFloat(24));
	                /***行程C**/
	                System.out.println(rs.getMetaData().getColumnName(25)+":"+rs.getMetaData().getColumnTypeName(25)+"="+rs.getFloat(24));
	                
	                /***超行程A**/
	                System.out.println(rs.getMetaData().getColumnName(26)+":"+rs.getMetaData().getColumnTypeName(26)+"="+rs.getFloat(26));
	                /***超行程B**/
	                System.out.println(rs.getMetaData().getColumnName(27)+":"+rs.getMetaData().getColumnTypeName(27)+"="+rs.getFloat(27));
	                /***超行程C**/
	                System.out.println(rs.getMetaData().getColumnName(28)+":"+rs.getMetaData().getColumnTypeName(28)+"="+rs.getFloat(28));
	                
	                /***开距A**/
	                System.out.println(rs.getMetaData().getColumnName(29)+":"+rs.getMetaData().getColumnTypeName(29)+"="+rs.getFloat(29));
	                /***开距B**/
	                System.out.println(rs.getMetaData().getColumnName(30)+":"+rs.getMetaData().getColumnTypeName(30)+"="+rs.getFloat(30));
	                /****开距C**/
	                System.out.println(rs.getMetaData().getColumnName(31)+":"+rs.getMetaData().getColumnTypeName(31)+"="+rs.getFloat(31));
	                
	                /**过冲A*****/
	                System.out.println(rs.getMetaData().getColumnName(32)+":"+rs.getMetaData().getColumnTypeName(32)+"="+rs.getFloat(32));
	                /**过冲B*****/
	                System.out.println(rs.getMetaData().getColumnName(33)+":"+rs.getMetaData().getColumnTypeName(33)+"="+rs.getFloat(33));
	                /**过冲C*****/
	                System.out.println(rs.getMetaData().getColumnName(34)+":"+rs.getMetaData().getColumnTypeName(34)+"="+rs.getFloat(34));
	                
	                
	                /***反弹A***/
	                System.out.println(rs.getMetaData().getColumnName(35)+":"+rs.getMetaData().getColumnTypeName(35)+"="+rs.getFloat(35));
	                /***反弹B***/
	                System.out.println(rs.getMetaData().getColumnName(36)+":"+rs.getMetaData().getColumnTypeName(36)+"="+rs.getFloat(36));
	                /***反弹C***/
	                System.out.println(rs.getMetaData().getColumnName(37)+":"+rs.getMetaData().getColumnTypeName(37)+"="+rs.getFloat(37));
	                
	                
	                /***弹跳A***/
	                System.out.println(rs.getMetaData().getColumnName(38)+":"+rs.getMetaData().getColumnTypeName(38)+"="+rs.getFloat(38));
	                /***弹跳B***/
	                System.out.println(rs.getMetaData().getColumnName(39)+":"+rs.getMetaData().getColumnTypeName(39)+"="+rs.getFloat(39));
	                /***弹跳C***/
	                System.out.println(rs.getMetaData().getColumnName(40)+":"+rs.getMetaData().getColumnTypeName(40)+"="+rs.getFloat(40));
	                
	                /*****同期****/
	                System.out.println(rs.getMetaData().getColumnName(41)+":"+rs.getMetaData().getColumnTypeName(41)+"="+rs.getFloat(41));
	                
	                
	                
	                /****动作电流1*****/
	                System.out.println(rs.getMetaData().getColumnName(42)+":"+rs.getMetaData().getColumnTypeName(42)+"="+rs.getString(42));
	                
	                /***动作时间A1**/
	                System.out.println(rs.getMetaData().getColumnName(43)+":"+rs.getMetaData().getColumnTypeName(43)+"="+rs.getFloat(43));
	                /***动作时间B1**/
	                System.out.println(rs.getMetaData().getColumnName(44)+":"+rs.getMetaData().getColumnTypeName(44)+"="+rs.getFloat(44));
	                /***动作时间C1**/
	                System.out.println(rs.getMetaData().getColumnName(45)+":"+rs.getMetaData().getColumnTypeName(45)+"="+rs.getFloat(45));
	                
	                
	                /***速度A1**/
	                System.out.println(rs.getMetaData().getColumnName(46)+":"+rs.getMetaData().getColumnTypeName(46)+"="+rs.getFloat(46));
	                /***速度B1**/
	                System.out.println(rs.getMetaData().getColumnName(47)+":"+rs.getMetaData().getColumnTypeName(47)+"="+rs.getFloat(47));
	                /***速度C1**/
	                System.out.println(rs.getMetaData().getColumnName(48)+":"+rs.getMetaData().getColumnTypeName(48)+"="+rs.getFloat(48));
	                
	                /***行程A1**/
	                System.out.println(rs.getMetaData().getColumnName(49)+":"+rs.getMetaData().getColumnTypeName(49)+"="+rs.getFloat(49));
	                /***行程B1**/
	                System.out.println(rs.getMetaData().getColumnName(50)+":"+rs.getMetaData().getColumnTypeName(50)+"="+rs.getFloat(50));
	                /***行程C1**/
	                System.out.println(rs.getMetaData().getColumnName(51)+":"+rs.getMetaData().getColumnTypeName(51)+"="+rs.getFloat(51));
	                
	                /***超行程A1**/
	                System.out.println(rs.getMetaData().getColumnName(52)+":"+rs.getMetaData().getColumnTypeName(52)+"="+rs.getFloat(52));
	                /***超行程B1**/
	                System.out.println(rs.getMetaData().getColumnName(53)+":"+rs.getMetaData().getColumnTypeName(53)+"="+rs.getFloat(53));
	                /***超行程C1**/
	                System.out.println(rs.getMetaData().getColumnName(54)+":"+rs.getMetaData().getColumnTypeName(54)+"="+rs.getFloat(54));
	                
	                
	                /***开距A1**/
	                System.out.println(rs.getMetaData().getColumnName(55)+":"+rs.getMetaData().getColumnTypeName(55)+"="+rs.getFloat(55));
	                /***开距B1**/
	                System.out.println(rs.getMetaData().getColumnName(56)+":"+rs.getMetaData().getColumnTypeName(56)+"="+rs.getFloat(56));
	                /****开距C1**/
	                System.out.println(rs.getMetaData().getColumnName(57)+":"+rs.getMetaData().getColumnTypeName(57)+"="+rs.getFloat(57));
	                
	                
	                /**过冲A1*****/
	                System.out.println(rs.getMetaData().getColumnName(58)+":"+rs.getMetaData().getColumnTypeName(58)+"="+rs.getFloat(58));
	                /**过冲B1*****/
	                System.out.println(rs.getMetaData().getColumnName(59)+":"+rs.getMetaData().getColumnTypeName(59)+"="+rs.getFloat(59));
	                /**过冲C1*****/
	                System.out.println(rs.getMetaData().getColumnName(60)+":"+rs.getMetaData().getColumnTypeName(60)+"="+rs.getFloat(60));
	                
	                
	                /***反弹A1***/
	                System.out.println(rs.getMetaData().getColumnName(61)+":"+rs.getMetaData().getColumnTypeName(61)+"="+rs.getFloat(61));
	                /***反弹B1***/
	                System.out.println(rs.getMetaData().getColumnName(62)+":"+rs.getMetaData().getColumnTypeName(62)+"="+rs.getFloat(62));
	                /***反弹C1***/
	                System.out.println(rs.getMetaData().getColumnName(63)+":"+rs.getMetaData().getColumnTypeName(63)+"="+rs.getFloat(63));
	                
	                /***弹跳A1***/
	                System.out.println(rs.getMetaData().getColumnName(64)+":"+rs.getMetaData().getColumnTypeName(64)+"="+rs.getFloat(64));
	                /***弹跳B1***/
	                System.out.println(rs.getMetaData().getColumnName(65)+":"+rs.getMetaData().getColumnTypeName(65)+"="+rs.getFloat(65));
	                /***弹跳C1***/
	                System.out.println(rs.getMetaData().getColumnName(66)+":"+rs.getMetaData().getColumnTypeName(66)+"="+rs.getFloat(66));
	                
	                /*****同期1****/
	                System.out.println(rs.getMetaData().getColumnName(67)+":"+rs.getMetaData().getColumnTypeName(67)+"="+rs.getFloat(67));
	                
	                
	                /*****合闸图形,需要存储文件****/
	                System.out.println(rs.getMetaData().getColumnName(68)+":"+rs.getMetaData().getColumnTypeName(68));
	                InputStream ips=rs.getBinaryStream(68);
	                saveBytesToFile(code+"_on.jpg", ips);
	                /*****分闸图形，需要存储文件****/
	                System.out.println(rs.getMetaData().getColumnName(69)+":"+rs.getMetaData().getColumnTypeName(69));
	                ips=rs.getBinaryStream(69);
	                saveBytesToFile(code+"_off.jpg", ips);
	                /******终检特性开始****/
	                System.out.println(rs.getMetaData().getColumnName(70)+":"+rs.getMetaData().getColumnTypeName(70)+"="+rs.getTimestamp(70));
	                /**** 终检结束时间***/
	                System.out.println(rs.getMetaData().getColumnName(71)+":"+rs.getMetaData().getColumnTypeName(71)+"="+rs.getInt(71));
	                /***** 终检耐压OK ****/
	                System.out.println(rs.getMetaData().getColumnName(72)+":"+rs.getMetaData().getColumnTypeName(72)+"="+rs.getInt(72));
	                /***终检电阻OK****/
	                System.out.println(rs.getMetaData().getColumnName(73)+":"+rs.getMetaData().getColumnTypeName(73)+"="+rs.getInt(73));
	                /****终检合分OK***/
	                System.out.println(rs.getMetaData().getColumnName(74)+":"+rs.getMetaData().getColumnTypeName(74)+"="+rs.getInt(74));
	                
	                /***回路电阻A******/
	                System.out.println(rs.getMetaData().getColumnName(75)+":"+rs.getMetaData().getColumnTypeName(75)+"="+rs.getFloat(75));
	                /***回路电阻B1******/
	                System.out.println(rs.getMetaData().getColumnName(76)+":"+rs.getMetaData().getColumnTypeName(76)+"="+rs.getFloat(76));
	                /***回路电阻C*******/
	                System.out.println(rs.getMetaData().getColumnName(77)+":"+rs.getMetaData().getColumnTypeName(77)+"="+rs.getFloat(77));
	                
	                
	                
	            }
	        }
	        catch (Exception ex)
	        {
	            ex.printStackTrace(System.out);
	        }
	        finally
	        {
	            try
	            {
	                if(rs!=null)
	                rs.close();
	                if(stmt!=null)
	                stmt.close();
	                if(conn!=null)
	                conn.close();
	            }
	            catch (SQLException ex)
	            {
	                 ex.printStackTrace(System.out);
	            }
	        }
	    }
	
	    public static void main(String args[]){
	    	SQLSererImageTest test= new SQLSererImageTest();
	    	
	    	//test.getByteaFromSQL("11100432");
	    	
	    	test.getDateTimeFromSQL("11100432");
	    }
}
