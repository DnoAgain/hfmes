package com.proiot.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ImageTest {
	private void  insertByteaByBase64()
	{
	        String driver = "org.postgresql.Driver";
	        String url = "jdbc:postgresql://" + "127.0.0.1" + ":" + "5432" + "/" + "taikai";
	        Connection conn = null;
	        PreparedStatement ps = null;
	        ResultSet st = null;
	        try
	        {
	             Class.forName(driver);
	             System.out.println("success find class");
	             conn = DriverManager.getConnection(url, "ems_dev", "admin123");
	             System.out.println("success connect"); 
	             String sql = "insert into product_breaker_characters_test(code,switchon_image) values(?,?)"; ps = conn.prepareStatement(sql);
	             //String fpath ="d:"+File.separator + "image.jpg";
	             String fpath="/Users/raohanmin/Documents/rhm/source.jpg";
	             File file = new File(fpath);
	             InputStream ips = new FileInputStream(file);
	             ps.setString(1, "abc");
	             ps.setBinaryStream(2, ips, file.length());
	             ps.executeUpdate();
	             System.out.println("insert");
	        }
	        catch (Exception ex)
	        {
	            ex.printStackTrace(System.out);
	        }
	        finally
	        {          
	           try
	           {
	                if(ps!=null)
	                ps.close();
	                if(conn!= null)
	                conn.close();
	           }
	           catch (SQLException ex)
	           {
	               ex.printStackTrace(System.out);

	            }}
	}
	
	
	private void  updateByteaByBase64(String code)
	{
	        String driver = "org.postgresql.Driver";
	        String url = "jdbc:postgresql://" + "127.0.0.1" + ":" + "5432" + "/" + "taikai";
	        Connection conn = null;
	        PreparedStatement ps = null;
	        ResultSet st = null;
	        try
	        {
	             Class.forName(driver);
	             System.out.println("success find class");
	             conn = DriverManager.getConnection(url, "ems_dev", "admin123");
	             System.out.println("success connect"); 
	             String sql = "update  product_breaker_characters_test set switchon_image=? where code=?"; ps = conn.prepareStatement(sql);
	             //String fpath ="d:"+File.separator + "image.jpg";
	             String fpath="/Users/raohanmin/Documents/rhm/source.jpg";
	             File file = new File(fpath);
	             InputStream ips = new FileInputStream(file);
	             ps.setBinaryStream(1, ips, file.length());
	             ps.setString(2, code);
	             
	             ps.executeUpdate();
	             System.out.println("insert");
	        }
	        catch (Exception ex)
	        {
	            ex.printStackTrace(System.out);
	        }
	        finally
	        {          
	           try
	           {
	                if(ps!=null)
	                ps.close();
	                if(conn!= null)
	                conn.close();
	           }
	           catch (SQLException ex)
	           {
	               ex.printStackTrace(System.out);

	            }}
	}
	
	private void getBytea()
	{  
	        Connection conn = null;
	        Statement stmt = null;
	        ResultSet rs = null;
	        try
	        {
	            String driver = "org.postgresql.Driver";
	            String url = "jdbc:postgresql://" + "127.0.0.1" + ":" + "5432" + "/" + "taikai";
	            Class.forName(driver);
	            System.out.println("find class");
	            conn = DriverManager.getConnection(url, "ems_dev", "admin123");
	            System.out.println("connected");
	            stmt = conn.createStatement();
	            String sql = "select switchon_image from product_breaker_characters_test  where code = 'abc'";
	            rs = stmt.executeQuery(sql);
	            System.out.println("sql=" + sql);
	            while (rs.next())
	            {
	                System.out.println(rs.getMetaData().getColumnTypeName(1));
	                OutputStream ops = null;
	                InputStream ips = null;
	                String fpath="/Users/raohanmin/Documents/rhm/dest.jpg";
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
	
	
	private void getBytea(String code)
	{  
	        Connection conn = null;
	        Statement stmt = null;
	        ResultSet rs = null;
	        try
	        {
	            String driver = "org.postgresql.Driver";
	            String url = "jdbc:postgresql://" + "127.0.0.1" + ":" + "5432" + "/" + "taikai";
	            Class.forName(driver);
	            System.out.println("find class");
	            conn = DriverManager.getConnection(url, "ems_dev", "admin123");
	            System.out.println("connected");
	            stmt = conn.createStatement();
	            String sql = "select switchon_image from product_breaker_characters_test  where code = '"+code+"'";
	            rs = stmt.executeQuery(sql);
	            System.out.println("sql=" + sql);
	            while (rs.next())
	            {
	            	 
	                System.out.println(rs.getMetaData().getColumnTypeName(1));
	                OutputStream ops = null;
	                InputStream ips = null;
	                String fpath="/Users/raohanmin/Documents/rhm/"+code+".jpg";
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
	
	    public static void main(String args[]){
	    	ImageTest test= new ImageTest();
	    	//test.insertByteaByBase64();
	    	//test.getBytea();
	    	
	    	test.updateByteaByBase64("16C3000");
	      //test.getBytea("16C3000");
	    }
}
