public class A {
private int [] t ; 
private static int n =18; 
private final int m=9 ; 
private Long g =12L ;  
public A ( int k, int [] tab){ this.t=tab;    A.n+=k;    this.g=(long)k+m;   } 
public int[] getT() {  return this.t; } 
//public void setM(int h){ this.m=h;} 
public static int getN () { return A.n;} 
public static void setN(int s) { A.n=s;} 
public Long getG() {return this.g; } 
public void setG(Double d) { this.g=d.longValue();}
public static void display ( int t [] ){  
             for (int i=0; i<t.length; i++)  System.out.print("T["+(i+1)+"]="+t[i]+"\n"); } 
}
