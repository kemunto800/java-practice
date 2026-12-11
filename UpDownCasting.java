class BaseA {
    public void show1() {
        System.out.println("In BaseA show");
    }
}

class BaseB extends BaseA {
    public void show2() {
        System.out.println("In BaseB show");
    }
} 

public class UpDownCasting {
    public static void main(String[] args) {
        
        BaseA obj = new BaseB();
        obj.show1();

      
        BaseB obj1 = (BaseB) obj;
        obj1.show2();
    }
}