import java.util.Scanner;
class Problem_shop_cart{
    public static void main(String args[]){
        Scanner sr= new Scanner(System.in);
        String Item;
        double price;
        int quantity;
        char currency= '$';
        double total;
        System.out.print("What item you want to buy: ");
        Item=sr.nextLine();
        System.out.print("What is the price of the each items: ");
        price=sr.nextDouble();
        System.out.print("How much units you wan to buy: ");
        quantity=sr.nextInt();
        total=price*quantity;
        System.out.println("You bought the "+Item + "for the price of " +price+"and the total price is "+total);
        sr.close();
    }
}