import java.util.Scanner;
import java.util.Random;

public class TASK_6 {

public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
// Mellim tasklar ard arda gedir ona gorede /* */ qoyub nece istesez baxa bilersiz yada hele belede run elesez hamsi isleyecek
 /* System.out.println("TASK 1\n");
 printTemperatureTable();
 System.out.printf("\n");

 System.out.println("TASK 2\n");
 checkPasswordWithInput();
 System.out.printf("\n");

 System.out.println("TASK 3\n");
 playGuessingGame();
 System.out.printf("\n");

 System.out.println("TASK 4\n");
 printReceipt();
 System.out.printf("\n");

 System.out.println("TASK 5\n");
 String s = scanner.nextLine();
 analyzeText(s);

 System.out.println("TASK 6\n");
 int n = scanner.nextInt();
 primeFactors(n);

 System.out.println("TASK 7\n");
 int[][] scores = {
 {85, 90, 78},
 {70, 65, 80},
 {95, 92, 93},
 {60, 70, 65}
 };
 analyzeGradeBook(scores);

 System.out.println("TASK 8\n");
 playRockPaperScissors();

 System.out.println("TASK 9\n");
 playTicTacToe();

 System.out.println("TASK 10\n");
 playAtmSimulator();

 System.out.println(); */
}

//TASK 1
public static void printTemperatureTable() {
 System.out.printf("%5s %8s%n", "C", "F");
for (int c = -20; c <= 40; c += 5) {
 System.out.printf("%5d %8.1f%n", c, toFahrenheit(c));
 }
 }

public static double toFahrenheit(double c) {
return c * 9.0 / 5.0 + 32.0;
 }

//TASK 2
public static void checkPasswordWithInput() {
 Scanner scanner = new Scanner(System.in);
 String p = scanner.nextLine();
int score = 0;
 String missing = "";
if (p.length() >= 8) {
 score++;
 } else {
 missing += "at least 8 characters, ";
 }
boolean Upper = false, Lower = false, Digit = false, Symbol = false;
for (int i = 0; i < p.length(); i++) {
char c = p.charAt(i);
if (c >= 'A' && c <= 'Z') {
 Upper = true;
 } else if (c >= 'a' && c <= 'z') {
 Lower = true;
 } else if (c >= '0' && c <= '9') {
 Digit = true;
 } else {
 Symbol = true;
 }
 }

if (Upper) score++;
else missing += "uppercase letter, ";
if (Lower) score++;
else missing += "lowercase letter, ";
if (Digit) score++;
else missing += "digit, ";
if (Symbol) score++;
else missing += "symbol, ";
 String rating = "Weak";
if (score >= 3 && score <= 4) rating = "Medium";
if (score == 5) rating = "Strong";
 System.out.println("Score: " + score + "/5 -> " + rating);
if (score < 5 && missing.length() > 2) {
 missing = missing.substring(0, missing.length() - 2);
 System.out.println("Missing: " + missing);
 }
 }

//TASK 3 (Исправлено)
public static void playGuessingGame() {
 Scanner scanner = new Scanner(System.in);
 Random random = new Random();
int target = random.nextInt(50) + 1;
int triesLeft = 6;
boolean hasWon = false;
while (triesLeft > 0 && !hasWon) {
 System.out.print("Guess (1-50): ");
int guess = scanner.nextInt();
if (guess == target) {
 hasWon = true;
 } else if (guess < target) {
 triesLeft--;
if (triesLeft > 0) {
 System.out.println("Higher. " + triesLeft + " tries left.");
 }
 } else {
 triesLeft--;
if (triesLeft > 0) {
 System.out.println("Lower. " + triesLeft + " tries left.");
 }
 }
 }
if (hasWon) {
int triesUsed = 6 - triesLeft + 1;
 System.out.println("You win! Used tries: " + triesUsed);
 } else {
 System.out.println("Game over! The number was: " + target);
 }
 }

