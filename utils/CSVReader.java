package utils;

import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<String[]> readCSV(String path) throws IOException {
        File file = new File(path);

        if (!file.exists()) {
            throw new FileNotFoundException(
                "CSV NOT FOUND at: " + file.getAbsolutePath()
            );
        }

        List<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean first = true;

            while ((line = br.readLine()) != null) {
                if (first) {
                    line = line.replace("\uFEFF", "");
                    first = false;
                }
                rows.add(line.split(",", -1));
            }
        }
        return rows;
    }
}
