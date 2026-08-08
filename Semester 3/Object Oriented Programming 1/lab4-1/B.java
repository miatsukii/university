public class B {
private A[] tabA; 
private static int x; 
private final Double f; 
public B (A[] tab, int f){ this.tabA=tab;  this.f=(double)f; } 
public int getX() {  return x; }
public void setTabA(A [] t){ this.tabA=t;} 
public static void setX (int g) { B.x=g;}
public double getF() { return f;} 
public A[] getTabA() { return this.tabA;} 
public static void display (int [] [] m){  
 for (int i=0; i<m.length; i++) 
                 for (int j=0; j<m[i].length; j++) 
                          System.out.print("M["+(i+1)+"]["+(j+1)+"]="+m[i][j]+"\n"); }
}
