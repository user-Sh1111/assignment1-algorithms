package org.uni.alg;

public class Metrics {
    public long comparisons = 0;
    public long allocations = 0;
    public int depth = 0;
    public int maxDepth = 0;

    public void enter() {
        depth++;
        if (depth > maxDepth) maxDepth = depth;
    }

    public void exit() {
        depth--;
    }

    public void reset() {
        comparisons = 0;
        allocations = 0;
        depth = 0;
        maxDepth = 0;
    }
}
