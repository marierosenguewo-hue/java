public class Point extends Coordinate {

    Point() 
    {

    }
    Point(double x, double y)
    {
        super(x,y);

    }
    Point(Point source)
    {
        super(source);

    }
    public Point move(Vector vector)
    {
        this.setX(this.getX()+vector.getX());
        this.setY(this.getY()+vector.getY());
        return this;
    }
}
