import java.io.*;
class matrix {
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("first matrix:");
        int [][]a=new int[3][3];
        for(int i=0;i<=2;i++)
            {
                for(int j=0;j<=2;j++)
                {
                    a[i][j]=Integer.parseInt(br.readLine());    
                } 
            } 
       System.out.println("Display nfirst matrix");
       for(int i=0;i<=2;i++)
       {
            for(int j=0;j<=2;j++)
            {
                System.out.print(a[i][j]);
            }
        System.out.println();
       }
    
    }
}
