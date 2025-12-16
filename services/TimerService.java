package services;

public interface TimerService {
    /**
     * Start timer with duration in seconds.
     * onTick: called each second with seconds remaining (may be null)
     * onTimeUp: called once when time expires.
     */
    void start(int durationSeconds, TimerListener listener);

    void stop();
}
