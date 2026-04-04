
import java.util.Scanner;

class marks {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int m1 = scan.nextInt();
        int m2 = scan.nextInt();        
        int m3 = scan.nextInt();    
        int m4 = scan.nextInt();
        int m5 = scan.nextInt();

        int total = m1+m2+m3+m4+m5;

        int avg = total/5;

        if(avg < 35){
            System.out.println("Additional class reduired");
        }
        else{
            System.err.println("good");
        }
    }
}