package Ulities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderTest {
	
    @DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
    	String path=".//testdata//LoginData.xlsx";
		ExcelUtility excelutil=new ExcelUtility(path);
		int rowCount= excelutil.rowCount("Sheet1");
		int cellCount=excelutil.cellCount("Sheet1", 1);
		String loginData[][]=new String[rowCount][cellCount];
		for(int i=1;i<=rowCount;i++)
		{
			for(int j=0;j<cellCount;j++)
			{
				loginData[i-1][j]=excelutil.getcellData("Sheet1",i,j);
			}
		}
		return loginData;
	}
}
