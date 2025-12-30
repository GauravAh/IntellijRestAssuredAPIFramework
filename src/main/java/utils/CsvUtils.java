package utils;

import com.opencsv.bean.CsvToBeanBuilder;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class CsvUtils {

    public static <T> List<T> readCsv(String filePath, Class<T> clazz) {
        try {
            InputStream is = CsvUtils.class
                    .getClassLoader()
                    .getResourceAsStream(filePath);

            if (is == null) {
                throw new RuntimeException("CSV file not found: " + filePath);
            }

            return new CsvToBeanBuilder<T>(new InputStreamReader(is))
                    .withType(clazz)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();

        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV file", e);
        }
    }


}
