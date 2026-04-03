import java.util.Scanner;

class score {
    public static void main(String[] args) {
        System.out.println("ENTER YOUR SCORE: " ); 
        Scanner scan = new Scanner(System.in);
        int score = scan.nextInt();
        
        if(score <50)
        {
            System.out.println("need to improve");
        }
        else if(score >= 50  && score <= 70)

        {
            System.out.println("good");
        }
        else {
            System.out.println("excellent");
        }

    }
}