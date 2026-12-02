class Person {
    private int age = 11;
    private String name = "Navin";

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

public class SetExample {
    public static void main(String[] args) {
        Person obj = new Person();
        obj.setAge(11);
        obj.setName("divie");
        
        System.out.println(obj.getAge() + ":" + obj.getName());
    }
}