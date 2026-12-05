package java_concepts.file_handling;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingDataToExcel {
    public static void main(String[] args) throws IOException {
        FileOutputStream file = new FileOutputStream("C:\\Users\\parve\\Downloads\\Veeva Systems\\testing\\src\\test\\java\\java_concepts\\file_handling\\SampleMain.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Main");

        XSSFRow row0 =sheet.createRow(0);

        row0.createCell(0).setCellValue("Name");
        row0.createCell(1).setCellValue("Age");

        XSSFRow row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Praveen");
        row1.createCell(1).setCellValue("20");

        workbook.write(file);
        workbook.close();


    }
}
