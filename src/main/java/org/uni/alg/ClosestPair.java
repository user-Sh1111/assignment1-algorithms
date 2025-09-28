package org.uni.alg;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double findClosest(Point[] points, Metrics m) {
        Point[] px = points.clone();
        Arrays.sort(px, Comparator.comparingInt(p -> p.x));
        Point[] py = px.clone();
        Arrays.sort(py, Comparator.comparingInt(p -> p.y));
        return closestRec(px, py, 0, px.length - 1, m);
    }

    private static double closestRec(Point[] px, Point[] py, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n <= 3) {
            return bruteForce(px, lo, hi, m);
        }

        int mid = lo + n / 2;
        Point midPoint = px[mid];

        Point[] pyl = new Point[mid - lo + 1];
        Point[] pyr = new Point[hi - mid];
        int li = 0, ri = 0;
        for (Point p : py) {
            if (p.x <= midPoint.x && li < pyl.length) pyl[li++] = p;
            else pyr[ri++] = p;
        }

        double dl = closestRec(px, pyl, lo, mid, m);
        double dr = closestRec(px, pyr, mid + 1, hi, m);
        double d = Math.min(dl, dr);

        return Math.min(d, stripClosest(py, midPoint.x, d, m));
    }

    private static double bruteForce(Point[] points, int lo, int hi, Metrics m) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = lo; i <= hi; i++) {
            for (int j = i + 1; j <= hi; j++) {
                m.comparisons++;
                double dist = distance(points[i], points[j]);
                if (dist < min) min = dist;
            }
        }
        return min;
    }

    private static double stripClosest(Point[] strip, int midX, double d, Metrics m) {
        Point[] candidates = Arrays.stream(strip)
                .filter(p -> Math.abs(p.x - midX) < d)
                .toArray(Point[]::new);

        Arrays.sort(candidates, Comparator.comparingInt(p -> p.y));

        double min = d;
        for (int i = 0; i < candidates.length; i++) {
            for (int j = i + 1; j < candidates.length && (candidates[j].y - candidates[i].y) < min; j++) {
                m.comparisons++;
                double dist = distance(candidates[i], candidates[j]);
                if (dist < min) min = dist;
            }
        }
        return min;
    }

    private static double distance(Point a, Point b) {
        int dx = a.x - b.x;
        int dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static class Point {
        public int x, y;
        public Point(int x, int y) { this.x = x; this.y = y; }
    }
}
