package edu.haramaya.cosc3053.day_38;

import javafx.application.Platform;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.util.concurrent.Executors;

public class Day38Controller {

    // controls from the FXML (names must match the fx:id values)
    @FXML private ProgressBar progressBar;
    @FXML private Label statusLabel;
    @FXML private Label resultLabel;
    @FXML private Button taskButton;
    @FXML private Button cancelButton;
    @FXML private Button serviceButton;
    @FXML private Button threadButton;

    private Task<Integer> currentTask;
    private int serviceRuns = 0;

    // 38.1: a reusable job: createTask() builds a NEW task every time the service starts
    private final Service<String> service = new Service<>() {
        @Override
        protected Task<String> createTask() {
            return new Task<>() {
                @Override
                protected String call() throws Exception {
                    System.out.println("Service running on: " + Thread.currentThread().getName());
                    for (int i = 1; i <= 3; i++) {
                        updateMessage("Service step " + i + " of 3");
                        Thread.sleep(400);
                    }
                    return "3 steps done";
                }
            };
        }
    };

    @FXML
    private void initialize() {
        // the service runs on a daemon thread with a clear name
        service.setExecutor(Executors.newSingleThreadExecutor(runnable -> {
            Thread thread = new Thread(runnable, "service-thread");
            thread.setDaemon(true);
            return thread;
        }));

        // these handlers run on the UI thread
        service.setOnSucceeded(event -> {
            serviceRuns++;
            System.out.println("Service succeeded on: " + Thread.currentThread().getName()
                    + " (run " + serviceRuns + ")");
            finish("Service finished (run " + serviceRuns + ")", "Service result: " + service.getValue());
        });
        service.setOnFailed(event -> {
            System.out.println("Service failed: " + service.getException());
            finish("Service failed", "Error: " + service.getException().getMessage());
        });

        // 38.3: confirm where initialize() runs
        System.out.println("initialize() runs on: " + Thread.currentThread().getName());
    }

    // 38.2: Task with progress, a result, and cancel
    @FXML
    private void onStartTask() {
        Task<Integer> task = new Task<>() {
            @Override
            protected Integer call() {
                System.out.println("Task running on: " + Thread.currentThread().getName());
                int sum = 0;
                for (int i = 1; i <= 5; i++) {
                    try {
                        Thread.sleep(500);                 // the slow work
                    } catch (InterruptedException e) {
                        break;                             // cancel() interrupts the sleep
                    }
                    sum += i;
                    updateProgress(i, 5);                  // safe from the background thread
                    updateMessage("Step " + i + " of 5");
                }
                return sum;
            }
        };

        currentTask = task;
        setBusy(true);

        // the controls FOLLOW the task: no manual updates needed (Day 32)
        progressBar.progressProperty().bind(task.progressProperty());
        statusLabel.textProperty().bind(task.messageProperty());

        // these handlers run on the UI thread
        task.setOnSucceeded(event -> {
            System.out.println("Task succeeded on: " + Thread.currentThread().getName()
                    + ", result = " + task.getValue());
            finish("Task finished", "Sum = " + task.getValue());
            progressBar.setProgress(1.0);
        });
        task.setOnFailed(event -> {
            System.out.println("Task failed: " + task.getException());
            finish("Task failed", "Error: " + task.getException().getMessage());
        });
        task.setOnCancelled(event -> {
            System.out.println("Task cancelled on: " + Thread.currentThread().getName());
            finish("Task cancelled", "No result");
        });

        Thread thread = new Thread(task, "task-thread");
        thread.setDaemon(true);
        thread.start();
    }

    @FXML
    private void onCancelTask() {
        if (currentTask != null) {
            currentTask.cancel();
        }
    }

    // 38.2: Service: start it again and again
    @FXML
    private void onStartService() {
        setBusy(true);
        progressBar.setProgress(ProgressBar.INDETERMINATE_PROGRESS);
        statusLabel.textProperty().bind(service.messageProperty());
        service.restart();
    }

    // 38.2: a plain thread, and Platform.runLater to come back to the UI thread
    @FXML
    private void onStartThread() {
        setBusy(true);
        progressBar.setProgress(ProgressBar.INDETERMINATE_PROGRESS);
        statusLabel.setText("Plain thread working...");

        Thread worker = new Thread(() -> {
            System.out.println("Worker thread: " + Thread.currentThread().getName()
                    + ", on UI thread? " + Platform.isFxApplicationThread());
            try {
                Thread.sleep(1000);                        // the slow work
            } catch (InterruptedException e) {
                return;
            }
            String text = "Computed on a plain thread";

            // we may not touch the controls here, so ask the UI thread to do it
            Platform.runLater(() -> {
                System.out.println("runLater block: on UI thread? " + Platform.isFxApplicationThread());
                finish("Plain thread finished", text);
            });
        }, "worker-thread");
        worker.setDaemon(true);
        worker.start();
    }

    // 38.3: always called on the UI thread; it stops the bindings and resets the buttons
    private void finish(String status, String result) {
        statusLabel.textProperty().unbind();
        progressBar.progressProperty().unbind();
        statusLabel.setText(status);
        resultLabel.setText(result);
        progressBar.setProgress(0);
        currentTask = null;
        setBusy(false);
    }

    private void setBusy(boolean busy) {
        taskButton.setDisable(busy);
        serviceButton.setDisable(busy);
        threadButton.setDisable(busy);
        cancelButton.setDisable(!busy || currentTask == null);
    }
}