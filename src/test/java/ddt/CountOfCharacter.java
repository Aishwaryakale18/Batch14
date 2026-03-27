package ddt;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class CountOfCharacter {

@Test
public void receiver() throws Exception {

    FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Selenium3.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    Sheet sh = wb.getSheet("Sheet1");

    int rowCount = sh.getPhysicalNumberOfRows();

    for(int i=0;i<rowCount;i++)
    {
        String str = sh.getRow(i).getCell(0).toString().toLowerCase(); 
        boolean visited[] = new boolean[str.length()];

        System.out.println("String: " + str);

        for(int j=0;j<str.length();j++)
        {
            if(visited[j])
                continue;

            char ch = str.charAt(j);
            int count = 1;

            for(int k=j+1;k<str.length();k++)
            {
                if(ch == str.charAt(k))
                {
                    count++;
                    visited[k] = true;
                }
            }

            System.out.println(ch + " = " + count);
        }
    }
}
}