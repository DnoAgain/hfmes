package com.proiot.util.security;

import java.security.MessageDigest;

import org.apache.commons.lang3.StringUtils;

public class EncryptUtil {
	public static String encryptPassword(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");

			byte[] digestResult = md.digest(StringUtils.defaultString(password).getBytes());

			StringBuffer hexValue = new StringBuffer();

			for (int i = 0; i < digestResult.length; i++) {
				int val = ((int) digestResult[i]) & 0xff;
				hexValue.append(StringUtils.leftPad(Integer.toHexString(val), 2, '0'));
			}
			return hexValue.toString();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return password;
	}
}
