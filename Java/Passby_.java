package Java;
public class Passby_ {

    static int change(int a) { // pass by value
        a = 100;
        return a;
    }

    public static void main(String[] args) {
        int a = 10;
        change(a);
        System.out.println(a);
    }
}

// class Box {
//     int value = 10;
// }

// public class Passby_ {

//     static void modify(Box b) {
//         b.value = 50;
//     }

//     public static void main(String[] args) {
//         Box obj = new Box();
//         System.out.println(obj.value);
//         modify(obj);//copy of reference not exact reference
//         System.out.println(obj.value);
//     }
// }
