package excelDataDriven;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class practice1 {

	public static void main(String[] args) throws Exception 
	{
        String filePath =  "./src/test/resources/Workimport.xlsx";

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook wb = new XSSFWorkbook(fis);

        XSSFSheet sheet = wb.getSheet("login");

        if (sheet == null) 
        {
            throw new Exception("Sheet 'login' not found!");
        }

        // Get header row
        Row headerRow = sheet.getRow(0);

        if (headerRow == null) 
        {
            throw new Exception("Header row not found!");
        }

        int cellNum = -1;

        // Find column by header name
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {

            Cell headerCell = headerRow.getCell(i);

            if (headerCell != null &&
                //headerCell.getCellType() == CellType.STRING &&
                headerCell.getStringCellValue().trim().equalsIgnoreCase("Result")) {

                cellNum = i;
                break;
            }
        }

        if (cellNum == -1) {
            throw new Exception("Result column not found!");
        }

        // Get second row
        Row dataRow = sheet.getRow(1);

        if (dataRow == null) {
            dataRow = sheet.createRow(1);
        }

        // Get or create Result cell
        Cell cell = dataRow.getCell(cellNum);

        if (cell == null) {
            cell = dataRow.createCell(cellNum);
        }

        cell.setCellValue("failed");

        // Close input stream before writing to the same file
        fis.close();

        FileOutputStream fos = new FileOutputStream(filePath);
        wb.write(fos);

        fos.close();
        wb.close();

        System.out.println("Excel updated successfully!");
    }



	}


