package excelDataDriven;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Practice2
{
public static void main(String[] args) throws Exception {

        String path = "./src/test/resources/Workimport.xlsx";

        FileInputStream fis = new FileInputStream(path);

        XSSFWorkbook wb = new XSSFWorkbook(fis);

        XSSFSheet sheetname = wb.getSheet("login");

        if (sheetname == null) {
            throw new Exception("login sheet not found");
        }

        XSSFRow row = sheetname.getRow(2);

        if (row == null) {
            row = sheetname.createRow(2);
        }

        XSSFCell cell = row.getCell(4);

        if (cell == null) {
            cell = row.createCell(4);
        }

        cell.setCellValue("passed");

        // Close input stream before writing
        fis.close();

        FileOutputStream fos = new FileOutputStream(path);

        wb.write(fos);

        fos.close();
        wb.close();

        System.out.println("Excel updated successfully!");

    }
}


