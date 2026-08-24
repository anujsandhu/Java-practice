import java.util.Scanner;
class TesterArr5{
public static void main(String args[]) throws Exception{
int arr[]=new int[5];
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enter 5 elements: ");
for(int i=0;i<arr.length;i++){
    arr[i]=Integer.parseInt(args[i]);
}
for(int i=0;i<arr.length;i++){
System.out.println(arr[i]);
}
System.out.println("End of the program");
}
}