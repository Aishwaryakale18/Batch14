package ddt;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.Test;

public class OddAndEven
{
    @Test
    public void receiver() throws Exception {

        FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Selenium2.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");

        int rowCount = sh.getPhysicalNumberOfRows();

        for(int i=0;i<rowCount;i++)
        {
            String num1 = sh.getRow(i).getCell(0).toString();
            String num2 = sh.getRow(i).getCell(1).toString();

            int n1 = (int) Double.parseDouble(num1);
            int n2 = (int) Double.parseDouble(num2);

            if(n1 % 2 == 0)
                System.out.println(n1 + " is Even Number");
            else
                System.out.println(n1 + " is Odd Number");

            if(n2 % 2 == 0)
                System.out.println(n2 + " is Even Number");
            else
                System.out.println(n2 + " is Odd Number");
        }
    }
}