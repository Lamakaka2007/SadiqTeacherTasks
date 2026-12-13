

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;


//Пользовательское исключение для Task 6
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
public class TASK_7 {

    // В глобальной области объявляем структуры для задачи банка (Task 6)
    static HashMap<String, Double> bankAccounts = new HashMap<>();
    static ArrayList<String> history = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== TASK 1 ===");
        task1();

        System.out.println("\n=== TASK 2 ===");
        task2();

        System.out.println("\n=== TASK 3 ===");
        task3();

        System.out.println("\n=== TASK 4 ===");
        task4();

        System.out.println("\n=== TASK 5 ===");
        task5();

        System.out.println("\n=== TASK 6 ===");
        task6();
    }
    public static void task1() {
        ArrayList<String> students = new ArrayList<>(); //  std::vector<std::string> students;
        students.add("Anar");    //  students.push_back("Anar");
        students.add("Ali");
        students.add("Leyla");
        students.add("Murad");
        students.add("Aysel");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter index: "); // std::cout << "Enter index: ";

        try {
            int index = scanner.nextInt(); // std::cin >> index;
            //students[index] или students.at(index)
            System.out.println("Result: " + students.get(index));
        } catch (IndexOutOfBoundsException e) { // Аналог std::out_of_range
            System.out.println("No such index. Enter a number between 0 and 4.");
        } catch (InputMismatchException e) {   // std::cin.fail()
            System.out.println("Please enter a valid number.");
        }
    }

    // ==========================================
    // TASK 2: Average of Numbers (Parsing & Exceptions)
    // ==========================================
    public static void task2() {
        String[] data = {"12", "7", "abc", "20", "3.5", "9"};
        ArrayList<Integer> numbers = new ArrayList<>(); //  std::vector<int>
        for (String str : data) { //  for (const auto& str : data)
            try {
                int num = Integer.parseInt(str); //  int num = std::stoi(str);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Skipped: " + str);
            }
        }

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        double average = (double) sum / numbers.size(); //  numbers.size()

        System.out.println("List: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }

    // ==========================================
    // TASK 3: Phone Book (HashMap & Throwing Exception)
    // ==========================================
    public static HashMap<String, String> phoneBook = new HashMap<>();

    public static String findPhone(String name) {
        if (!phoneBook.containsKey(name)) {
            throw new IllegalArgumentException("Contact not found: " + name);
        }
        return phoneBook.get(name); //  phoneBook[name]
    }

    public static void task3() {
        phoneBook.put("Aysel", "050-123-45-67"); //  phoneBook["Aysel"] = "050-123-45-67";
        phoneBook.put("Anar", "055-987-65-43");
        phoneBook.put("Leyla", "070-555-44-33");
        phoneBook.put("Ali", "051-111-22-33");

        // Успешный поиск
        try {
            System.out.println("Aysel: " + findPhone("Aysel"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Поиск несуществующего контакта
        try {
            System.out.println("Murad: " + findPhone("Murad"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==========================================
    // TASK 4: Word Counter (String Split & Map)
    // ==========================================

    public static void countWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            throw new IllegalArgumentException("Sentence cannot be null or empty.");
        }

        String[] words = sentence.split(" ");
        HashMap<String, Integer> wordCounts = new HashMap<>();

        for (String word : words) {
            // getOrDefault(word, 0) берёт текущее значение или 0, если ключа ещё нет
            // это эквивалентно простым операциям над map: wordCounts[word]++
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        // Вывод элементов пары
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            //  for (const auto& [key, value] : wordCounts)
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void task4() {
        String sentence = "java is fun and java is powerful";
        try {
            countWords(sentence);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==========================================
    // TASK 5: Warehouse (ArithmeticException & try-finally)
    // ==========================================
    public static void task5() {
        HashMap<String, Integer> products = new HashMap<>();
        products.put("apple", 50);
        products.put("pear", 0);
        products.put("banana", 30);
        for (Map.Entry<String, Integer> entry : products.entrySet()) {
            String product = entry.getKey();
            int quantity = entry.getValue();

            try {
                int result = 100 / quantity; // Может вызвать ArithmeticException
                System.out.println(product + ": " + result);
            } catch (ArithmeticException e) {
                System.out.println(product + ": quantity is zero, cannot calculate");
            } finally {
                // Выполняется гарантированно в любом случае
                System.out.println(product + " checked");
            }
        }
    }

    // ==========================================
    // TASK 6: Bank Account (Custom Exceptions & Full System)
    // ==========================================

    public static void withdraw(String account, double amount) throws InsufficientBalanceException {
        if (!bankAccounts.containsKey(account)) {
            history.add("[FAIL] " + account + " -" + amount);
            throw new IllegalArgumentException("Account " + account + " not found");
        }

        double currentBalance = bankAccounts.get(account);
        if (currentBalance < amount) {
            history.add("[FAIL] " + account + " -" + amount);
            throw new InsufficientBalanceException("Insufficient balance in " + account);
        }

        // Успешный вывод средств
        double newBalance = currentBalance - amount;
        bankAccounts.put(account, newBalance);
        history.add("[OK] " + account + " -" + amount);
        System.out.println("Withdrew " + amount + " from " + account + ". Remaining: " + newBalance);
    }

    public static void task6() {
        // Наполняем счета
        bankAccounts.put("AZ001", 200.0);
        bankAccounts.put("AZ002", 50.0);

        // 1. Успешное снятие
        try {
            withdraw("AZ001", 50.0);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 2. Ошибка: недостаточно средств
        try {
            withdraw("AZ002", 500.0);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 3. Ошибка: аккаунт не найден
        try {
            withdraw("AZ999", 10.0);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Выводим историю
        System.out.println("\nHistory:");
        for (String record : history) {
            System.out.println(record);
        }
    }
}