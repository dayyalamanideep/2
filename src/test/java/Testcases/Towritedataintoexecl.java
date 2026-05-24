package Testcases;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Towritedataintoexecl {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
	FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"/testdata/towritedata.xlsx");
	
	XSSFWorkbook  workbook = new XSSFWorkbook();
	        XSSFSheet  sheet = workbook.createSheet("data");
	
	  XSSFRow row1     =  sheet.createRow(0);
	  row1.createCell(0).setCellValue("welcome");
	  row1.createCell(1).setCellValue("123");
	  row1.createCell(2).setCellValue("mani");
	  
	  XSSFRow row2    =  sheet.createRow(1);
	  row2.createCell(0).setCellValue("welcome");
	  row2.createCell(1).setCellValue("123");
	  row2.createCell(2).setCellValue("bahi");
	  
	  workbook.write(file);
	  
	  
	}

}
