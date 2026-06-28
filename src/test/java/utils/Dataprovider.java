package utils;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class Dataprovider {
	
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException{
		String path="";
		
		ExcelUtils utils=new ExcelUtils(path);
		int rowCount=utils.getRowCount("Sheet1");
		int cellCount=utils.getCellCount("Sheet1", 1);
		String[][] data=new String[rowCount][cellCount];
		
		for(int r=1;r<=rowCount;r++) {
			for(int c=0;c<cellCount;c++) {
				data[r-1][c]=utils.getCellData("Sheet1", r, c);
			}
		}
		return data;
	}
}
