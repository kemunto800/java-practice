class Laptop
{
 String model;
 int price;
 public String toString(){
   return (model + ":" +price);
 }
 public boolean equals(Laptop that)
 {
    if (this.model.equals( that.model) && this.price==that.price)
    {
        return true;
    }
    else
        return false;
 }


}
public class BaseS{
    public static void main(String[] args) {
      Laptop obj1=new Laptop();
       obj1.model= "Hp";
       obj1.price=60000;
       Laptop obj2=new Laptop();
       obj2.model= "Hp";
       obj2.price=60000;
       boolean result=obj1.equals(obj2);






       System.out.println(result);
        
    }

    
}
