package services;

import utils.FileExporter;

import java.util.List;

public class AutoSaveService {
    private Thread t;
    private volatile boolean running = false;
    private int intervalSeconds = 5; // default

    public AutoSaveService() {}
    public AutoSaveService(int intervalSeconds) { if (intervalSeconds > 0) this.intervalSeconds = intervalSeconds; }

    public void start(List<String> answers) {
        stop();
        running = true;
        t = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(intervalSeconds * 1000L);
                    // simple textual save
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < answers.size(); i++) {
                        sb.append(i + 1).append(",").append(answers.get(i) == null ? "" : answers.get(i)).append("\n");
                    }
                    FileExporter.exportToTextFile("autosave_answers.txt", sb.toString());
                    System.out.print("."); // show dot on autosave
                } catch (InterruptedException e) {
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        t.setDaemon(true);
        t.start();
    }

    public void stop() {
        running = false;
        if (t != null) t.interrupt();
        t = null;
    }
}
