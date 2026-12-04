package excelDataDriven;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataWriterByColumnNumber 
{

	public static void main(String[] args) throws Exception 
	{
	 FileInputStream fis= new FileInputStream("./src/test/java/excelDataDriven/testdata1.xlsx");
     FileOutputStream fos ;
      XSSFWorkbook wb=new XSSFWorkbook(fis);
      XSSFSheet sheetname = wb.getSheet("login");
      XSSFRow row = sheetname.getRow(2);
      XSSFCell cell = row.getCell(4);
      cell.setCellValue("passed");
      
      fos=new FileOutputStream("./src/test/java/excelDataDriven/testdata1.xlsx");
      wb.write(fos);
      wb.close();
      fos.close();
      }

	
	}

