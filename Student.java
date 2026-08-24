class Student{
    static String uniname="LPU";
    String name;
    int roll;
    void method(){
        int localvar=100;
    }
    public static void main(String args[]){
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        s1.name="a";
        s1.roll=1;
        s2.name="b";
        s2.roll=2;
        s1.method();
        s3.name="c";
        s3.roll=3;
        System.out.println("name "+s1.name+" "+" roll number: "+s1.roll+" "+uniname);
        System.out.println("name "+s2.name+" "+" roll number: "+s2.roll+" "+uniname);
        System.out.println("name "+s3.name+" "+" roll number: "+s3.roll+" "+uniname);
    }
 }
