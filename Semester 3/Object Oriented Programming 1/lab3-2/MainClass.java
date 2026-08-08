public class MainClass {
    public static void main(String[] args) {
        A ob=new A();
        float f=5.3f;
        Double D=8.2;
        Integer k=25;
        Byte B=12;
        ob.m_1(k, (double)B);
        ob.m_3("17", ob.m_2(D.floatValue()).shortValue());
        f=(float) Math.sqrt(ob.m_2((float)k));
        System.out.println(f);
    }
}