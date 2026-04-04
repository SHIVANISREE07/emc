
import java.util.Scanner;

class loan{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR SALARY");
        int salary = sc.nextInt();
        System.out.println("ENTER YOUR AGE");

        int age = sc.nextInt();

        if(salary >= 20000 || age >= 25){
            System.out.println("Eligible for loan");
            System.err.println("ENTER THE LOAN AMOUNT");
            int loan = sc.nextInt();

            if(loan < 50000){
                System.out.println("Loan available");
            }
            else{
                System.out.println("Loan not available");
            }
        }
        else{
            System.out.println("Not eligible for loan");
        }
    }
}