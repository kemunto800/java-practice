class Student {
    String name;
    int rollno;
    int marks;


}




public class StudentArray {
    public static void main(String[]args)
    {

        Student s1=new Student();
        s1.name="navin";
        s1.rollno=101;
        s1.marks=90;
        Student s2=new Student();
        s2.name="divie";
        s2.rollno=100;
        s2.marks=80;
        Student s3=new Student();
        s3.name="evan";
        s3.rollno=103;
        s3.marks=85;
        Student students[]= new Student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        //for(int i=0;i<students.length;i++)
        for(Student s:students)
        {
            //System.out.println(students[i].name);
            //System.out.println(students[i].rollno);
            System.out.println(s.name +":"+s.rollno+" "+s.marks);
        }



    }
}