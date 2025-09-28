package org.uni.alg;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    public void testSimple() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4),
                new ClosestPair.Point(7, 1),
                new ClosestPair.Point(2, 2)
        };
        Metrics m = new Metrics();
        double d = ClosestPair.findClosest(points, m);
        assertEquals(Math.sqrt(5), d, 1e-6);
    }
}
