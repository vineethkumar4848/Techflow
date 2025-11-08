package DataDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {

	@SuppressWarnings("resource")
	public static void main(String[] args) throws IOException {
		FileInputStream File = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Techflow\\TestData\\Book1.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(File);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		XSSFSheet sheet1 = workbook.getSheet("Sheet2");
		
		int totalrows = sheet.getLastRowNum();
		int totalcells = sheet.getRow(0).getLastCellNum();
		
		System.out.println(totalrows);
		System.out.println(totalcells);
		
		for(int r=0; r<=totalrows; r++)
		{
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0; c<totalcells; c++)
			{
				String value = currentRow.getCell(c).toString();
				System.out.print(value+"                     ");
			}
			System.out.println();
		}
	}

}
