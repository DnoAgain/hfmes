package com.proiot.test;

import java.math.BigInteger;

public class BigIntegerTest {
   public static void main(String[] args){
	   BigInteger b= new BigInteger("123456789123456789123456789123456789123456789");
	   System.out.println("b bitcount="+b.bitCount());
	   System.out.println("b bileng="+b.bitLength());
   }
}
