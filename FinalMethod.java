class BaseCalc  {
    public void show(){
        System.out.println("in calc show");

    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }
}

public class FinalMethod {
    public static void main(String[] args) {
        BaseCalc obj=new  BaseCalc();
        obj.show();
        obj.add(4,3);
    }}