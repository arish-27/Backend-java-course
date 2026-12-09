package control_statement;

public class task_2 {

    public static void main(String[] args) {
        int units = 250;
        int bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        } else {
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }

        System.out.println("Units Consumed: " + units);
        System.out.println("Total Electricity Bill: Rs." + bill);
    }
}
