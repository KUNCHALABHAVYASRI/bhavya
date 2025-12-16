package scoring;

import models.MCQ;
import models.Question;

public class MCQScoring implements ScoringStrategy {

    @Override
    public double computeScore(Question q, String answer) {
        if (!(q instanceof MCQ)) throw new IllegalArgumentException("Expected MCQ");
        MCQ m = (MCQ) q;
        return m.score(answer);
    }
}
