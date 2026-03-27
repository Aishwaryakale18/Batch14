package ddt;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReverseString {

@Test
public void receiver() throws Exception 
{

    FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Selenium3.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    Sheet sh = wb.getSheet("Sheet1");

    int rowCount = sh.getPhysicalNumberOfRows();

    for(int i=0;i<rowCount;i++)
    {
        String str1 = sh.getRow(i).getCell(0).toString();
        String str2 = sh.getRow(i).getCell(1).toString();

        String rev1 = "";
        String rev2 = "";

        // reverse first string
        for(int j = str1.length()-1; j >= 0; j--)
        {
            rev1 = rev1 + str1.charAt(j);
        }

        // reverse second string
        for(int j = str2.length()-1; j >= 0; j--)
        {
            rev2 = rev2 + str2.charAt(j);
        }

        System.out.println("Original: " + str1 + " Reverse: " + rev1);
        System.out.println("Original: " + str2 + " Reverse: " + rev2);
        
    }
}
}