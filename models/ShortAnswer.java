package models;

import java.util.List;

public class ShortAnswer extends Question {

    private final List<String> keywords; // accepted keywords

    public ShortAnswer(int id, String text, double weight,
                       String topic, String explanation,
                       List<String> keywords) {

        super(id, text, weight, topic, explanation);
        this.keywords = keywords;
    }

    public List<String> getKeywords() {
        return keywords;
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
