package Java;
public class DataTypes_Variables {
    
    static int staticVar = 10; // class variable
    public static void main(String[] args) {
        // byte
        byte b = 100;
        System.out.println("byte: " + b);

        // short
        short s = 30000;
        System.out.println("short: " + s);

        // int
        int i = 1000000;
        System.out.println("int: " + i);

        // long
        long l = 1000000000L;
        System.out.println("long: " + l);

        // float
        float f = 3.140099F;
        System.out.println("float: " + f);

        // double
        double d = 3.1415926535;
        System.out.println("double: " + d);

        // char
        char c = 'A';
        System.out.println("char: " + c);

        // boolean
        boolean bool = true;
        System.out.println("boolean: " + bool);
        
        
        // declaration
        int x;
        // initialization
        x = 10;
        System.out.println("x: " + x);

        // declaration + initialization
        int y = 20;
        System.out.println("y: " + y);

        // final variable (constant)
        final double PI = 3.14;
        System.out.println("PI: " + PI);
        // PI = 3.15; // Error: cannot assign a value to final variable PI

        int localVar = 20; // local variable
        System.out.println("staticVar: " + staticVar);
        System.out.println("localVar: " + localVar);

        {
            int blockVar = 30; // block variable
            System.out.println("blockVar: " + blockVar);
        }
        
        // System.out.println(blockVar); // Error: blockVar not available here
    }
}
