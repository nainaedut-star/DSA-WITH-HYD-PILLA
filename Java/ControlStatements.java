package Java;
class ControlStatements{

    public static void main(String[] args) {
        int temp = 25;
        
        // IF-ELSE-IF (Selection/Decision)
        if (temp > 30) {
            System.out.println("It's hot.");
        } else if (temp > 20) {
            System.out.println("It's warm.");
        } else {
            System.out.println("It's cold.");
        }

        // SWITCH (Selection/Decision)
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Day 1 is Monday.");
                break;
            case 3:
                System.out.println("Day 3 is Wednesday.");
                break;
            default:
                System.out.println("Another day.");
        }

        // FOR LOOP (Iteration/Known count)
        for (int i = 0; i < 3; i++) {
            System.out.println("FOR count: " + i);
        }

        // WHILE LOOP (Iteration/Condition check before run)
        int count = 0;
        while (count < 2) {
            System.out.println("WHILE count: " + count);
            count++;
        }

        // DO-WHILE LOOP (Iteration/Runs at least once)
        int start = 5;
        do {
            System.out.println("DO-WHILE runs once.");
            start++;
        } while (start < 5); // Condition is false, but it ran once.
    }
}