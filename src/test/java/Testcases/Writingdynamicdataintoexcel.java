package Testcases;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Writingdynamicdataintoexcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

FileOutputStream  file = new FileOutputStream(System.getProperty("user.dir")+"/testdata/test1.xlsx");

XSSFWorkbook workbook = new XSSFWorkbook();

 XSSFSheet sheet=workbook.createSheet("data");
 
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter total rows");
  int totalrows =sc.nextInt();
  
  System.out.println("Enter total cells");
  
int  totalcells= sc.nextInt();

for(int r=0 ; r<=totalrows ; r++)
{
	XSSFRow  currentrow= sheet.createRow(r); 
	for(int c=0 ;c<totalcells ;c++)
	{
		XSSFCell curretcells=currentrow.createCell(c);
		
	curretcells.setCellValue(sc.next());
	
	
	
	}
}

workbook.write(file);
  
	}}