//TASK 4
public static void printReceipt() {
 String[] names = {"Notebook", "Backpack", "Pen", "Ruler", "Eraser"};
double[] prices = {3.50, 45.00, 1.50, 2.00, 1.00};
int[] quantities = {4, 2, 5, 3, 2};
double subtotal = 0.0;
 System.out.printf("%-12s %8s %5s %8s%n", "Item", "Price", "Qty", "Total");
 System.out.println("----------------------------------------");
for (int i = 0; i < names.length; i++) {
double lineTotal = prices[i] * quantities[i];
 subtotal += lineTotal;

 System.out.printf("%-12s %8.2f %5d %8.2f%n",
 names[i], prices[i], quantities[i], lineTotal);
 }
 System.out.println("----------------------------------------");
 System.out.printf("Subtotal: %8.2f%n", subtotal);
double discount = 0.0;
if (subtotal > 100.0) {
 discount = subtotal * 0.10;
 System.out.printf("Discount (10%): -%8.2f%n", discount);
 }
double finalTotal = subtotal - discount;
 System.out.printf("Final Total: %8.2f%n", finalTotal);
 }

//TASK 5
public static void analyzeText(String text) {
if (text == null || text.isEmpty()) {
 System.out.println("Text is empty.");
return;
 }
 String trimmed = text.trim();
 String[] words = trimmed.split("\\s+");
int wordCount = words.length;
int vowels = 0;
int consonants = 0;
int digits = 0;
int spaces = 0;
for (int i = 0; i < text.length(); i++) {
char c = text.charAt(i);
if (Character.isDigit(c)) {
 digits++;
 } else if (c == ' ') {
 spaces++;
 } else if (Character.isLetter(c)) {
char lower = Character.toLowerCase(c);
if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
 vowels++;
 } else {
 consonants++;
 }
 }
 }
 String longestWord = words[0];
for (int i = 1; i < words.length; i++) {
if (words[i].length() > longestWord.length()) {
 longestWord = words[i];
 }
 }
 System.out.println("Text: " + text);
 System.out.println("Words: " + wordCount);
 System.out.println("Vowels: " + vowels);
 System.out.println("Consonants: " + consonants);
 System.out.println("Digits: " + digits);
 System.out.println("Spaces: " + spaces);
 System.out.println("Longest word: " + longestWord);
 }

//TASK 6
public static boolean isPrime(int n) {
if (n < 2) {
return false;
 }
for (int i = 2; i * i <= n; i++) {
if (n % i == 0) {
return false;
 }
 }
return true;
 }

public static int[] primeFactors(int n) {
int originalN = n;
int[] factors = new int[32];
int count = 0;
for (int divisor = 2; divisor <= n; divisor++) {
while (n % divisor == 0) {
if (count >= factors.length) {
 factors = java.util.Arrays.copyOf(factors, factors.length * 2);
 }
 factors[count++] = divisor;
 n /= divisor;
 }
 }
int[] result = java.util.Arrays.copyOf(factors, count);
 System.out.println("Number: " + originalN);
for (int i = 0; i < result.length; i++) {
 System.out.print(result[i]);
if (i < result.length - 1) {
 System.out.print(" x ");
 }
 }
 System.out.println();
return result;
 }

//TASK 7
public static double studentAverage(int[][] scores, int studentIndex) {
if (scores == null || studentIndex < 0 || studentIndex >= scores.length) {
return 0.0;
 }
int sum = 0;
int subjectsCount = scores[studentIndex].length;
for (int j = 0; j < subjectsCount; j++) {
 sum += scores[studentIndex][j];
 }
return (double) sum / subjectsCount;
 }

public static double subjectAverage(int[][] scores, int subjectIndex) {
if (scores == null || scores.length == 0) {
return 0.0;
 }
int sum = 0;
int studentsCount = scores.length;
for (int i = 0; i < studentsCount; i++) {
 sum += scores[i][subjectIndex];
 }
return (double) sum / studentsCount;
 }

public static void analyzeGradeBook(int[][] scores) {
if (scores == null || scores.length == 0) return;
int numStudents = scores.length;
int numSubjects = scores[0].length;
 System.out.print("Student averages: ");
double bestStudentAvg = -1.0;
int bestStudent = -1;
for (int i = 0; i < numStudents; i++) {
double avg = studentAverage(scores, i);
 System.out.printf("%.1f ", avg);
if (avg > bestStudentAvg) {
 bestStudentAvg = avg;
 bestStudent = i;
 }
 }
 System.out.println();
 System.out.print("Subject averages: ");
double lowestSubjectAvg = Double.MAX_VALUE;
int hardestSubject = -1;

for (int j = 0; j < numSubjects; j++) {
double avg = subjectAverage(scores, j);
 System.out.printf("%.1f ", avg);
if (avg < lowestSubjectAvg) {
 lowestSubjectAvg = avg;
 hardestSubject = j;
 }
 }
 System.out.println();
 System.out.println("Best student: " + bestStudent);
 System.out.println("Hardest subject: " + hardestSubject);
 }

