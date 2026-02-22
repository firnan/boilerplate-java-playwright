package core.utils;

import java.io.InputStream;
import java.util.Scanner;

public class JsonParser {

    public static String parseValueFromJson(String fileName) {
        InputStream is = JsonParser.class.getClassLoader().getResourceAsStream(fileName);
        if (is != null) {
            try (Scanner scanner = new Scanner(is, "UTF-8").useDelimiter("\\A")) {
                return scanner.hasNext() ? scanner.next() : "";
            }
        }
        return null;
    }
}
