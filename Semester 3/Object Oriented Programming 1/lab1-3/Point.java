public class Point {
    private double x ;
    private double y ;
    public Point(double x, double y) {
        this.x=x;
        this.y=y;
    }
    public void setx(double x){
        this.x=x;
    }
    public double getx(){
        return this.x;
    }
     public void sety(double y){
        this.y=y;
    }
    public double gety(){
        return this.y;
}
public void Display(){
    System.out.println("("+this.x+","+this.y+")");
}
}
