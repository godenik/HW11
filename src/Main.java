import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> tasks = new ArrayList<>();

        while (true) {
            System.out.println("Выберите операцию: ");
            System.out.println("0. Выход из программы\n" +
            "1. Добавить дело\n" +
            "2. Показать дела\n" +
            "3. Удалить дело по номеру\n" +
            "4. Удалить дело по названию\n" +
                    "5. Удалить дела по ключевому слову");
            System.out.print("Ваш выбор: ");

            int op = Integer.parseInt(sc.nextLine());
            System.out.println();
            switch (op) {
                case 0:
                    System.out.println("Выход из программы");
                    return;
                case 1:
                    System.out.print("Введите дело: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    break;
                case 2:
                    System.out.println("Список дел:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    } break;
                case 3:
                    System.out.print("Введите номер для удаления: ");
                    int num = Integer.parseInt(sc.nextLine())-1;
                    if (num >= 0 && num < tasks.size()) {
                        tasks.remove(num);
                    } else {
                        System.out.print("Такой задачи нет!");
                    } break;
                case 4:
                    System.out.print("Введите задачу для удаления: ");
                    String nameRemove = sc.nextLine();
                    if (!tasks.remove(nameRemove)) {
                        System.out.println("Такой задачи нет!");
                    } break;
                case 5:
                    System.out.print("Введите ключевое слово для удаления задач: ");
                    String keyWord = sc.nextLine();
                    boolean removed = tasks.removeIf(t -> t.contains(keyWord));
                    if (!removed) {
                        System.out.println("Задачи с таким ключевым словом не найдены!");
                    } break;
                    
                    default:
                    System.out.println("Неизвестная команда!");
            }
            System.out.println();
        }
    }
}