import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double distanceTo(Point other) {
        int dx = this.x - other.x;
        int dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static boolean formsTriangle(Point a, Point b, Point c) {
        return (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x) != 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point)) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter number of points: ");
        int n = scanner.nextInt();

        if (n < 3) {
            System.out.println("At least 3 points are required.");
            return;
        }

        HashSet<Point> pointsSet = new HashSet<>();

        while (pointsSet.size() < n) {
            int x = random.nextInt(21) - 10;
            int y = random.nextInt(21) - 10;
            pointsSet.add(new Point(x, y));
        }

        ArrayList<Point> points = new ArrayList<>(pointsSet);

        System.out.println("\nGenerated points:");
        for (Point point : points) {
            System.out.println(point);
        }

        double maxPerimeter = -1;
        Point p1 = null;
        Point p2 = null;
        Point p3 = null;

        for (int i = 0; i < points.size() - 2; i++) {
            for (int j = i + 1; j < points.size() - 1; j++) {
                for (int k = j + 1; k < points.size(); k++) {
                    Point a = points.get(i);
                    Point b = points.get(j);
                    Point c = points.get(k);

                    if (Point.formsTriangle(a, b, c)) {
                        double perimeter = a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);

                        if (perimeter > maxPerimeter) {
                            maxPerimeter = perimeter;
                            p1 = a;
                            p2 = b;
                            p3 = c;
                        }
                    }
                }
            }
        }

        if (p1 == null) {
            System.out.println("\nNo three points form a triangle.");
        } else {
            System.out.println("\nTriangle with the largest perimeter:");
            System.out.println("Point 1: " + p1);
            System.out.println("Point 2: " + p2);
            System.out.println("Point 3: " + p3);
            System.out.printf("Perimeter: %.2f%n", maxPerimeter);
        }
    }
}