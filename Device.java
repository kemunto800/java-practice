class Mobile { 
    String brand; 
    int price; 
    String name; 

    public void show() { 
        System.out.println(brand + ": " + price + ":" + name); 
    } 
}

public class Device { // <-- Changed from Demo1 to Device
    public static void main(String[] args) { 
        Mobile obj1 = new Mobile(); 
        obj1.brand = "Readme"; 
        obj1.price = 15000; 
        obj1.name = "smartphone"; 

        Mobile obj2 = new Mobile(); 
        obj2.brand = "Samsang"; 
        obj2.price = 18000; 
        obj2.name = "smartphone"; 

        obj1.show(); 
        obj2.show(); 
    } 
}
