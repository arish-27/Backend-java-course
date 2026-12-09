package control_statement;

public class task_4 {

    public static void main(String[] args) {
        String correctPassword = "java123";
        String[] attemptsInput = {"pass123", "hello", "java123"};
        int attempts = 0;

        while (attempts < 3) {
            if (attemptsInput[attempts].equals(correctPassword)) {
                System.out.println("Login Successful");
                break;
            } else {
                System.out.println("Invalid Password");
            }
            attempts++;
        }
    }
}
