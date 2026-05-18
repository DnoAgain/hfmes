package com.proiot.utils.others;

import java.text.SimpleDateFormat;
import java.util.Date;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class StringTool {
	public static String formateDate(Date date) {
		if(date==null)return  "";
		String dateStr = "";
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		dateStr = formatter.format(date);
		return dateStr;
	}
	
	/** 首字母变成大写 */
	public static String captureName(String name) {
		char[] cs = name.toCharArray();
		if (cs[0] > 96)
			cs[0] -= 32;
		return String.valueOf(cs);
	}
	/**首字母变成小写*/
	 public static  String lowcaseFirstLetter(String name) {	
		        char[] cs=name.toCharArray();
		        if(cs[0]<90)cs[0]+=32;
		        return String.valueOf(cs);
	 }
     public static String trimChineseSpace(String src){
    	 char chars[]= src.toCharArray();
    	 String s="";
    	 for(int i=0;i<chars.length;i++){
    		 if((int)(chars[i])==12288)continue;
    		 if((int)(chars[i])==0)continue;
    		 s=s+chars[i];
    	 }
    	 return s;
     }
	public static String getPinYin(String src) {
		String s = "";
		char[] t1 = null;
		t1 = src.toCharArray();
		String[] t2 = new String[t1.length];
		HanyuPinyinOutputFormat t3 = new HanyuPinyinOutputFormat();
		t3.setCaseType(HanyuPinyinCaseType.LOWERCASE);
		t3.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
		t3.setVCharType(HanyuPinyinVCharType.WITH_V);
		String t4 = "";
		int t0 = t1.length;
		try {
			for (int i = 0; i < t0; i++) {
				// 判断是否为汉字字符
				if (java.lang.Character.toString(t1[i]).matches(
						"[\\u4E00-\\u9FA5]+")) {
					t2 = PinyinHelper.toHanyuPinyinStringArray(t1[i], t3);
					t4 += StringTool.captureName(t2[0]);
				} else
					t4 += java.lang.Character.toString(t1[i]);
			}
			// System.out.println(t4);
			return t4.trim();
		} catch (BadHanyuPinyinOutputFormatCombination e1) {
			e1.printStackTrace();
		}
		return t4;

	}
	/**获取汉字首个字符*/
	public static String getFirstSpell(String chinese){
        StringBuffer pybf = new StringBuffer();
        char[] arr = chinese.toCharArray();
        HanyuPinyinOutputFormat defaultFormat = new HanyuPinyinOutputFormat();
        defaultFormat.setCaseType(HanyuPinyinCaseType.LOWERCASE);
        defaultFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        defaultFormat.setVCharType(HanyuPinyinVCharType.WITH_V);
         
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>128){
                try {
                    String[] temp = PinyinHelper.toHanyuPinyinStringArray(arr[i],defaultFormat);
                    if(temp!=null){
                        pybf.append(temp[0].charAt(0));
                    }else{
                        pybf.append(arr[i]);
                    }
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        }
        return pybf.toString().replaceAll("\\W", "").trim();
    }
	
	public static void main(String args[]){
		String s= "中国福建省龙岩市";
		System.out.println(StringTool.getPinYin(s));		
	}
}
