class Mobile { 
    String brand; 
    int price; 
    static   String name; 

    public void show() { 
        System.out.println(brand + ": " + price + ":" + name); 
    } 
    public static void  show1 (Mobile obj)
    {
       System.out.println( obj.brand + ": " +obj. price + ":" + name); 
    }
}

public class Device { 
    public static void main(String[] args) { 
        Mobile obj1 = new Mobile(); 
        obj1.brand = "Readme"; 
        obj1.price = 15000; 
        Mobile.name = "smartphone"; 

        Mobile obj2 = new Mobile(); 
        obj2.brand = "Samsang"; 
        obj2.price = 18000; 
        obj2.name = "smartphone"; 
        obj1.name="phone";

        obj1.show(); 
        obj2.show(); 
        Mobile.show1(obj1);
        
    } 
}