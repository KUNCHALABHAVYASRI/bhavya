package models;

public abstract class Question {
    protected int id;
    protected String text;
    protected double weight;
    protected String topic;
    protected String explanation;

    public Question(int id, String text, double weight, String topic, String explanation) {
        this.id = id;
        this.text = text;
        this.weight = weight;
        this.topic = topic;
        this.explanation = explanation;
    }

    // Template/contract
    public abstract void display();              // show question + options if any
    public abstract boolean isCorrect(String answer);
    public abstract double score(String answer);  // score according to strategy

    // Getters
    public int getId() { return id; }
    public String getText() { return text; }
    public double getWeight() { return weight; }
    public String getTopic() { return topic; }
    public String getExplanation() { return explanation; }

	public abstract Question fromCSV(String[] strings);
}
