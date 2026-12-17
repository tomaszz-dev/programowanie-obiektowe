package zad5;

public record Point2D(double x, double y) {
    public double distanceTo(Point2D otherPoint){
        double dx = this.x - otherPoint.x();
        double dy = this.y - otherPoint.y();
        return Math.sqrt(dx * dx + dy * dy);
    }
}
