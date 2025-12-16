package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import models.Question;

public class FileExporter {

    public static void exportToTextFile(String fileName, String content) {
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write(content);
            // System.out.println("Exported: " + fileName);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }

    public static void exportToCSV(String fileName, List<String> answers) {
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("QuestionNo,Answer\n");
            for (int i = 0; i < answers.size(); i++) {
                String a = answers.get(i) == null ? "" : answers.get(i).replace("\n", " ").replace(",", " ");
                fw.write((i + 1) + "," + a + "\n");
            }
        } catch (IOException e) {
            System.out.println("CSV export failed: " + e.getMessage());
        }
    }

	public static void exportScores(String string, List<Question> questions, Map<Integer, String> responses) {
		// TODO Auto-generated method stub
		
	}

	public static void exportReview(String string, List<Question> questions, Map<Integer, String> responses) {
		// TODO Auto-generated method stub
		
	}
}
