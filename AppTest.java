 public class AppTest{
    public static void main(String[] args) {
    int a=20;
    int b=40;
    int sum=a + b;
    System.out.println("Testing java application");
    System.out.println("value of a:" +a);
    System.out.println("value of b:" +b);
    System.out.println(" calculated sum:" +sum);
    if(sum ==30){
    System.out.println("Test Passed");

    }else{
        throw new RuntimeException("Test Failed");
    }
}
 }