//TASK 8
public static void playRockPaperScissors() {
 Scanner scanner = new Scanner(System.in);
 Random random = new Random();
char[] options = {'r', 'p', 's'};
int playerScore = 0;
int computerScore = 0;
while (playerScore < 3 && computerScore < 3) {
char playerMove;
while (true) {
 System.out.print("Your move (r/p/s): ");
 String input = scanner.nextLine().trim().toLowerCase();
if (!input.isEmpty()) {
char c = input.charAt(0);
if (c == 'r' || c == 'p' || c == 's') {
 playerMove = c;
break;
 }
 }
 System.out.println("Invalid input. Please try again.");
 }
char computerMove = options[random.nextInt(3)];
 System.out.println("Computer chose " + computerMove + ".");
int result = judge(playerMove, computerMove);
if (result == 1) {
 playerScore++;
 System.out.println("You win the round. Score " + playerScore + "-" + computerScore);
 } else if (result == -1) {
 computerScore++;
 System.out.println("Computer wins the round. Score " + playerScore + "-" + computerScore);
 } else {
 System.out.println("It's a draw. Score " + playerScore + "-" + computerScore);
 }
 }
if (playerScore == 3) {
 System.out.println("You won the match!");
 } else {
 System.out.println("Computer won the match!");
 }
 }

static int judge(char player, char computer) {
return switch (player) {
case 'r' -> computer == 'r' ? 0 : (computer == 's' ? 1 : -1);
case 'p' -> computer == 'p' ? 0 : (computer == 'r' ? 1 : -1);
case 's' -> computer == 's' ? 0 : (computer == 'p' ? 1 : -1);
default -> 0;
 };
 }

// TASK 9
public static void playTicTacToe() {
 Scanner scanner = new Scanner(System.in);
char[][] board = {
 {' ', ' ', ' '},
 {' ', ' ', ' '},
 {' ', ' ', ' '}
 };
char currentPlayer = 'X';
while (true) {
printBoard(board);
int row, col;
while (true) {
 System.out.print("Player " + currentPlayer + ", enter row (1-3) and column (1-3): ");
if (scanner.hasNextInt()) {
 row = scanner.nextInt() - 1;
if (scanner.hasNextInt()) {
 col = scanner.nextInt() - 1;
if (row >= 0 && row < 3 && col >= 0 && col < 3) {
if (board[row][col] == ' ') {
break;
 } else {
 System.out.println("Square already taken. Try again.");
 }
 } else {
 System.out.println("Out of range. Enter numbers between 1 and 3.");
 }
 } else {
 scanner.next();
 System.out.println("Invalid input. Try again.");
 }
 } else {
 scanner.next();
 System.out.println("Invalid input. Try again.");
 }
 }
 board[row][col] = currentPlayer;
if (isWin(board, currentPlayer)) {
printBoard(board);
 System.out.println(currentPlayer + " wins");
break;
 }
if (isFull(board)) {
printBoard(board);
 System.out.println("Draw");
break;
 }
 currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
 }
 }

static void printBoard(char[][] board) {
 System.out.println(" " + board[0][0] + " | " + board[0][1] + " | " + board[0][2] + " ");
 System.out.println("---+---+---");
 System.out.println(" " + board[1][0] + " | " + board[1][1] + " | " + board[1][2] + " ");
 System.out.println("---+---+---");
 System.out.println(" " + board[2][0] + " | " + board[2][1] + " | " + board[2][2] + " ");
 }

static boolean isWin(char[][] board, char mark) {
for (int i = 0; i < 3; i++) {
if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark) ||
 (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark)) {
return true;
 }
 }
if (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark) return true;
if (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark) return true;
return false;
 }

