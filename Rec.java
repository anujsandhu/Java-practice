import java.util.Scanner;
class Rec{
    public static void main(String args[]){
        double width=0;
        double height=0;
        double area=0;
        Scanner sr=new Scanner(System.in);
        System.out.print("Enter width: ");
        width=sr.nextDouble();
        System.out.print("Enter height: ");
        height=sr.nextDouble();
        area=width*height;
        System.out.println("Area of rectange is : "+area);
        sr.close();
    }
}