package models;

import java.util.List;

public class MCQ extends Question {

    private final List<String> options;
    private final String correct;

    public MCQ(int id, String text, List<String> options,
               double weight, String topic, String correct, String explanation) {
        super(id, text, weight, topic, explanation);
        this.options = options;
        this.correct = correct;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrect() {
        return correct;
    }

	@Override
	public void display() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isCorrect(String answer) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public double score(String answer) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Question fromCSV(String[] strings) {
		// TODO Auto-generated method stub
		return null;
	}
}
