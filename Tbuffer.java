// import java.io.InputStreamReader;
// import java.io.BufferedReader;
// import java.io.IOException;
import java.io.*;

public class Tbuffer {
    public static void main(String[] args) throws IOException{
        System.out.print("enter your name : ");
        InputStreamReader io = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(io);
        String name = br.readLine();
        System.out.println("your result is : "+ name);
    }
}
 

