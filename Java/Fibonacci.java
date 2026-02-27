package Java;
// Iterative approach
public class Fibonacci{

    static void fibonacci(int n){
        int a = 0, b = 1;

        for(int i=0; i<n; i++){
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }

    public static void main(String[] args){
        fibonacci(10);
    }
}



// Recursion approach
// 
// public class Fibonacci {

//     static int fib(int n){
//         if(n <= 1)
//             return n;
//         return fib(n-1) + fib(n-2);
//     }

//     public static void main(String[] args){
//         for(int i=0; i<10; i++)
//             System.out.print(fib(i) + " ");
//     }
// }