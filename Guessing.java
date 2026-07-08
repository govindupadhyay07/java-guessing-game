import java.util.*;
public class Guessing{
    public static void main(String args[]){
         Random random = new Random();
        Scanner sc = new Scanner(System.in);
        String choice;
        do{
           
        int num = random.nextInt(100) + 1;
        int attempt = 0;
        System.out.println("Guess a number between 1 to 100");
        int b = sc.nextInt();
        while(b != num){
            attempt++;
         if( b<num){
            System.out.println(" try again a big number");
           
        }
       else if(b>num){
            System.out.println(" try again a smaller number");
       }
       if(Math.abs(b-num)<=3){
        System.out.println("too close");
       }
       
            b = sc.nextInt();
    
}
       attempt++;
       
            System.out.println("Congratulations! you guessed the correct number");
            System.out.println("Attempts:" + attempt);
            System.out.print(" Do you want to play again? (yes / no):");
           
             choice = sc.next();
}
    while(choice.equalsIgnoreCase("yes"));

sc.close();
}
}