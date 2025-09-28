package org.uni.alg;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import java.util.Arrays;

public class DeterministicSelectTest {

    @Test
    public void testSelectCorrectness() {
        int n = 1000;
        int[] arr = new Random().ints(n, 0, 10000).toArray();
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        Metrics m = new Metrics();
        for (int k = 0; k < 10; k++) {
            int result = DeterministicSelect.select(arr.clone(), k, m);
            assertEquals(copy[k], result);
        }
    }
}
