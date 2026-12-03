
  class Man {
     private int age;
     private String name;
  
  
  
   
        
  

   
    
  

    


  public Man() {
    age = 12;
    name = "Johnie";
}


  public Man(int a, String n) {
    age = a;
    name =n ;
  }


  public int getAge() {
    return age;
  }


  public String getName() {
    return name;
  }


  public void setAge(int a) {
    age= a;

  }


  public void setName(String n) {
    name = n;
  }
}

  
  
    
    
 

    

public class Demo2 {

    public static void main(String[] args) {
        Man obj = new Man();
        Man obj1=new  Man(18," NAVIN");
        obj1.setAge(25);
          System.out.println(obj.getName() + ":" + obj.getAge());
          System.out.println(obj1.getName() + " : " + obj1.getAge());
        
    }
    
}
