public class Main {
    public static void main(String[] args) {
        Circle c1= new Circle(1, new Point(1, 1));
        Circle c2= new Circle(2, new Point(2, 2));
        Circle c3= new Circle(3, new Point(3, 3));
                System.out.println("---------before");

        c1.Display();
        c2.Display();
        c3.Display();
        System.out.println(c1.getr());
                System.out.println("----------after");
      
          double tempx=c1.getcenter().getx();
          double tempy=c1.getcenter().gety();
          //c1.setcenter(new Point(tempx, tempy));
          c1.getcenter().setx(c2.getcenter().getx());
          c1.getcenter().sety(c2.getcenter().gety());

          c2.getcenter().setx(c3.getcenter().getx());
          c2.getcenter().sety(c3.getcenter().gety());
          c3.getcenter().setx(tempx);
          c3.getcenter().sety(tempy);

        c1.Display();
        c2.Display();
        c3.Display(); 


    }
}