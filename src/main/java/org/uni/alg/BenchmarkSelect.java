package org.uni.alg;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkSelect {
    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000, 10000, 20000, 50000};
        Random rand = new Random();

        System.out.println("n,DeterministicSelect(ms),ArraysSort(ms)");

        for (int n : sizes) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = rand.nextInt();
            }

            int k = n / 2; // ищем медиану

            // --- Benchmark Deterministic Select ---
            int[] arr1 = Arrays.copyOf(arr, arr.length);
            Metrics m1 = new Metrics();
            long start1 = System.nanoTime();
            int sel = DeterministicSelect.select(arr1, k, m1);
            long end1 = System.nanoTime();
            double timeSelect = (end1 - start1) / 1e6;

            int[] arr2 = Arrays.copyOf(arr, arr.length);
            long start2 = System.nanoTime();
            Arrays.sort(arr2);
            int check = arr2[k];
            long end2 = System.nanoTime();
            double timeSort = (end2 - start2) / 1e6;

            // sanity check
            if (sel != check) {
                throw new RuntimeException("Mismatch: select=" + sel + " sort=" + check);
            }

            System.out.printf("%d,%.3f,%.3f%n", n, timeSelect, timeSort);
        }
    }
}
