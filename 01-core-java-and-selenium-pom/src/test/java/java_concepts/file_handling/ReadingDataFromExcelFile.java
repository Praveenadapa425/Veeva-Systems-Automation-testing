package java_concepts.file_handling;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadingDataFromExcelFile {
    public static void main(String[] args) throws IOException {
        //Getting the file location
        FileInputStream file = new FileInputStream("C:\\Users\\parve\\Downloads\\Veeva Systems\\testing\\src\\test\\java\\java_concepts\\file_handling\\TechCode.xlsx");

        //workbook
        XSSFWorkbook workbook = new XSSFWorkbook(file);

        //Sheet
        XSSFSheet sheet = workbook.getSheetAt(0);

        //Row
        XSSFRow row =  sheet.getRow(2);

        //Cell
        XSSFCell cell = row.getCell(2);

        //Cell Data
        System.out.println(cell.toString());


    }
}
