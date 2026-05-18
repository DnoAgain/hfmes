package com.proiot.utils.others;

public class QuanJiaoConvert {
	public static boolean IsBjChar(char c) {
		int i = (int) c;
		return i >= 32 && i <= 126;
	}

	public static boolean IsQjChar(char c) {
		if (c == '\u3000')
			return true;

		int i = (int) c - 65248;
		if (i < 32)
			return false;
		return IsBjChar((char) i);
	}
    /***quanjiao convert to banjiao**/
	public static String ToBj(String s) {
		if (s == null || s.trim() == "")
			return s;

		StringBuilder sb = new StringBuilder(s.length());
		for (int i = 0; i < s.length(); i++) {

			if (s.charAt(i) == '\u3000')
				sb.append('\u0020');
			else if (IsQjChar(s.charAt(i)))
				sb.append((char) ((int) s.charAt(i) - 65248));
			else
				sb.append(s.charAt(i));
		}

		return sb.toString();
	}
    /**banjiao convert to quanjiao***/
	public static String BtoQ(String src) {
		char c[] = src.toCharArray();
		for (int i = 0; i < c.length; i++) {
			if (c[i] == ' ') {
				c[i] = '\u3000';
			} else if (c[i] < '\177') {
				c[i] = (char) (c[i] + 65248);
			}
		}
		return new String(c);
	}
}
