public class Circle {
    double x, y, r;
    

    public void initializeVals (double valx, double valy, double valray) {    
this.x=valx; this.y=valy;  this.r=valray; 
}

    public double calculateArea () { 
         return (Math.PI*Math.pow(this.r, 2)); 
        }
         
         
    public double calculatePerimeter  () {
         return (Math.PI*this.r); 
        }

    public void displayInfo () {  
         System.out.println ("X= "+this.x+" Y= "+this.y+" Radius= "+this.r+" Area ="+this.calculateArea () +" Perimeter ="+this.calculatePerimeter ()) ;
}
    
}
