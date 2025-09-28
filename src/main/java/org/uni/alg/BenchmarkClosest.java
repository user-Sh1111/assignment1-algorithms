package org.uni.alg;

import java.util.Random;

public class BenchmarkClosest {
    public static void main(String[] args) {
        int[] sizes = new int[]{1000, 2000, 5000, 10000, 20000, 50000};
        Random rand = new Random();

        System.out.println("n,ClosestPair(ms),Naive(ms)");

        for (int n : sizes) {
            ClosestPair.Point[] points = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++) {
                points[i] = new ClosestPair.Point((int)(rand.nextDouble() * 1000), (int)(rand.nextDouble() * 1000));
            }

            // --- Benchmark Closest Pair (D&C) ---
            ClosestPair.Point[] pts1 = points.clone();
            Metrics m1 = new Metrics();
            long start1 = System.nanoTime();
            double distFast = ClosestPair.findClosest(pts1, m1);
            long end1 = System.nanoTime();
            double timeFast = (end1 - start1) / 1e6;

            // --- Benchmark Naive O(n^2) (only for small n, skip for large to avoid timeout) ---
            double timeNaive = 0;
            if (n <= 2000) {  // Skip naive for large n as it's too slow
                ClosestPair.Point[] pts2 = points.clone();
                long start2 = System.nanoTime();
                double distNaive = naiveClosest(pts2, m1);  // Implement naive below
                long end2 = System.nanoTime();
                timeNaive = (end2 - start2) / 1e6;

                // Sanity check
                if (Math.abs(distFast - distNaive) > 1e-6) {
                    throw new RuntimeException("Mismatch: fast=" + distFast + " naive=" + distNaive);
                }
            } else {
                System.out.printf("%d,%.3f,%s%n", n, timeFast, "N/A (too slow)");
                continue;
            }

            System.out.printf("%d,%.3f,%.3f%n", n, timeFast, timeNaive);
        }
    }

    // Naive O(n^2) closest pair for validation
    private static double naiveClosest(ClosestPair.Point[] pts, Metrics m) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i + 1; j < pts.length; j++) {
                m.comparisons++;
                double dx = pts[i].x - pts[j].x;
                double dy = pts[i].y - pts[j].y;
                double d = Math.hypot(dx, dy);
                if (d < min) min = d;
            }
        }
        return min;
    }
}