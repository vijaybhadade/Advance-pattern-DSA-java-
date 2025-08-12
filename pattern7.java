public class pattern7 {
    public static void main(String[] args) {
        int rows=4;
        int col=4;
        for(int i=1;i<=rows;i++)
        {
            // print space 
            for(int space=rows;space>=i;space--)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=col;j++)
            {
                if(i==1 || i==rows || j==1 || j==col)
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
           
        }
         System.out.println();
    }
}}
