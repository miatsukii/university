public class TestClass {
    public static void main(String[] args) {
        byte bb=1; short p=2; int n=3; long q=4; float x=5.f; double y=6. ; 
A a=new A(); a.f(bb); a.f(x); 
B b=new B(); b.f(bb); b.f(x);  
C c=new C(); c.f(bb); c.f(q); c.f(x); 
D d=new D(); d.f(bb); c.f(q); c.f(y); 
E e=new E(); e.f(bb); e.f(q); e.f(y); 
F f=new F(); f.f(bb); f.f(n); f.f(x); f.f(y); f.f(p);
    }
}
