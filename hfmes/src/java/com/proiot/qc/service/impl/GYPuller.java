package com.proiot.qc.service.impl;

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
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerCharactersTest;
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.qc.domain.ProductTestHead;

/****
 * 从国毅数据库读取测试数据，插入磨合测试，特性测试，终检测试表, 测试结果通过有＋1，也有－1，所以要绝对值转换
 ****/
@Service
public class GYPuller {

	@Autowired
	BreakerBreakinTestServiceImpl breakerBreakinTestService;
	@Autowired
	BreakerCharactersTestServiceImpl breakerCharactersTestService;
	@Autowired
	BreakerFinalTestServiceImpl breakerFinalTestService;
	@Autowired
	ProductTestHeadServiceImpl productTestHeadService;
	
	@Autowired
	private BasDictTypeServiceImpl basDictTypeService;

	
	private void saveBytesToFile(String fileName, InputStream ips) {
		if(ips==null){
			System.out.println("no image input stream  in saveBytesToFile ");
			return;
		} 
		BasDictType btype= basDictTypeService.findByCode("QC_FOLDER");
		/****数据字典定义路径 d:/qc/    ***/
		//String fpath = "/Users/raohanmin/Documents/qc/" + fileName;
		
		
		String fpath = btype.getSingleValue()+fileName;
		
		//String fpath = "d:/qc/" + fileName;
		OutputStream ops = null;
		File file = new File(fpath);
		System.out.println("saveBytesToFile output file:"+fpath);
		try {

			byte[] buffer = new byte[ips.available()];// or other value like
														// 1024
			ops = new FileOutputStream(file);
			for (int i; (i = ips.read(buffer)) > 0;) {
				ops.write(buffer, 0, i);
				ops.flush();
			}
		} catch (Exception ex) {
			ex.printStackTrace(System.out);
		} finally {
			try {
				ips.close();
				ops.close();
			} catch (IOException e) {
				e.printStackTrace(System.out);
			}
		}

	}

	private BreakerBreakinTest saveBreakinTest(ResultSet rs, String productCode, BreakerBreakinTest breakerBreakinTest)
			throws Exception {
		if (rs == null)
			return null;
		if (rs.getTimestamp(rs.findColumn("磨合结束时间")) == null)
			return null;
		if (rs.getInt(3) == 0)
			return null;
		System.out.println("saveBreakinTest productCode=" + productCode);
		if (breakerBreakinTest == null)
			System.out.println("start saveBreakintest breakerBreakinTest is null");
		/**** 磨合开始 ****/
		System.out.println(rs.getMetaData().getColumnName(1) + ":" + rs.getMetaData().getColumnTypeName(1) + "="
				+ rs.getTimestamp(1));
		// breakerBreakinTest.setStartTime(rs.getTimestamp(1));
		breakerBreakinTest.setStartTime(rs.getTimestamp(rs.findColumn("磨合开始时间")));
		/*** 磨合结束时间 ****/
		System.out.println(rs.getMetaData().getColumnName(2) + ":" + rs.getMetaData().getColumnTypeName(2) + "="
				+ rs.getTimestamp(2));
		// breakerBreakinTest.setEndTime(rs.getTimestamp(2));
		breakerBreakinTest.setEndTime(rs.getTimestamp(rs.findColumn("磨合结束时间")));
		/***** 磨合OK *******/
		System.out.println(
				rs.getMetaData().getColumnName(3) + ":" + rs.getMetaData().getColumnTypeName(3) + "=" + rs.getInt(3));
		breakerBreakinTest.setResult(Math.abs(rs.getInt(3)));
		/**** 磨合额定次数 ***/
		System.out.println(
				rs.getMetaData().getColumnName(4) + ":" + rs.getMetaData().getColumnTypeName(4) + "=" + rs.getInt(4));
		breakerBreakinTest.setCountOfRatedvoltage(rs.getInt(4));
		/*** 磨合低压次数，85%的额定电压 ****/
		System.out.println(
				rs.getMetaData().getColumnName(5) + ":" + rs.getMetaData().getColumnTypeName(5) + "=" + rs.getInt(5));
		breakerBreakinTest.setCountOfLowvoltate(rs.getInt(5));
		/*** 磨合高压次数，110%的额定电压 ****/
		System.out.println(
				rs.getMetaData().getColumnName(6) + ":" + rs.getMetaData().getColumnTypeName(6) + "=" + rs.getInt(6));
		breakerBreakinTest.setCountOfHightvoltage(rs.getInt(6));
		/*** 磨合重合次数 ***/
		System.out.println(
				rs.getMetaData().getColumnName(7) + ":" + rs.getMetaData().getColumnTypeName(7) + "=" + rs.getInt(7));
		breakerBreakinTest.setReCloseCount(rs.getInt(7));
		return breakerBreakinTest;
	}

