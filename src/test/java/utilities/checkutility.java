package utilities;

import java.io.IOException;

public class checkutility {

	public static void main(String[] args) throws IOException 
	{
		
		ExcelUtility eu = new ExcelUtility(".//testData//OpenCartLoginTestData.xlsx");
		
		System.out.println("Number of Row:: " + eu.getRowCount("Sheet1"));
		System.out.println("Number of cloumn:: "+ eu.getCellCount("Sheet1", 1));
		
		//int totalRow = eu.getRowCount("Sheet1");
		//int totalCol = eu.getCellCount("Sheet1", 1);
		
		
		
	}

}
