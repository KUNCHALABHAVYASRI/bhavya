package services;

public interface TimerListener {
    void onTick(int secondsLeft);
    void onTimeUp();
}