	private BreakerCharactersTest saveCharactersTest(ResultSet rs, String productCode,
			BreakerCharactersTest breakerCharactersTest) throws Exception {
		if (rs == null)
			return null;
		if (rs.getTimestamp(9) == null)
			return null;
		if (rs.getInt(10) == 0)
			return null;
		/********if speed >0 is validate****/
		if(rs.getFloat(20)<=0 && rs.getFloat(21)<=0 && rs.getFloat(22)<=0){
			return null;
		}
		System.out.println("saveCharactersTest productCode=" + productCode);
		if (breakerCharactersTest == null)
			System.out.println("start save saveCharactersTest  breakerCharactersTest is null");
		System.out.println(rs.getMetaData().getColumnName(8) + ":" + rs.getMetaData().getColumnTypeName(8) + "="
				+ rs.getTimestamp(8));
		breakerCharactersTest.setStartTime(rs.getTimestamp(8));
		/****  特性结束时间 ***/
		System.out.println(rs.getMetaData().getColumnName(9) + ":" + rs.getMetaData().getColumnTypeName(9) + "="
				+ rs.getTimestamp(9));
		breakerCharactersTest.setEndTime(rs.getTimestamp(9));
		/*****  特性OK  ****/
		System.out.println(rs.getMetaData().getColumnName(10) + ":" + rs.getMetaData().getColumnTypeName(10) + "="
				+ rs.getInt(10));
		breakerCharactersTest.setResult(Math.abs(rs.getInt(10)));
		/******** 特性线路名称 ****/
		System.out.println(rs.getMetaData().getColumnName(11) + ":" + rs.getMetaData().getColumnTypeName(11) + "="
				+ rs.getString(11));
		breakerCharactersTest.setLineName(rs.getString(11));
		/**** 特性操作员姓名 ****/
		System.out.println(rs.getMetaData().getColumnName(12) + ":" + rs.getMetaData().getColumnTypeName(12) + "="
				+ rs.getString(12));
		breakerCharactersTest.setOperatorName(rs.getString(12));
		/***** 灭弧室编号A ****/
		System.out.println(rs.getMetaData().getColumnName(13) + ":" + rs.getMetaData().getColumnTypeName(13) + "="
				+ rs.getString(13));
		breakerCharactersTest.setNumVacuumroomA(rs.getString(13));
		/***** 灭弧室编号B ****/
		System.out.println(rs.getMetaData().getColumnName(14) + ":" + rs.getMetaData().getColumnTypeName(14) + "="
				+ rs.getString(14));
		breakerCharactersTest.setNumVacuumroomB(rs.getString(14));
		/***** 灭弧室编号C ****/
		System.out.println(rs.getMetaData().getColumnName(15) + ":" + rs.getMetaData().getColumnTypeName(15) + "="
				+ rs.getString(15));
		breakerCharactersTest.setNumVacuumroomC(rs.getString(15));

		/**** 动作电流 *****/
		System.out.println(rs.getMetaData().getColumnName(16) + ":" + rs.getMetaData().getColumnTypeName(16) + "="
				+ rs.getString(16));
		breakerCharactersTest.setActionCurrent(rs.getString(16));

		/*** 动作时间A **/
		System.out.println(rs.getMetaData().getColumnName(17) + ":" + rs.getMetaData().getColumnTypeName(17) + "="
				+ rs.getFloat(17));
		breakerCharactersTest.setActionTimeA(rs.getFloat(17));
		/*** 动作时间B **/
		System.out.println(rs.getMetaData().getColumnName(18) + ":" + rs.getMetaData().getColumnTypeName(18) + "="
				+ rs.getFloat(18));
		breakerCharactersTest.setActionTimeB(rs.getFloat(18));
		/*** 动作时间C **/
		System.out.println(rs.getMetaData().getColumnName(19) + ":" + rs.getMetaData().getColumnTypeName(18) + "="
				+ rs.getFloat(19));
		breakerCharactersTest.setActionTimeC(rs.getFloat(19));

		/*** 速度A **/
		System.out.println(rs.getMetaData().getColumnName(20) + ":" + rs.getMetaData().getColumnTypeName(20) + "="
				+ rs.getFloat(20));
		breakerCharactersTest.setSpeedA(rs.getFloat(20));
		/*** 速度B **/
		System.out.println(rs.getMetaData().getColumnName(21) + ":" + rs.getMetaData().getColumnTypeName(21) + "="
				+ rs.getFloat(21));
		breakerCharactersTest.setSpeedB(rs.getFloat(21));
		/*** 速度C **/
		System.out.println(rs.getMetaData().getColumnName(22) + ":" + rs.getMetaData().getColumnTypeName(22) + "="
				+ rs.getFloat(22));
		breakerCharactersTest.setSpeedC(rs.getFloat(22));
		/*** 行程A **/
		System.out.println(rs.getMetaData().getColumnName(23) + ":" + rs.getMetaData().getColumnTypeName(23) + "="
				+ rs.getFloat(23));
		breakerCharactersTest.setDistanceA(rs.getFloat(23));
		/*** 行程B **/
		System.out.println(rs.getMetaData().getColumnName(24) + ":" + rs.getMetaData().getColumnTypeName(24) + "="
				+ rs.getFloat(24));
		breakerCharactersTest.setDistanceB(rs.getFloat(24));
		/*** 行程C **/
		System.out.println(rs.getMetaData().getColumnName(25) + ":" + rs.getMetaData().getColumnTypeName(25) + "="
				+ rs.getFloat(24));
		breakerCharactersTest.setDistanceC(rs.getFloat(24));

		/*** 超行程A **/
		System.out.println(rs.getMetaData().getColumnName(26) + ":" + rs.getMetaData().getColumnTypeName(26) + "="
				+ rs.getFloat(26));
		breakerCharactersTest.setSuperDistanceA(rs.getFloat(26));
		/*** 超行程B **/
		System.out.println(rs.getMetaData().getColumnName(27) + ":" + rs.getMetaData().getColumnTypeName(27) + "="
				+ rs.getFloat(27));
		breakerCharactersTest.setSuperDistanceB(rs.getFloat(27));
		/*** 超行程C **/
		System.out.println(rs.getMetaData().getColumnName(28) + ":" + rs.getMetaData().getColumnTypeName(28) + "="
				+ rs.getFloat(28));
		breakerCharactersTest.setSuperDistanceC(rs.getFloat(28));

		/*** 开距A **/
		System.out.println(rs.getMetaData().getColumnName(29) + ":" + rs.getMetaData().getColumnTypeName(29) + "="
				+ rs.getFloat(29));
		breakerCharactersTest.setClearanceA(rs.getFloat(29));
		/*** 开距B **/
		System.out.println(rs.getMetaData().getColumnName(30) + ":" + rs.getMetaData().getColumnTypeName(30) + "="
				+ rs.getFloat(30));
		breakerCharactersTest.setClearanceB(rs.getFloat(30));
		/**** 开距C **/
		System.out.println(rs.getMetaData().getColumnName(31) + ":" + rs.getMetaData().getColumnTypeName(31) + "="
				+ rs.getFloat(31));
		breakerCharactersTest.setClearanceC(rs.getFloat(31));

		/** 过冲A *****/
		System.out.println(rs.getMetaData().getColumnName(32) + ":" + rs.getMetaData().getColumnTypeName(32) + "="
				+ rs.getFloat(32));
		breakerCharactersTest.setOvershootA(rs.getFloat(32));
		/** 过冲B *****/
		System.out.println(rs.getMetaData().getColumnName(33) + ":" + rs.getMetaData().getColumnTypeName(33) + "="
				+ rs.getFloat(33));
		breakerCharactersTest.setOvershootB(rs.getFloat(33));
		/** 过冲C *****/
		System.out.println(rs.getMetaData().getColumnName(34) + ":" + rs.getMetaData().getColumnTypeName(34) + "="
				+ rs.getFloat(34));
		breakerCharactersTest.setOvershootC(rs.getFloat(34));

		/*** 反弹A,合闸无 **/
		System.out.println(rs.getMetaData().getColumnName(35) + ":" + rs.getMetaData().getColumnTypeName(35) + "="
				+ rs.getFloat(35));
		breakerCharactersTest.setRicochetA(rs.getFloat(35));
		/*** 反弹B ***/
		System.out.println(rs.getMetaData().getColumnName(36) + ":" + rs.getMetaData().getColumnTypeName(36) + "="
				+ rs.getFloat(36));
		breakerCharactersTest.setRicochetB(rs.getFloat(36));
		/*** 反弹C ***/
		System.out.println(rs.getMetaData().getColumnName(37) + ":" + rs.getMetaData().getColumnTypeName(37) + "="
				+ rs.getFloat(37));
		breakerCharactersTest.setRicochetC(rs.getFloat(37));

		/*** 弹跳A ***/
		System.out.println(rs.getMetaData().getColumnName(38) + ":" + rs.getMetaData().getColumnTypeName(38) + "="
				+ rs.getFloat(38));
		breakerCharactersTest.setBoundA(rs.getFloat(38));
		/*** 弹跳B ***/
		System.out.println(rs.getMetaData().getColumnName(39) + ":" + rs.getMetaData().getColumnTypeName(39) + "="
				+ rs.getFloat(39));
		breakerCharactersTest.setBoundB(rs.getFloat(39));
		/*** 弹跳C ***/
		System.out.println(rs.getMetaData().getColumnName(40) + ":" + rs.getMetaData().getColumnTypeName(40) + "="
				+ rs.getFloat(40));
		breakerCharactersTest.setBoundC(rs.getFloat(40));

		/***** 同期 ****/
		System.out.println(rs.getMetaData().getColumnName(41) + ":" + rs.getMetaData().getColumnTypeName(41) + "="
				+ rs.getFloat(41));
		breakerCharactersTest.setCorrespondingPeriod(rs.getFloat(41));

		/**** 动作电流1 *****/
		System.out.println(rs.getMetaData().getColumnName(42) + ":" + rs.getMetaData().getColumnTypeName(42) + "="
				+ rs.getString(42));
		breakerCharactersTest.setActionCurrent1(rs.getString(42));

		/*** 动作时间A1 **/
		System.out.println(rs.getMetaData().getColumnName(43) + ":" + rs.getMetaData().getColumnTypeName(43) + "="
				+ rs.getFloat(43));
		breakerCharactersTest.setActionTimeA1(rs.getFloat(43));
		/*** 动作时间B1 **/
		System.out.println(rs.getMetaData().getColumnName(44) + ":" + rs.getMetaData().getColumnTypeName(44) + "="
				+ rs.getFloat(44));
		breakerCharactersTest.setActionTimeB1(rs.getFloat(44));
		/*** 动作时间C1 **/
		System.out.println(rs.getMetaData().getColumnName(45) + ":" + rs.getMetaData().getColumnTypeName(45) + "="
				+ rs.getFloat(45));
		breakerCharactersTest.setActionTimeC1(rs.getFloat(45));

		/*** 速度A1 **/
		System.out.println(rs.getMetaData().getColumnName(46) + ":" + rs.getMetaData().getColumnTypeName(46) + "="
				+ rs.getFloat(46));
		breakerCharactersTest.setSpeedA1(rs.getFloat(46));
		/*** 速度B1 **/
		System.out.println(rs.getMetaData().getColumnName(47) + ":" + rs.getMetaData().getColumnTypeName(47) + "="
				+ rs.getFloat(47));
		breakerCharactersTest.setSpeedB1(rs.getFloat(47));

		/*** 速度C1 **/
		System.out.println(rs.getMetaData().getColumnName(48) + ":" + rs.getMetaData().getColumnTypeName(48) + "="
				+ rs.getFloat(48));
		breakerCharactersTest.setSpeedC1(rs.getFloat(48));

		/*** 行程A1 **/
		System.out.println(rs.getMetaData().getColumnName(49) + ":" + rs.getMetaData().getColumnTypeName(49) + "="
				+ rs.getFloat(49));
		breakerCharactersTest.setDistanceA1(rs.getFloat(49));
		/*** 行程B1 **/
		System.out.println(rs.getMetaData().getColumnName(50) + ":" + rs.getMetaData().getColumnTypeName(50) + "="
				+ rs.getFloat(50));
		breakerCharactersTest.setDistanceB1(rs.getFloat(50));
		/*** 行程C1 **/
		System.out.println(rs.getMetaData().getColumnName(51) + ":" + rs.getMetaData().getColumnTypeName(51) + "="
				+ rs.getFloat(51));
		breakerCharactersTest.setDistanceC1(rs.getFloat(51));

		/*** 超行程A1 **/
		System.out.println(rs.getMetaData().getColumnName(52) + ":" + rs.getMetaData().getColumnTypeName(52) + "="
				+ rs.getFloat(52));
		breakerCharactersTest.setSuperDistanceA1(rs.getFloat(52));
		/*** 超行程B1 **/
		System.out.println(rs.getMetaData().getColumnName(53) + ":" + rs.getMetaData().getColumnTypeName(53) + "="
				+ rs.getFloat(53));
		breakerCharactersTest.setSuperDistanceB1(rs.getFloat(53));
		/*** 超行程C1 **/
		System.out.println(rs.getMetaData().getColumnName(54) + ":" + rs.getMetaData().getColumnTypeName(54) + "="
				+ rs.getFloat(54));
		breakerCharactersTest.setSuperDistanceC1(rs.getFloat(54));

		/*** 开距A1 **/
		System.out.println(rs.getMetaData().getColumnName(55) + ":" + rs.getMetaData().getColumnTypeName(55) + "="
				+ rs.getFloat(55));
		breakerCharactersTest.setClearanceA1(rs.getFloat(55));
		/*** 开距B1 **/
		System.out.println(rs.getMetaData().getColumnName(56) + ":" + rs.getMetaData().getColumnTypeName(56) + "="
				+ rs.getFloat(56));
		breakerCharactersTest.setClearanceB1(rs.getFloat(56));
		/**** 开距C1 **/
		System.out.println(rs.getMetaData().getColumnName(57) + ":" + rs.getMetaData().getColumnTypeName(57) + "="
				+ rs.getFloat(57));
		breakerCharactersTest.setClearanceC1(rs.getFloat(57));

		/** 过冲A1 *****/
		System.out.println(rs.getMetaData().getColumnName(58) + ":" + rs.getMetaData().getColumnTypeName(58) + "="
				+ rs.getFloat(58));
		breakerCharactersTest.setOvershootA1(rs.getFloat(58));
		/** 过冲B1 *****/
		System.out.println(rs.getMetaData().getColumnName(59) + ":" + rs.getMetaData().getColumnTypeName(59) + "="
				+ rs.getFloat(59));
		breakerCharactersTest.setOvershootB1(rs.getFloat(59));
		/** 过冲C1 *****/
		System.out.println(rs.getMetaData().getColumnName(60) + ":" + rs.getMetaData().getColumnTypeName(60) + "="
				+ rs.getFloat(60));
		breakerCharactersTest.setOvershootC1(rs.getFloat(60));

		/*** 反弹A1 ***/
		System.out.println(rs.getMetaData().getColumnName(61) + ":" + rs.getMetaData().getColumnTypeName(61) + "="
				+ rs.getFloat(61));
		breakerCharactersTest.setRicochetA1(rs.getFloat(61));
		/*** 反弹B1 ***/
		System.out.println(rs.getMetaData().getColumnName(62) + ":" + rs.getMetaData().getColumnTypeName(62) + "="
				+ rs.getFloat(62));
		breakerCharactersTest.setRicochetB1(rs.getFloat(62));
		/*** 反弹C1 ***/
		System.out.println(rs.getMetaData().getColumnName(63) + ":" + rs.getMetaData().getColumnTypeName(63) + "="
				+ rs.getFloat(63));
		breakerCharactersTest.setRicochetC1(rs.getFloat(63));

		/*** 弹跳A1 ***/
		System.out.println(rs.getMetaData().getColumnName(64) + ":" + rs.getMetaData().getColumnTypeName(64) + "="
				+ rs.getFloat(64));
		breakerCharactersTest.setBoundA1(rs.getFloat(64));
		/*** 弹跳B1 ***/
		System.out.println(rs.getMetaData().getColumnName(65) + ":" + rs.getMetaData().getColumnTypeName(65) + "="
				+ rs.getFloat(65));
		breakerCharactersTest.setBoundB1(rs.getFloat(65));
		/*** 弹跳C1 ***/
		System.out.println(rs.getMetaData().getColumnName(66) + ":" + rs.getMetaData().getColumnTypeName(66) + "="
				+ rs.getFloat(66));
		breakerCharactersTest.setBoundC1(rs.getFloat(66));

		/***** 同期1 ****/
		System.out.println(rs.getMetaData().getColumnName(67) + ":" + rs.getMetaData().getColumnTypeName(67) + "="
				+ rs.getFloat(67));
		breakerCharactersTest.setCorrespondingPeriod1(rs.getFloat(67));

		/***** 合闸图形,需要存储文件 ****/
		System.out.println(rs.getMetaData().getColumnName(68) + ":" + rs.getMetaData().getColumnTypeName(68));
		InputStream ips = rs.getBinaryStream(68);
		saveBytesToFile(productCode + "_on.jpg", ips);
		/***** 分闸图形，需要存储文件 ****/
		System.out.println(rs.getMetaData().getColumnName(69) + ":" + rs.getMetaData().getColumnTypeName(69));
		ips = rs.getBinaryStream(69);
		saveBytesToFile(productCode + "_off.jpg", ips);

		return breakerCharactersTest;
	}

