public class Mainclass {
    public static void main (String [] args ){ 
        int[]  t1={25,2,9,36,236,6}; 
        //t1 ={25.f,2,9,36,236,6}; 
        int [] t2={12, 14,7,9,3,33};   
        A oa1 =new A (t1[5], t1); 
        A oa2 =new A (t2[1], t2);
        A [] tA={oa1, oa2};
        B ob =new B (tA, A.getN());
        B.setX(15);
        A. display (t2); 
        A. display (t1); 
        int [] [] mat=new int [t1[1]][]; 
        for (int i=0; i<mat.length; i++) 
    mat[i]=new int[i+1]; 
                B. display(mat);  }
}
