public class A {
    private Long L=7L;
    private Double D=8.0;
    private Integer I=2;
    private long l=3L;
    private double d=6;
    private int i=5;
    public void m_1 (int i, Double g){
        this.L=(long)i;
        g=(double)L;
        this.I=(int)((double)i+g);
        this.d=I*this.D-L;
    }
    public Double m_2(Float f){
        return(double) this.i*f-this.L/7.f-this.I;
    }
    public void m_3(String s, Short t){
        this.l=Long.parseLong(s)+t;
        this.D=Double.parseDouble(s)*t;
        System.out.println( l + d);
    }
}