	private BreakerFinalTest saveFinalTest(ResultSet rs, String productCode, BreakerFinalTest breakerFinalTest)
			throws Exception {
		if (rs == null)
			return null;
		if (rs.getTimestamp(71) == null)
			return null;
		if (rs.getInt(72) == 0 || rs.getInt(73) == 0 || rs.getInt(74) == 0 || rs.getInt(78) == 0)
			return null;
		System.out.println(rs.getMetaData().getColumnName(70) + ":" + rs.getMetaData().getColumnTypeName(70) + "="
				+ rs.getTimestamp(70));
		System.out.println("saveFinalTest productCode=" + productCode);
		if (breakerFinalTest == null)
			System.out.println(" start save breakerFinalTest  is null ");
		breakerFinalTest.setStartTime(rs.getTimestamp(70));

		/****  终检结束时间 ***/
		System.out.println(rs.getMetaData().getColumnName(71) + ":" + rs.getMetaData().getColumnTypeName(71) + "="
				+ rs.getTimestamp(71));
		breakerFinalTest.setEndTime(rs.getTimestamp(71));
		/*****  终检耐压OK  ****/
		System.out.println(rs.getMetaData().getColumnName(72) + ":" + rs.getMetaData().getColumnTypeName(72) + "="
				+ rs.getInt(72));
		breakerFinalTest.setWithstandVoltageResult(Math.abs(rs.getInt(72)));
		/*** 终检电阻OK ****/
		System.out.println(rs.getMetaData().getColumnName(73) + ":" + rs.getMetaData().getColumnTypeName(73) + "="
				+ rs.getInt(73));
		breakerFinalTest.setResistanceResult(Math.abs(rs.getInt(73)));
		/**** 终检合分OK ***/
		System.out.println(rs.getMetaData().getColumnName(74) + ":" + rs.getMetaData().getColumnTypeName(74) + "="
				+ rs.getInt(74));
		breakerFinalTest.setSwitchonoffResult(Math.abs(rs.getInt(74)));

		/*** 回路电阻A ******/
		System.out.println(rs.getMetaData().getColumnName(75) + ":" + rs.getMetaData().getColumnTypeName(75) + "="
				+ rs.getFloat(75));
		breakerFinalTest.setResistanceA(rs.getFloat(75));
		/*** 回路电阻B1 ******/
		System.out.println(rs.getMetaData().getColumnName(76) + ":" + rs.getMetaData().getColumnTypeName(76) + "="
				+ rs.getFloat(76));
		breakerFinalTest.setResistanceB(rs.getFloat(76));
		/*** 回路电阻C *******/
		System.out.println(rs.getMetaData().getColumnName(77) + ":" + rs.getMetaData().getColumnTypeName(77) + "="
				+ rs.getFloat(77));
		breakerFinalTest.setResistanceC(rs.getFloat(77));

		/**** 终检检线OK ***/
		System.out.println(rs.getMetaData().getColumnName(78) + ":" + rs.getMetaData().getColumnTypeName(78) + "="
				+ rs.getInt(78));
		//breakerFinalTest.setLineResult(rs.getInt(78));
		breakerFinalTest.setLineResult(Math.abs(rs.getInt(78)));
		return breakerFinalTest;
	}
	
