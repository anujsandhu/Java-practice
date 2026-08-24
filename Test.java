import java.io.*;
class Test{
    public static void main(String args[])throws IOException{
        int a,b,c;
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the value of a: ");
        a=Integer.parseInt(br.readLine());
        System.out.println("Enter the value of b: ");
        b=Integer.parseInt(br.readLine());
        c=a+b;
        System.out.println("The sum of a + b is: "+c);

    }
}