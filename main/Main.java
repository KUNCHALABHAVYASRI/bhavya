package main;

import java.util.Scanner;

import exam.ExamEngine;

public class Main {
    public static void main(String[] args) {
    	
        ExamEngine engine = new ExamEngine();
        Scanner sc = new Scanner(System.in);
        

        System.out.println("=== University Timed Exam CLI ===");

        while (true) {
            System.out.println("\nCommands: load | start | submit | exit");
            System.out.print("cmd> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue; 
            String[] parts = line.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();

            try {
                switch (cmd) {
                    case "load":
                        if (parts.length < 2) {
                            System.out.print("Enter CSV path: ");
                            String p = sc.nextLine().trim();
                            engine.loadFromCSV(p);
                        } else {
                            engine.loadFromCSV(parts[1]);
                        }
                        break;

                    case "start":
                        System.out.print("Enter time in minutes: ");
                        String m = sc.nextLine().trim();
                        int minutes = 1;
                        try { minutes = Integer.parseInt(m); } catch (Exception ex) { System.out.println("Invalid number; default 1 min"); }
                        engine.start(minutes * 60);
                        engine.conduct(sc);
                        break;

                    case "submit":
					engine.submit();
                        break;

                    case "exit":
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Unknown command. Use load|start|submit|exit");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}