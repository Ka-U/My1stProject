import java.util.Scanner;

public class Do_while {
    public static void main(String[] args) {
        //Scanner scanner = new Scanner (System.in); //здесь дублируется код, так делать не нужно
        //System.out.println("введи 5");
        //int value = scanner.nextInt();
        //while(value!=5){
        //    System.out.println("введи 5");
        //    value = scanner.nextInt();
        //}
        //System.out.println("вы ввели 5");

        Scanner scanner = new Scanner (System.in);
        int value;
        do{
            System.out.println("введи 5");
            value = scanner.nextInt();
        } while(value!=5);
        System.out.println("вы ввели 5");
    }
}
