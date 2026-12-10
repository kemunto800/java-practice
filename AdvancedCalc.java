package other.tools; 

public class AdvancedCalc extends Calc  {

        public static void main(String[] args) {
            AdvancedCalc obj= new AdvancedCalc();
            int r1=obj.add(4 ,6);
            int r2= obj.sub(10, 5) ;
            int r3= obj.mult(5, 4);
            int r4=obj.div(40,8);
        
            System.out.println(r1 + " " + r2 + " " + r3 + " " + r4);
        
            
        }
        public int add(int n1 , int n2)
        {
            return n1 +n2;
        }
        public int div(int n1 ,int n2)
        {
        return n1/n2;
        }
        public int mult(int n1, int n2) {
        return n1 * n2;
        }

        public int sub(int n1, int n2) {
        return n1 - n2;
        }
        
    }
