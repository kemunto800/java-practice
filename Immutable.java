class Human{
     private int age=11;
     private String name ="navin";
     public int getAge()
     {
        return age;
     }
     public String  getName()
     {
         return name;
     }
}
public class Immutable {
    public static void main(String[] args)
    {
        Human obj=new Human();
          //obj.age=11;
         //obj.name="divie";
        System.out.println(obj.getAge());
        System.out.println(obj.getName());

    }
    
}
