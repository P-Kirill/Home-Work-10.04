import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите год в формате yyyy");
        int year = scanner.nextInt();
        System.out.println("Вы ввели: "+ year + " год");
        if (year % 400 == 0) {
            System.out.println("В этом году 366 дней - год високосный");
        } else if (year % 100 == 0) {
            System.out.println("В этом году 365 дней - год не високосный");
        } else if (year % 4 == 0) {
            System.out.println("В этом году 366 дней - год високосный");
        } else {
            System.out.println("В этом году 365 дней - год не високосный");
        }
    }
}
