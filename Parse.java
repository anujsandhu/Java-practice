class Parse{    public static void main(String args[]){
        int a,b,c;
        // ParseInt is used to convert string into integer
        // parseFloat is used to convert string into float
        // parseDouble is used to convert string into double
        a=Integer.parseInt(args[0]);
        b=Integer.parseInt(args[1]);
        c=a+b;
        System.out.println("The sum of a + b is: " + c);
    }
}