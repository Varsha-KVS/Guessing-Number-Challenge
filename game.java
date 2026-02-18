import java.util.*;
class guess{
    static int count =0;
   public static int randomNum(){
       Random r = new Random();
       int n = r.nextInt(1,101);
       System.out.println("----------------------------");
       System.out.println("     Welcome to the game    ");
       System.out.println("  Number guessing challange  ");
       System.out.println("----------------------------\nRules are:");
       System.out.println("Enter Number from 1 to 100\nNow");
       inputNum(n);
       return n;
   }
   public static int inputNum(int n){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter your Number: ");
    int g = sc.nextInt();
    check(n, g);
    return g;
   }
   public static int check(int n,int g){
      if(n==g){
        System.out.println("yeaahhh you got it!");
         score(count);
      }
      else if(n>g){
        System.out.println("oohh you choosed less number");
        count = count+1;
        inputNum(n);
      }
      else{
        System.out.println("Oohh you choosed greater number");
        count = count+1;
        inputNum(n);
      }
      return count;
   }
   public static void score(int count){
    if(count==0){
        System.out.println("Hatrick!! You won the game");
    }
    else{
      System.out.println("Your Score is: "+ count);
    }
   }

}
public class game{
    public static void main(String args[]){
        guess.randomNum();
    }
}