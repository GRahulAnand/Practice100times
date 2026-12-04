package excelDataDriven;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataReaderByColumnName 
{

	public static void main(String[] args) throws Exception 
	{
		FileInputStream fis=new FileInputStream("./src/test/java/excelDataDriven/testdata1.xlsx");
           XSSFWorkbook wb=new XSSFWorkbook(fis);
           XSSFSheet sheetname = wb.getSheet("login");
           XSSFRow row = sheetname.getRow(0);
           
           int cellIndex=-1;
           for(int i=0;i<row.getLastCellNum();i++)
           {
     if(row.getCell(i).getStringCellValue().trim().equals("UserName"))
        		 cellIndex=i;
             System.out.println(i);
            }
           row=sheetname.getRow(4);
              XSSFCell cell = row.getCell(cellIndex);
              String str = cell.getStringCellValue();
              System.out.println(str);
              wb.close();
              fis.close();
	}

}
