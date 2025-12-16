package exam;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExamEngine {

    private List<String> questions = new ArrayList<>();
    private List<String> answerKey = new ArrayList<>();
    private List<String> responses = new ArrayList<>();

    private boolean examStarted = false;
    private boolean timeUp = false;
    private long endTime;

    // Load MCQ questions
    public void loadFromCSV(String p) {

        questions.clear();
        answerKey.clear();
        responses.clear();

        questions.add(
            "Who invented Java?\n" +
            "A) Dennis Ritchie\nB) James Gosling\nC) Bjarne Stroustrup\nD) Guido van Rossum"
        );
        answerKey.add("B");

        questions.add(
            "What does JVM stand for?\n" +
            "A) Java Variable Machine\nB) Java Virtual Method\n" +
            "C) Java Virtual Machine\nD) Java Verified Mode"
        );
        answerKey.add("C");

        questions.add(
            "Which is the extension of Java source file?\n" +
            "A) .jav\nB) .java\nC) .class\nD) .js"
        );
        answerKey.add("B");

        questions.add(
            "Java is a ___ language?\n" +
            "A) Procedural\nB) Functional\nC) OOP\nD) Scripting"
        );
        answerKey.add("C");

        questions.add(
            "Which keyword is used for inheritance?\n" +
            "A) implements\nB) inherits\nC) extends\nD) super"
        );
        answerKey.add("C");

        questions.add(
            "Which loop runs at least once?\n" +
            "A) for\nB) while\nC) do-while\nD) foreach"
        );
        answerKey.add("C");

        System.out.println("MCQ Questions loaded successfully.");
    }

    // Start exam with timer
    public void start(int seconds) {
        examStarted = true;
        timeUp = false;
        setEndTime(System.currentTimeMillis() + (seconds*3600));
        System.out.println("Exam started for " + seconds + " seconds.");
        new Thread(() -> {
            try {
                Thread.sleep(seconds*3600);
                timeUp = true;
                System.out.println("\n⏰ Time up! Auto-submitting exam...");
            } catch (InterruptedException e) {
                // ignore
            }
        }).start();
    }

    // Conduct exam
    public void conduct(Scanner sc) {

        if (!examStarted) {
            System.out.println("Start exam first!");
            return;
        }

        responses.clear();

        for (int i = 0; i < questions.size(); i++) {

            if (timeUp) {
                submit();
                return;
            }

            System.out.println("\nQ" + (i + 1) + ":");
            System.out.println(questions.get(i));
            System.out.print("Your Answer (A/B/C/D or Enter to skip): ");

            String ans = sc.nextLine().trim().toUpperCase();
            responses.add(ans);
        }

        System.out.println("\nExam completed. Type 'submit' to evaluate.");
    }
    // Evaluation with negative marking
    public void submit() {
    		examStarted = false;
        double score = 0.0;

        for (int i = 0; i < questions.size(); i++) {

            String userAns = responses.get(i);
            String correctAns = answerKey.get(i);

            if (userAns.isEmpty()) {
                System.out.println("Q" + (i + 1) + ": Unattempted → 0");
            } else if (userAns.equals(correctAns)) {
                score += 1.0;
                System.out.println("Q" + (i + 1) + ": Correct → +1");
            } else {
                score -= 0.25;
                System.out.println("Q" + (i + 1) + ": Wrong → -0.25");
            }
        }

        System.out.println("\n===== FINAL RESULT =====");
        System.out.println("Final Score: " + score);
    }

	public long getEndTime() {
		return endTime;
	}

	public void setEndTime(long endTime) {
		this.endTime = endTime;
	}
}