
class TesterArr4{
public static void main(String args[]) throws Exception{
int arr[]=new int[5];
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
for(int i=0;i<arr.length;i++){
    arr[i]=Integer.parseInt(args[i]);
}
for(int i=0;i<arr.length;i++){
System.out.println(arr[i]);
}
System.out.println("End of the program");
}
}
