package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	@DataProvider(name="login")
	public String [][] getData() throws IOException
	{
		String path = ".//testData//OpenCartLoginTestData.xlsx";
		ExcelUtility eu = new ExcelUtility(path);
		
		int row = eu.getRowCount("Sheet1");
		int col = eu.getCellCount("Sheet1", 1);
		
		String data [][] = new String[row][col];
		
		for(int i=1;i<=row;i++)
		{
			for(int j=0;j<col;j++)
			{
				data[i-1][j] = eu.getCellData("Sheet1",i,j);
			}
		}
		
		return data;
		
	}
}
