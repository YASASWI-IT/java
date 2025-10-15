interface B{
    final int X=20;
    abstract class daa{
        abstract void result();
    }
    
}
abstract class daa extends Op1 implements B{
    public void result(){
        System.out.println(X);
    }
    void print(){
        System.out.println("the result of"+(a+X));
    }
}
public class Op2 extends daa{
    public static void main(String args[]){
        Op2 obj=new Op2();
        obj.result();
        obj.print();
    }
}