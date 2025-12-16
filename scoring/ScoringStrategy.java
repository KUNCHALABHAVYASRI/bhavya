package scoring;

import models.Question;

public interface ScoringStrategy {
    /**
     * Compute score for given question and answer.
     */
    double computeScore(Question q, String answer);
}
