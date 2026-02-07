import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int score = 0;
        int days;
        int daysFact;
        do {
            System.out.print("Введите год в формате уууу: ");
            int year = scanner.nextInt();
            System.out.print("Введите кол-во дней в году (365 или 366): ");
            days = scanner.nextInt();
           daysFact = (year % 400 == 0 || year % 4 == 0 && year % 100 != 0 ? 366 : 365);

            if (days == daysFact) {
                score++;
            } else if (days != daysFact) {
                System.out.println("Неправильно! В этом году " + daysFact + " дней!");
                System.out.println("Набрано очков: " + score);
            }
        } while (days == daysFact);
    }
}