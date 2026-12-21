package gr.aueb.cf.ch11;

/**
*2D Point
*/
public class Point {
    private static int pointcount;
    private int x;
    private int y;

    static {
        pointcount = 0;
    }

    public Point() {
        pointcount++;
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
        pointcount++;
    }

    public static int getPointcount() {
        return pointcount;
    }

    public static void setPointcount(int pointcount) {
        Point.pointcount = pointcount;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

