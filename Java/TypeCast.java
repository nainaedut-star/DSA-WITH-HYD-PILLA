package Java;
class TypeCast {
    public static void main(String[] args) {
        //implicit conversion (Widening)
        int i = 100;
        long l = i;
        float f = l;
        double d = f;
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        
        //Explicit conversion (Narrowing)
        double big = 9.99;
        int n = (int) big;
        System.out.println(n);//LOD happened

        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        System.out.println(max);
        System.out.println(min);
        int overflow = max + 1;//Goes to min treat it as circle
        System.out.println(overflow);

        int num = 130;
        byte b = (byte) num;
        System.out.println(b);

        char c = 'A';
        int ci = c;
        System.out.println(ci);//char to int 
        char cc = (char) 65; //int to chat
        System.out.println(cc);

        int bigInt = 1_234_567_890;
        float bigF = bigInt;
        System.out.println(bigF);

        Object obj = "Hello";
        String s = (String) obj;
        System.out.println(s);

        Object nullObj = null;
        String nullStr = (String) nullObj;
        System.out.println(nullStr);
}
}