package zad3;

public record PointR(double x, double y) {
    public PointC toClass(){
        return new PointC(x,y);
    }
}
