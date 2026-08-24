import java.util.Scanner;
class Addition{
    public static void main(String args[]){
        int a ,b ,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the int value of a");
        a=sc.nextInt();
        System.out.println("Enter the int value of b");
        b=sc.nextInt();
        c=a+b;
        System.out.println("The sum of a + b is: " + c);
        sc.close();
    }
}

// nextInt() for Int value
// nextFloat() for float value
// nextDouble() for double value
// nextLine() for String value
// next() for String value
// nextChar() for char value