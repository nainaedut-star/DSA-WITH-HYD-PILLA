package Java;
class ByteAdd{
    int a;
    public static void main(String args[]){
    //     int String=1;
    //     System.out.println("Hello we can use the class names as identifiers but a vary bad practise.");
    
    byte b1 = 10;
    byte b2 = 20;
    //byte result = b1 + b2; // Compiler Error!
    byte result=(byte) (b1+b2);
    System.out.println(result);
    
    // System.out.println(a);
    // abc b=new abc();
    // System.out.println(b.a);
    
    }
    
    
}