import java.util.Scanner;
public class pos_neg {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        int num;
        System.out.print("Enter your number: ");
        num = scan.nextInt();
        if(num>0){
            System.out.println(num+" is positive number");
        }
        else if(num<0){
            System.out.println(num+" is negative number");
        }
        else{
            System.out.println(num+" is ZERO");
        }

    }
}
