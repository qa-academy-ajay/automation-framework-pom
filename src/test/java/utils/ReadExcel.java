package utils;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadExcel {

    public static void main(String args[]) {

        ReadExcel objExcelFile = new ReadExcel();

        try {
            objExcelFile.getData("TC2", "FirstName");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    String filePath = "C:\\Users\\Ajay Kumar\\eclipse-workspace\\JavaLearning\\src\\resources";
    String fileName = "DataSheet.xlsx";
    String sheetName = "TestData";

    public void getData(String testName, String columnName) throws IOException {
        File file = new File(filePath + "\\" + fileName);
        FileInputStream inputStream = new FileInputStream(file);
        Workbook workbook = null;
        String fileExtensionName = fileName.substring(fileName.indexOf("."));
        if (fileExtensionName.equals(".xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        } else if (fileExtensionName.equals(".xls")) {
            workbook = new HSSFWorkbook(inputStream);
        }

        Sheet sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getLastRowNum();

        int rowNum = 0;
        int colNum = 0;

        for (rowNum = 0; rowNum < rowCount; rowNum++) {

            Row row = sheet.getRow(rowNum);
            Cell cell = sheet.getRow(rowNum).getCell(0);
            if (cell.getStringCellValue().equalsIgnoreCase(testName)) {
                for (colNum = 0; colNum < row.getLastCellNum(); colNum++) {
                    cell = sheet.getRow(0).getCell(colNum);
                    if (cell.getStringCellValue().equalsIgnoreCase(columnName)) {
                        System.out.print(row.getCell(colNum).getStringCellValue());

                    }

                }
            }
        }

    }

}