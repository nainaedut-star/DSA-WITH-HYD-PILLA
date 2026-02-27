package Java;
public class Recursion_Factorial{
    static int factorial(int x){
        if (x<2){
            return x;
        }
        return x*factorial(x-1);
    }
    public static void main(String args[]){
        int result=factorial(5);
        System.out.println("factorial of 5 is : "+ result);
    }
}