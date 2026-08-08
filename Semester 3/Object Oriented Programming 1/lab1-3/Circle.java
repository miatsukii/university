public class Circle {
    private double r;
    private Point center;

    public Circle (double R, Point p ){
        this.r=R;
        this.center=p;
    }
    public void setr(double r){
        this.r=r;
    }
    public double getr(){
        return this.r;
    }

    public void setcenter(Point p){
        this.center=p;
    }
    public Point getcenter(){
        return this.center;
    }
    public void Display(){
        System.out.println("Circle center");
        center.Display();
        System.out.println("radius"+this.r);
    }
}
