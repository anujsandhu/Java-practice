import java.util.Scanner;
class Main{
    public static void main(String args[]){
        Scanner sr=new Scanner(System.in);
        System.out.print("Enter you name:");
        String name=sr.nextLine();
        System.out.println("Hello "+name);
        sr.close();
    }
}