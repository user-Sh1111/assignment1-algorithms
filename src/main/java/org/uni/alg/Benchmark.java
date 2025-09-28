package org.uni.alg;

import java.util.Random;

public class Benchmark {
    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000, 10000, 20000, 50000};

        for (int n : sizes) {
            int[] arr1 = new Random().ints(n, 0, 100000).toArray();
            int[] arr2 = arr1.clone();

            Metrics m1 = new Metrics();
            long t1 = System.nanoTime();
            Sorts.mergeSort(arr1, m1);
            long t2 = System.nanoTime();

            Metrics m2 = new Metrics();
            long t3 = System.nanoTime();
            Sorts.quickSort(arr2, m2);
            long t4 = System.nanoTime();

            double msMerge = (t2 - t1) / 1e6;
            double msQuick = (t4 - t3) / 1e6;

            System.out.printf("%d,%.3f,%.3f%n", n, msMerge, msQuick);
        }
    }
}
