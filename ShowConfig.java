class X{
    public void  show()
    {
        System.out.println( " show in X");
    }
    public void config()
    {
        System.out.println("config X");
    }
}
class Y extends X{
    public void show1()
    {
        System.out.println("show Y");
    }
}



public class ShowConfig {
    
    public static void main(String[] args) {
        X obj=new X();
        obj.show();
        obj.config();
    }
}
