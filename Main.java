import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for (int i = 1; i <= 3; i++) {
            String name;
            while (true) {
                System.out.println("— Введите название машины №" + i + ":");
                name = scanner.nextLine();
                if (!name.trim().isEmpty()) {
                    break;
                }
                System.out.println("— Неправильное название");
            }

            int speed;
            while (true) {
                System.out.println("— Введите скорость машины №" + i + ":");
                if (scanner.hasNextInt()) {
                    speed = scanner.nextInt();
                    scanner.nextLine();
                    if (speed > 0 && speed <= 250) {
                        break;
                    } else {
                        System.out.println("— Неправильная скорость");
                    }
                } else {
                    System.out.println("— Неправильная скорость");
                    scanner.nextLine();
                }
            }

            Car car = new Car(name, speed);
            race.checkLeader(car);
        }

        System.out.println("Самая быстрая машина: " + race.leader);
        scanner.close();
    }
}

