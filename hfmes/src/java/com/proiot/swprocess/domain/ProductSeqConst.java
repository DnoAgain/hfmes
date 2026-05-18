package com.proiot.swprocess.domain;

public class ProductSeqConst {
	/*public static final String dqsSeqs[] = { "S001", "S102", "S103", "S104", "S105", "S106", "S107", "S308", "S309",
			"S310", "S311", "S312", "S313" };
			*/
	/** clark ,change dqs 103 and 104 sequence **/
	/*public static final String dqsSeqs[] = { "S001", "S102", "S104", "S103", "S105", "S106", "S107", "S308", "S309",
			"S310", "S311", "S312", "S313" };*/
	/**DQS disenbale S308,S309 **/
	public static final String dqsSeqs[] = { "S001", "S102", "S104", "S103", "S105", "S106", "S107",
			"S310", "S311", "S312", "S313" };
	/*static final String dqcOneAirBagSeqs[] = { "S001", "S202", "S203", "S205", "S206", "S208", "S209", "308", "S309",
			"S311", "S312", "S313" };
			*/
	static final String dqcOneAirBagSeqs[] = { "S001", "S203", "S202", "S205", "S206", "S208", "S209", "308", "S309",
			"S311", "S312", "S313" };
	
	/*static final String dqcTwoAirBagSeqs_downbag[] = { "S001", "S202", "S203", "S204", "S205", "S206", "S208", "S209",
			"308", "S309", "S311", "S312", "S313" };*/
	static final String dqcTwoAirBagSeqs_downbag[] = { "S001", "S203", "S202", "S204", "S205", "S206", "S208", "S209",
	"308", "S309", "S311", "S312", "S313" };
	static final String dqcTwoAirBagSeqs_upperbag[] = { "S001", "S204", "S205", "S206", "S208", "S209", "308", "S309",
			"S311", "S312", "S313" };
	public static String Platform_Duiduo = "S314";

	public static final int DOWN_BAG = 1;
	public static final int UPPER_BAG = 2;

	public static String getNextSeq(String currentSeq,String sources[]) {
		for (int i = 0; i < sources.length - 1; i++) {
			if (sources[i].equalsIgnoreCase(currentSeq)) {
				return  sources[i + 1];
			}
		}
		return "";
	}

	public static String getNextSeqCode(String category, int airbagNum, String currentSeq, int isUpperBox) {
		System.out.println("getNextSeqCode category=" + category + ",currentSeq=" + currentSeq);
		String nextseq = "";
		if (category.equalsIgnoreCase("DQS") || category.equalsIgnoreCase("DQN") || category.equalsIgnoreCase("DQK")) {
			 return getNextSeq(currentSeq,dqsSeqs);
		}
			
		if (category.equalsIgnoreCase("DQC") && airbagNum == 1 ) {
				return getNextSeq(currentSeq,dqcOneAirBagSeqs);
	   }
		if (category.equalsIgnoreCase("DQC") && isUpperBox == DOWN_BAG ) {
			return getNextSeq(currentSeq,dqcTwoAirBagSeqs_downbag);
		}
		if (category.equalsIgnoreCase("DQC") && isUpperBox == UPPER_BAG ) {
			return getNextSeq(currentSeq,dqcTwoAirBagSeqs_upperbag);
		}
			
          return "";
		}
			
			
		
}
