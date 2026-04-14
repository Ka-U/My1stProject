import java.util.Scanner;
public class Input {
      public static void main(String[] args) {
        //Scanner s = new Scanner (System.in);// s ссылается на объект класса Scanner
        //System.out.println("введите что-нибудь:");
        //String string = s.nextLine();//мы у объекта класса Scanner (то есть s) вызвали метод nextLine,
        // который считает с клавиатуры одну строчку чего-нибудь
        //строчка продолжается до тех пор, пока не нажмем на enter, то есть пока не перейдем на следующую строку
        //в переменной string хранится то, что мы ввели с клавиатуры
        //System.out.println("вы ввели "+string);
   // }

        Scanner s = new Scanner (System.in);// s ссылается на объект класса Scanner
        System.out.println("введите какое-нибудь число:");
        int x = s.nextInt();
        System.out.println("вы ввели "+x);
}
}