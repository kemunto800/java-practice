class C {
    public C() {
        super();
        System.out.println("in c");
    }
    public  C(int c)
    {
        super();
        System.out.println("int B");
    }
}

class  D extends C {
    public D() {
        super();
        System.out.println(" int  D");
    }
    public D(int n)
    {
        this ();
        
         System.out.println(" int  D");
    }
}

public class ExtendsExample {
    public static void main(String[] args) {
      
        D obj = new D(5);
    }
}