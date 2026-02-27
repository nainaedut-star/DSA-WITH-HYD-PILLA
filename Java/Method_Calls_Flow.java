package Java;
public class Method_Calls_Flow{
    static void method3() {
        System.out.println("Inside method3");
    }

    static void method2() {
        System.out.println("Inside method2");
        method3();
        System.out.println("Returned from method3");
    }

    static void method1() {
        System.out.println("Inside method1");
        method2();
        System.out.println("Returned from method2");
    }
    
    public static void main(String[] args) {
        method1();
        System.out.println("Returned from method1");
  }
}
