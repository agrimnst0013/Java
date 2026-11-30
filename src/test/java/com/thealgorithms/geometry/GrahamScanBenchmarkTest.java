package com.thealgorithms.geometry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import java.util.Random;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Benchmark / scaling tests for {@link GrahamScan}.
 * The tests generate point sets of increasing size and verify that the convex hull
 * algorithm returns a non‑empty hull and completes within a reasonable time.
 */
public class GrahamScanBenchmarkTest {
    private static final Random RAND = new Random(0);

    private Point[] generateRandomPoints(int n) {
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            // generate integer coordinates in range [-1000, 1000]
            int x = RAND.nextInt(2001) - 1000;
            int y = RAND.nextInt(2001) - 1000;
            pts[i] = new Point(x, y);
        }
        return pts;
    }

    @Test
    @Timeout(5) // seconds
    public void testHullSmall() {
        Point[] pts = generateRandomPoints(10);
        GrahamScan scan = new GrahamScan(pts);
        Iterable<Point> hull = scan.hull();
        assertNotNull(hull);
        // hull should have at least 3 points for a non‑degenerate set
        int count = 0;
        for (Point p : hull) {
            count++;
        }
        assertTrue(count >= 3, "Hull should contain at least 3 points");
    }

    @Test
    @Timeout(10)
    public void testHullMedium() {
        Point[] pts = generateRandomPoints(100);
        GrahamScan scan = new GrahamScan(pts);
        Iterable<Point> hull = scan.hull();
        assertNotNull(hull);
        int count = 0;
        for (Point p : hull) {
            count++;
        }
        assertTrue(count >= 3);
    }

    @Test
    @Timeout(20)
    public void testHullLarge() {
        Point[] pts = generateRandomPoints(1000);
        GrahamScan scan = new GrahamScan(pts);
        Iterable<Point> hull = scan.hull();
        assertNotNull(hull);
        int count = 0;
        for (Point p : hull) {
            count++;
        }
        assertTrue(count >= 3);
    }
}
