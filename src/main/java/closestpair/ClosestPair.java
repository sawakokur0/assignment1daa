package main.java.closestpair;

import main.java.util.Metrics;
import main.java.util.DepthTracker;
import main.java.closestpair.Point;
import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {
    private final Metrics metrics;

    public ClosestPair(Metrics metrics) {
        this.metrics = metrics;
    }

    public double findClosestPair(Point[] points) {
        metrics.startTimer();

        // Sort by x coordinate
        Point[] pointsByX = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByX);
        metrics.incrementAllocations(points.length);

        Point[] pointsByY = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByY, Comparator.comparingDouble(p -> p.y));
        metrics.incrementAllocations(points.length);

        double result = closestPair(pointsByX, pointsByY, 0, points.length - 1);
        metrics.stopTimer();
        return result;
    }

    private double closestPair(Point[] pointsByX, Point[] pointsByY, int left, int right) {
        try (DepthTracker tracker = new DepthTracker(metrics)) {
            int n = right - left + 1;

            if (n <= 3) {
                return bruteForce(pointsByX, left, right);
            }

            int mid = left + (right - left) / 2;
            Point midPoint = pointsByX[mid];

            // Split pointsByY into left and right halves
            Point[] leftPointsY = new Point[mid - left + 1];
            Point[] rightPointsY = new Point[right - mid];
            int leftIdx = 0, rightIdx = 0;

            for (int i = 0; i < pointsByY.length; i++) {
                metrics.incrementComparisons();
                if (pointsByY[i].x <= midPoint.x) {
                    if (leftIdx < leftPointsY.length) {
                        leftPointsY[leftIdx++] = pointsByY[i];
                    }
                } else {
                    if (rightIdx < rightPointsY.length) {
                        rightPointsY[rightIdx++] = pointsByY[i];
                    }
                }
            }
            metrics.incrementAllocations(leftPointsY.length + rightPointsY.length);

            double leftMin = closestPair(pointsByX, leftPointsY, left, mid);
            double rightMin = closestPair(pointsByX, rightPointsY, mid + 1, right);
            double delta = Math.min(leftMin, rightMin);

            // Check strip
            return Math.min(delta, stripClosest(pointsByY, midPoint, delta));
        }
    }

    private double bruteForce(Point[] points, int left, int right) {
        double minDistance = Double.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                double distance = points[i].distanceTo(points[j]);
                metrics.incrementComparisons();
                minDistance = Math.min(minDistance, distance);
            }
        }

        return minDistance;
    }

    private double stripClosest(Point[] pointsByY, Point midPoint, double delta) {
        // Collect points within delta strip
        Point[] strip = new Point[pointsByY.length];
        int stripSize = 0;

        for (Point point : pointsByY) {
            metrics.incrementComparisons();
            if (Math.abs(point.x - midPoint.x) < delta) {
                strip[stripSize++] = point;
            }
        }

        double minDistance = delta;

        // Check only 7 neighbors for each point
        for (int i = 0; i < stripSize; i++) {
            for (int j = i + 1; j < stripSize && (strip[j].y - strip[i].y) < minDistance; j++) {
                double distance = strip[i].distanceTo(strip[j]);
                metrics.incrementComparisons();
                minDistance = Math.min(minDistance, distance);
            }
        }

        return minDistance;
    }
}