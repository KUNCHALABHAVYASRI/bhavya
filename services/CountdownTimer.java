package services;

public class CountdownTimer extends Thread {

    private int seconds;
    private volatile boolean running = true;

    public CountdownTimer(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public void run() {
        while (seconds > 0 && running) {
            try {
                Thread.sleep(1000);
                seconds--;
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public int getRemainingSeconds() {
        return seconds;
    }

    public void stopTimer() {
        running = false;
        this.interrupt();
    }
}