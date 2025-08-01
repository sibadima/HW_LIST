import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        while (true) {
            System.out.println("Выберите операцию:");
            System.out.println("0. Выход из программы");
            System.out.println("1. Добавить дело");
            System.out.println("2. Показать дела");
            System.out.println("3. Удалить дело по номеру");
            System.out.println("4. Удалить дело по названию");
            System.out.println("5. Удалить дело по ключевому слову");

            String input = scan.nextLine();
            int operation = Integer.parseInt(input);

            switch (operation) {
                case 0:
                    System.out.println("Вы вышли из программы");
                    return;

                case 1:
                    System.out.print("Введите задачу: ");
                    while (true) {
                        String newTask = scan.nextLine();

                        //проверка на повторение задачи
                        if (tasks.contains(newTask)) {
                            System.out.println("Такое дело уже есть в списке!");
                        } else {
                            tasks.add(newTask);
                            System.out.println("Добавлено!");
                        }
                        break;
                    }

                case 2:
                    printTasks(tasks);
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("Список дел пуст, добавьте новые дела!");
                        break;
                    }
                    System.out.println("Список текущих дел:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                    System.out.println("Введите номер дела которое нужно удалить:");
                    String del = scan.nextLine();
                    //ловим ошибку если введут не число или число выходящее за поле количества дел
                    try {
                        int delNum = Integer.parseInt(del);
                        if (delNum < 1 || delNum > tasks.size()) {
                            System.out.println("Нет дела с таким номером!");
                        } else {
                            tasks.remove(delNum - 1);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка! Введите корректный номер!");
                    }
                    break;

                case 4:
                    System.out.print("Введите задачу для удаления: ");
                    String delTask = scan.nextLine();
                    if (tasks.remove(delTask)) {
                        System.out.println("Удалено!");
                    } else {
                        System.out.println("Нет такой задачи в списке!");
                    }
                    printTasks(tasks);
                    break;

                case 5:
                    System.out.println("Введите ключевое слово:");
                    String keyword = scan.nextLine();
                    ArrayList<String> toRemove = new ArrayList<>();

                    for (String task : tasks) {
                        if (task.contains(keyword)) {
                            toRemove.add(task);
                        }
                    }

                    if (toRemove.isEmpty()) {
                        System.out.println("Нет задач, содержащих это слово.");
                    } else {
                        tasks.removeAll(toRemove);
                        System.out.println("Удалено задач: " + toRemove.size());
                        printTasks(tasks);
                    }
                    break;
            }

        }
    }


    public static void printTasks(ArrayList<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список дел пуст.");
        } else {
            System.out.println("Ваш список дел:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }
}
