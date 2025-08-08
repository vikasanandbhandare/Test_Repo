package com.JuneBatchProject.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {
	XSSFWorkbook wb;
	public ExcelDataProvider() throws Exception  {
		String excelPath="C:\\MyWorkspace\\JuneBatchProject\\TestData\\TestData.xlsx";
		File src = new File(excelPath);
		
		try {
			FileInputStream file = new FileInputStream(src);
			wb = new XSSFWorkbook(file);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public String getStringData(String sheetname, int row, int column) {
		
		return wb.getSheet(sheetname).getRow(row).getCell(column).getStringCellValue();
	}
	
public Double getNumericData(String sheetname, int row, int column) {
		
		return wb.getSheet(sheetname).getRow(row).getCell(column).getNumericCellValue();
	}
}
