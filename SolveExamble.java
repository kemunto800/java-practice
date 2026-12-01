public class SolveExamble {
    public static void main(String[] args) {
        int nums[] [] = new int[3][];
        nums[0]=new int[3]; /// jagged array
        nums[1]=new int[2];
        nums[2]=new int[4];
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<nums[i].length;j++)
            {
                nums[i][j]=(int)(Math.random()*100);
            }
        System.out.println( nums[i].length);
        }

    }
    }
