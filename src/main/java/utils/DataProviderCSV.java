package utils;

import com.opencsv.bean.CsvToBeanBuilder;
import org.testng.ITestContext;

import java.io.FileReader;
import java.util.List;

public class DataProviderCSV {

    @org.testng.annotations.DataProvider(name = "apiCsvData")
    public Object[][] getCsvData(ITestContext context) throws Exception{
        String pojoClassName = context.getCurrentXmlTest().getParameter("pojoClass");
        Class<?> pojoClass = Class.forName(pojoClassName);
        String csvPath = context.getCurrentXmlTest().getParameter("csvPath");
        System.out.println("Path is.." + csvPath);
        List<?> data = CsvUtils.readCsv(csvPath, pojoClass);
        Object[][] result = new Object[data.size()][1];

        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        return result;
    }

}
