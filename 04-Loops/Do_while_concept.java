// java program that repeats asking input if input is <=10
// program stops when input is >10
// using do-while loop
import java.util.*;
class Do_while_concept{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a;
        do{
            System.out.println("Enter number :");
            a = sc.nextInt();
        }while(a<=10);
    }
}