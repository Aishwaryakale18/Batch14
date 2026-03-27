package ddt;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.Test;

public class PrimeNumber {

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

        int count1 = 0;

        for(int j=1; j<=n1; j++)
        {
            if(n1 % j == 0)
                count1++;
        }

        if(count1 == 2)
            System.out.println(n1 + " is Prime No");
        else
            System.out.println(n1 + " is Not Prime No");


        int count2 = 0;

        for(int j=1; j<=n2; j++)
        {
            if(n2 % j == 0)
                count2++;
        }

        if(count2 == 2)
            System.out.println(n2 + " is Prime No");
        else
            System.out.println(n2 + " is Not Prime No");

        
    }
}
}