static boolean isFull(char[][] board) {
for (int i = 0; i < 3; i++) {
for (int j = 0; j < 3; j++) {
if (board[i][j] == ' ') {
return false;
 }
 }
 }
return true;
 }

//TASK 10
public static void playAtmSimulator() {
 java.util.Scanner scanner = new java.util.Scanner(System.in);
 String correctPin = "1234";
int attempts = 3;
boolean isAuthenticated = false;
while (attempts > 0) {
 System.out.print("Enter your 4-digit PIN: ");
 String enteredPin = scanner.nextLine().trim();
if (enteredPin.equals(correctPin)) {
 isAuthenticated = true;
break;
 } else {
 attempts--;
if (attempts > 0) {
 System.out.println("Incorrect PIN. Attempts left: " + attempts);
 }
 }
 }
if (!isAuthenticated) {
 System.out.println("Card blocked");
return;
 }
double balance = 1000.0;
 String[] transactions = new String[5];
int txCount = 0;
int choice;
do {
 System.out.println("\n=== ATM ===");
 System.out.println("1) Balance 2) Deposit 3) Withdraw 4) Statement 5) Quit");
 System.out.print("Choice: ");
if (scanner.hasNextInt()) {
 choice = scanner.nextInt();
 scanner.nextLine();
 } else {
 System.out.println("Invalid input. Please enter a number from 1 to 5.");
 scanner.nextLine();
 choice = 0;
continue;
 }
switch (choice) {
case 1:
showBalance(balance);
break;
case 2:
 balance = deposit(scanner, balance, transactions, txCount);
if (txCount < 5) txCount++;
break;
case 3:
 balance = withdraw(scanner, balance, transactions, txCount);
if (txCount < 5) txCount++;
break;
case 4:
showMiniStatement(transactions, txCount);
break;
case 5:
 System.out.println("Thank you for using the ATM. Goodbye!");
break;
default:
 System.out.println("Invalid choice. Please select between 1 and 5.");
 }
 } while (choice != 5);
 }

static void showBalance(double balance) {
 System.out.println("Current balance: $" + balance);
 }

static double deposit(Scanner scanner, double balance, String[] transactions, int txCount) {
 System.out.print("Enter amount to deposit: ");
if (scanner.hasNextDouble()) {
double amount = scanner.nextDouble();
 scanner.nextLine();
if (amount > 0) {
 balance += amount;
 System.out.println("Successfully deposited $" + amount);
addTransaction(transactions, "Deposit: +$" + amount);
 } else {
 System.out.println("Deposits must be positive.");
 }
 } else {
 System.out.println("Invalid amount.");
 scanner.nextLine();
 }
return balance;
 }

static double withdraw(Scanner scanner, double balance, String[] transactions, int txCount) {
 System.out.print("Enter amount to withdraw: ");
if (scanner.hasNextDouble()) {
double amount = scanner.nextDouble();
 scanner.nextLine();
if (amount % 10 != 0) {
 System.out.println("Amounts must be multiples of 10.");
 } else if (amount > balance) {
 System.out.println("Insufficient funds. Exceeds current balance.");
 } else if (amount <= 0) {
 System.out.println("Amount must be greater than zero.");
 } else {
 balance -= amount;
 System.out.println("Successfully withdrew $" + amount);
addTransaction(transactions, "Withdrawal: -$" + amount);
 }
 } else {
 System.out.println("Invalid amount.");
 scanner.nextLine();
 }
return balance;
 }

static void showMiniStatement(String[] transactions, int txCount) {
 System.out.println("=== Mini-Statement (Last transactions) ===");
if (txCount == 0) {
 System.out.println("No transactions yet.");
return;
 }
int displayed = 0;
for (int i = 4; i >= 0 && displayed < txCount; i--) {
if (transactions[i] != null) {
 System.out.println("- " + transactions[i]);
 displayed++;
 }
 }
 }

static void addTransaction(String[] transactions, String record) {
if (transactions[4] != null) {
for (int i = 0; i < 4; i++) {
 transactions[i] = transactions[i + 1];
 }
 transactions[4] = record;
 } else {
for (int i = 0; i < transactions.length; i++) {
if (transactions[i] == null) {
 transactions[i] = record;
break;
 }
 }
 }
 }
}