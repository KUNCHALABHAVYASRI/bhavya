package scoring;

import models.Question;
import models.ShortAnswer;

public class ShortAnswerScoring implements ScoringStrategy {

    @Override
    public double computeScore(Question q, String answer) {
        if (!(q instanceof ShortAnswer)) throw new IllegalArgumentException("Expected ShortAnswer");
        ShortAnswer s = (ShortAnswer) q;
        return s.score(answer);
    }
}
