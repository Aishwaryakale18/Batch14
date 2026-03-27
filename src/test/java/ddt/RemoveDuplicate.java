package ddt;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class RemoveDuplicate {

@Test
public void receiver() throws Exception {

    FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Selenium3.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    Sheet sh = wb.getSheet("Sheet1");

    int rowCount = sh.getPhysicalNumberOfRows();

    for(int i=0;i<rowCount;i++)
    {
        String str = sh.getRow(i).getCell(0).toString();
        String result = "";

        for(int j=0; j<str.length(); j++)
        {
            char ch = str.charAt(j);

            if(result.indexOf(ch) == -1)
            {
                result = result + ch;
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("After Removing Duplicates: " + result);
        
    }
}
}