	/****get test by sericalCode*****/
public String getTestResultByCode(String serialCode) {
		
		System.out.println("ready  to get result from gy");
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String productCode = "";
		/***** 表示需要更新到 SQL Server ****/

		ArrayList<BreakerBreakinTest> breakinTestList = new ArrayList<BreakerBreakinTest>();
		ArrayList<BreakerCharactersTest> charTestList = new ArrayList<BreakerCharactersTest>();
		ArrayList<BreakerFinalTest> finalTestList = new ArrayList<BreakerFinalTest>();
		ArrayList<String> productCodeList = new ArrayList<String>();
		ArrayList<Boolean> readbreakerinList = new ArrayList<Boolean>();
		ArrayList<Boolean> readcharacterstestList = new ArrayList<Boolean>();
		ArrayList<Boolean> readfinaltestList = new ArrayList<Boolean>();
		boolean readbreakerin = false;
		boolean readcharacterstest = false;
		boolean readfinaltest = false;
		BreakerBreakinTest breakerBreakinTest = null;

		BreakerCharactersTest breakerCharactersTest = null;

		BreakerFinalTest breakerFinalTest = null;

		try {
			String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
			String url = "jdbc:sqlserver://192.168.10.215:1433;databaseName=GY-MIS";
			Class.forName(driver);
			conn = DriverManager.getConnection(url, "sa", "123");
			System.out.println("connected");
			/*** update product qc record to new ****/
			updateToNotRead(conn,serialCode);
			/*****temp test ****/
			stmt = conn.createStatement();
			String sql = "select 磨合开始时间,磨合结束时间,磨合OK, 磨合额定次数,磨合低压次数,磨合高压次数,磨合重合次数," + "特性开始时间,特性结束时间,特性OK,线路名称,操作员姓名,"
					+ "真空灭弧室编号A,真空灭弧室编号B,真空灭弧室编号C," + "动作电流,动作时间A,动作时间B,动作时间C," + "速度A,速度B,速度C," + "行程A,行程B,行程C,"
					+ "超行程A,超行程B,超行程C," + "开距A,开距B,开距C," + "过冲A,过冲B,过冲C," + "反弹A,反弹B,反弹C," + "弹跳A,弹跳B,弹跳C," + "同期,"
					+ "动作电流1,动作时间A1,动作时间B1,动作时间C1," + "速度A1,速度B1,速度C1," + "行程A1,行程B1,行程C1," + "超行程A1,超行程B1,超行程C1,"
					+ "开距A1,开距B1,开距C1," + "过冲A1,过冲B1,过冲C1," + "反弹A1,反弹B1,反弹C1," + "弹跳A1,弹跳B1,弹跳C1," + "同期1,"
					+ "合闸图形,分闸图形," + "终检开始时间,终检结束时间," + "终检耐压OK,终检电阻OK,终检合分OK," + "回路电阻A,回路电阻B,回路电阻C ,终检检线OK ,"
					+ "readbreakin, readcharactertest, readfinaltest,产品编号"
                    + "  from testrecord  where [产品编号]='"+serialCode+"' " ;
			/**** 回写标志1 磨合， 回写标志2 耐压 回写标志3 机械特性 回写标志4 终检 *****/
			rs = stmt.executeQuery(sql);
			System.out.println("sql=" + sql);
			while (rs.next()) {
				readbreakerin = false;
				readcharacterstest = false;
				readfinaltest = false;
				productCode = rs.getString(82).trim();
				breakerBreakinTest = new BreakerBreakinTest();

				breakerCharactersTest = new BreakerCharactersTest();

				breakerFinalTest = new BreakerFinalTest();
				System.out.println("to read productCode=" + productCode);
				productCodeList.add(productCode);
				if (rs.getBoolean(79) == false) { /****readbreakin 未读过****/
					breakerBreakinTest = saveBreakinTest(rs, productCode, breakerBreakinTest);
					if (breakerBreakinTest != null) {
						readbreakerin = true;
						breakerBreakinTest.setCode(productCode);
						breakinTestList.add(breakerBreakinTest);
					}
				} else {
					readbreakerin = true;/***
											 * 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读，
											 * 否则造成下次再读
											 ****/
				}
				if (rs.getBoolean(80) == false) { /****readcharactertest****/
					breakerCharactersTest = saveCharactersTest(rs, productCode, breakerCharactersTest);
					if (breakerCharactersTest != null) {
						readcharacterstest = true;
						breakerCharactersTest.setCode(productCode);
						charTestList.add(breakerCharactersTest);
					}
				} else {
					readcharacterstest = true;/**** 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读
												 * ，否则造成下次再读
												 ****/
					/*******temp test 8/11****/
					//breakerCharactersTest = saveCharactersTest(rs, productCode, breakerCharactersTest);
					//return "temp test";
					
												 
				}
				if (rs.getBoolean(81) == false) { /********readfinaltest******/
					breakerFinalTest = saveFinalTest(rs, productCode, breakerFinalTest);
					if (breakerFinalTest != null) {
						readfinaltest = true;
						breakerFinalTest.setCode(productCode);
						finalTestList.add(breakerFinalTest);
					}
				} else {
					readfinaltest = true;/***
											 * 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读，
											 * 否则造成下次再读
											 ****/
				}
				readbreakerinList.add(new Boolean(readbreakerin));
				readcharacterstestList.add(new Boolean(readcharacterstest));
				readfinaltestList.add(new Boolean(readfinaltest));
			}
			updateSQLRead(conn, productCodeList, readbreakerinList, readcharacterstestList, readfinaltestList);
			/****修改AC/DC 问题***/
			
		} catch (Exception ex) {
			// ex.printStackTrace(System.out);
			ex.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (conn != null) {

				}
				conn.close();
			} catch (SQLException ex) {
				// ex.printStackTrace(System.out);
				ex.printStackTrace();
			}
		}
        deleteQCRecords(serialCode);
		saveTestToMES(breakinTestList, charTestList, finalTestList);
		return "read SQL GY OK";

	}
    private void updateToNotRead(Connection conn, String sericalCode) throws SQLException {
       Statement st=conn.createStatement();
       st.execute("update testrecord set   readcharactertest=0 ,readbreakin=0, readfinaltest=0  where [产品编号]='"+sericalCode+"' ");	   
     }
    private void deleteQCRecords(String serialCode){
    	 breakerBreakinTestService.deleteBySerialCode(serialCode);
    	 breakerCharactersTestService.deleteBySerialCode(serialCode);
    	 breakerFinalTestService.deleteBySerialCode(serialCode);
    	 productTestHeadService.deleteBySerialCode(serialCode);
    }

   /**** get qc data from guoyi qc where not read ****/
	public String getTestResultFromSQL() {
		
		System.out.println("ready  to get result from gy");
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String productCode = "";
		/***** 表示需要更新到 SQL Server ****/

		ArrayList<BreakerBreakinTest> breakinTestList = new ArrayList<BreakerBreakinTest>();
		ArrayList<BreakerCharactersTest> charTestList = new ArrayList<BreakerCharactersTest>();
		ArrayList<BreakerFinalTest> finalTestList = new ArrayList<BreakerFinalTest>();
		ArrayList<String> productCodeList = new ArrayList<String>();
		ArrayList<Boolean> readbreakerinList = new ArrayList<Boolean>();
		ArrayList<Boolean> readcharacterstestList = new ArrayList<Boolean>();
		ArrayList<Boolean> readfinaltestList = new ArrayList<Boolean>();
		boolean readbreakerin = false;
		boolean readcharacterstest = false;
		boolean readfinaltest = false;
		BreakerBreakinTest breakerBreakinTest = null;

		BreakerCharactersTest breakerCharactersTest = null;

		BreakerFinalTest breakerFinalTest = null;

		try {
			String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
			String url = "jdbc:sqlserver://192.168.10.215:1433;databaseName=GY-MIS";
			Class.forName(driver);
			conn = DriverManager.getConnection(url, "sa", "123");
			System.out.println("connected");
			/*****temp test ****/
			//this.updateTocharactertestNew(conn);
			stmt = conn.createStatement();
			String sql = "select 磨合开始时间,磨合结束时间,磨合OK, 磨合额定次数,磨合低压次数,磨合高压次数,磨合重合次数," + "特性开始时间,特性结束时间,特性OK,线路名称,操作员姓名,"
					+ "真空灭弧室编号A,真空灭弧室编号B,真空灭弧室编号C," + "动作电流,动作时间A,动作时间B,动作时间C," + "速度A,速度B,速度C," + "行程A,行程B,行程C,"
					+ "超行程A,超行程B,超行程C," + "开距A,开距B,开距C," + "过冲A,过冲B,过冲C," + "反弹A,反弹B,反弹C," + "弹跳A,弹跳B,弹跳C," + "同期,"
					+ "动作电流1,动作时间A1,动作时间B1,动作时间C1," + "速度A1,速度B1,速度C1," + "行程A1,行程B1,行程C1," + "超行程A1,超行程B1,超行程C1,"
					+ "开距A1,开距B1,开距C1," + "过冲A1,过冲B1,过冲C1," + "反弹A1,反弹B1,反弹C1," + "弹跳A1,弹跳B1,弹跳C1," + "同期1,"
					+ "合闸图形,分闸图形," + "终检开始时间,终检结束时间," + "终检耐压OK,终检电阻OK,终检合分OK," + "回路电阻A,回路电阻B,回路电阻C ,终检检线OK ,"
					+ "readbreakin, readcharactertest, readfinaltest,产品编号"
					//+ "  from testrecord ";
                    //+ "  from testrecord  where [产品编号]='16C4591' " ;
					+ " from testrecord  where readbreakin <1 or  readcharactertest<1 or  readfinaltest<1";
			/**** 回写标志1 磨合， 回写标志2 耐压 回写标志3 机械特性 回写标志4 终检 *****/
			rs = stmt.executeQuery(sql);
			System.out.println("sql=" + sql);
			while (rs.next()) {
				readbreakerin = false;
				readcharacterstest = false;
				readfinaltest = false;
				productCode = rs.getString(82).trim();
				breakerBreakinTest = new BreakerBreakinTest();

				breakerCharactersTest = new BreakerCharactersTest();

				breakerFinalTest = new BreakerFinalTest();
				System.out.println("to read productCode=" + productCode);
				productCodeList.add(productCode);
				if (rs.getBoolean(79) == false) { /****readbreakin 未读过****/
					breakerBreakinTest = saveBreakinTest(rs, productCode, breakerBreakinTest);
					if (breakerBreakinTest != null) {
						readbreakerin = true;
						breakerBreakinTest.setCode(productCode);
						breakinTestList.add(breakerBreakinTest);
					}
				} else {
					readbreakerin = true;/***
											 * 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读，
											 * 否则造成下次再读
											 ****/
				}
				if (rs.getBoolean(80) == false) { /****readcharactertest****/
					breakerCharactersTest = saveCharactersTest(rs, productCode, breakerCharactersTest);
					if (breakerCharactersTest != null) {
						readcharacterstest = true;
						breakerCharactersTest.setCode(productCode);
						charTestList.add(breakerCharactersTest);
					}
				} else {
					readcharacterstest = true;/**** 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读
												 * ，否则造成下次再读
												 ****/
					/*******temp test 8/11****/
					//breakerCharactersTest = saveCharactersTest(rs, productCode, breakerCharactersTest);
					//return "temp test";
					
												 
				}
				if (rs.getBoolean(81) == false) { /********readfinaltest******/
					breakerFinalTest = saveFinalTest(rs, productCode, breakerFinalTest);
					if (breakerFinalTest != null) {
						readfinaltest = true;
						breakerFinalTest.setCode(productCode);
						finalTestList.add(breakerFinalTest);
					}
				} else {
					readfinaltest = true;/***
											 * 上次已经读过，这次因为别的项目未读，所以该想还要保留原来的已读，
											 * 否则造成下次再读
											 ****/
				}
				readbreakerinList.add(new Boolean(readbreakerin));
				readcharacterstestList.add(new Boolean(readcharacterstest));
				readfinaltestList.add(new Boolean(readfinaltest));
			}
			updateSQLRead(conn, productCodeList, readbreakerinList, readcharacterstestList, readfinaltestList);
			/****修改AC/DC 问题***/
			
		} catch (Exception ex) {
			// ex.printStackTrace(System.out);
			ex.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (conn != null) {

				}
				conn.close();
			} catch (SQLException ex) {
				// ex.printStackTrace(System.out);
				ex.printStackTrace();
			}
		}

		saveTestToMES(breakinTestList, charTestList, finalTestList);
		return "read SQL GY OK";

	}

	private void updateTestParaACDC(Connection conn) throws SQLException {
	    Statement st=conn.createStatement();
	    st.execute("update testPara set FZVol='DC220'  where FZVol='AC/DC220' ");
	    st.execute("update testPara set HZVol='DC220' where HZVol='AC/DC220' ");
	    st.execute("update testPara set CnVol='DC220' where CnVol='AC/DC220'");
}

	private void updateSQLRead(Connection conn, ArrayList<String> productCodeList, ArrayList<Boolean> readbreakerinList,
			ArrayList<Boolean> readcharacterstestList, ArrayList<Boolean> readfinaltestList) throws Exception {

		PreparedStatement ps = conn.prepareStatement(
				"update testrecord set readbreakin=?,readcharactertest=?,readfinaltest=? where [产品编号]=?");
		int i = 0;
		for (String productCode : productCodeList) {
			System.out.println("updateSQLRead:" + i + ",readbreakerinList.get(i)=" + readbreakerinList.get(i)
					+ ",readcharacterstestList.get(i)=" + readcharacterstestList.get(i) + ",readfinaltestList.get(i)="
					+ readfinaltestList.get(i) + ",productCode=" + productCode);
			ps.setBoolean(1, readbreakerinList.get(i));
			ps.setBoolean(2, readcharacterstestList.get(i));
			ps.setBoolean(3, readfinaltestList.get(i));
			ps.setString(4, productCode);
			ps.addBatch();
			i++;
		}
		ps.executeBatch();
		ps.close();

	}

	private void saveTestToMES(ArrayList<BreakerBreakinTest> breakinTestList,
			ArrayList<BreakerCharactersTest> charTestList, ArrayList<BreakerFinalTest> finalTestList) {

		for (BreakerBreakinTest breakerBreakinTest : breakinTestList) {
			System.out.println("insert into breaker in in ps productCode=");
			breakerBreakinTestService.addBreakerBreakinTest(breakerBreakinTest);
			ProductTestHead productTestHead = new ProductTestHead();
			productTestHead.setCode(breakerBreakinTest.getCode());
			productTestHead.setResult(breakerBreakinTest.getResult());
			productTestHead.setStartTime(breakerBreakinTest.getStartTime());
			productTestHead.setEndTime(breakerBreakinTest.getEndTime());
			productTestHead.setRecordId(breakerBreakinTest.getId());
			productTestHeadService.addProductTestHead(productTestHead);
		}
		for (BreakerCharactersTest breakerCharactersTest : charTestList) {
			System.out.println("insert into chartest in ps="  );
			
			breakerCharactersTestService.addBreakerCharactersTest(breakerCharactersTest);
			ProductTestHead productTestHead = new ProductTestHead();
			productTestHead.setCode(breakerCharactersTest.getCode());
			productTestHead.setResult(breakerCharactersTest.getResult());
			productTestHead.setStartTime(breakerCharactersTest.getStartTime());
			productTestHead.setStartTime(breakerCharactersTest.getEndTime());
			productTestHead.setRecordId(breakerCharactersTest.getId());
			productTestHeadService.addProductTestHead(productTestHead);
		}
		for (BreakerFinalTest breakerFinalTest : finalTestList) {
			System.out.println("insert into final test in ps =");
			
			breakerFinalTestService.addBreakerFinalTest(breakerFinalTest);
			ProductTestHead productTestHead = new ProductTestHead();
			productTestHead.setCode(breakerFinalTest.getCode());
			if (breakerFinalTest.getLineResult() > 0 && breakerFinalTest.getResistanceResult() > 0
					&& breakerFinalTest.getSwitchonoffResult() > 0
					&& breakerFinalTest.getWithstandVoltageResult() > 0) {
				productTestHead.setResult(1);
			} else {
				productTestHead.setResult(0);
			}
			productTestHead.setStartTime(breakerFinalTest.getStartTime());
			productTestHead.setEndTime(breakerFinalTest.getEndTime());
			productTestHead.setRecordId(breakerFinalTest.getId());
			productTestHeadService.addProductTestHead(productTestHead);
		}

	}
	
	
	public void saveTestToMESTest() {
		BreakerBreakinTest btest = new BreakerBreakinTest();
		btest.setCode("F0010");
		btest.setResult(1);
		btest.setStartTime(new Date());
		btest.setEndTime(new Date());
		btest.setCountOfLowvoltate(10);
		btest.setCountOfHightvoltage(20);
		btest.setReCloseCount(15);
		breakerBreakinTestService.addBreakerBreakinTest(btest);
		
		
		
	}
	
	private void updateTocharactertestNew(Connection conn) throws SQLException {
	    Statement st=conn.createStatement();
	    st.execute("update testrecord set   readcharactertest=0 ,readbreakin=0, readfinaltest=0  where [产品编号]='16C4621' ");
	    
	    //readbreakin <1 or  readcharactertest<1 or  readfinaltest<1
	   
}
	
    /******not used ***/
	public static void main(String args[]) {
		GYPuller test = new GYPuller();

		// test.getByteaFromSQL("11100432");

		// test.getDateTimeFromSQL("11100432");
		test.getTestResultFromSQL();
	}
}
