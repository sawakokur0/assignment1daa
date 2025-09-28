package main.java.util;

public class DepthTracker implements AutoCloseable {
    private final Metrics metrics;

    public DepthTracker(Metrics metrics) {
        this.metrics = metrics;
        metrics.enterRecursion();
    }

    @Override
    public void close() {
        metrics.exitRecursion();
    }
}