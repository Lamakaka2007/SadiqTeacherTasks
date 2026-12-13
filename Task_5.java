import java.util.Scanner;
class Student {
public String name = "Huseyn";
public int age = 18;
public double gpa = 97.5;
}
// yuxaridaki bizde metod kimi gedir

public class Task_5 {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
// student yazdigimiz ilk olan
Student s = new Student();
System.out.println(s.name);
System.out.println(s.age);
System.out.println(s.gpa);

// 1
String name = "Lamakaka";

int quantity = 2;

double price = 17.5;

boolean isSuperPuperProfessional = true;

System.out.println(name + "\n" + quantity + "\n" + price + "\n" + isSuperPuperProfessional);

// 2
double convertation = 7.9;
int converted = (int)convertation;
System.out.printf(String.valueOf(Math.round(convertation)));
System.out.println("\n");
System.out.println(converted);

System.out.println("\n");
//3

byte b = (byte) 130;
System.out.println(b);
// task 3.1 1
int seconds = 4000;

int hours = 4000/3600; seconds-=3600;

int minutes = 400/60; seconds -=360;

System.out.printf(hours + " hours " + minutes + " minutes " + seconds + " seconds\n");

// 3.1 - 2

System.out.println("Celsium temperaturu daxil edin: ");

double celsius = scanner.nextDouble();

double fahrenheit = celsius *9.0/5.0 + 32;

System.out.println(celsius + " soldaki celsius sagdaki farenheit " + fahrenheit);

System.out.printf("\n");

// 3.1 - 3

double result = 10 - 2 * 3 + 8 / 4 % 3;

System.out.println("Prediction - birinci motereze sonra bolme vurma ve s tehminim budurki 8/4 = 2%3= 0 -2*3 = -6 + 10 = 4 Mence 4.0 olacaq amma eslinde...cavab: " + result );

// 4.1 - 1

String email = "ada.lovelace@example.com";
System.out.println(email.substring(0 , 12));

System.out.println(email.substring(12,24));

//4.1 - 2

String poly = scanner.nextLine();

String reverse = new StringBuilder(poly).reverse().toString();

if (poly.equals(reverse)){
System.out.println("Polyndrom");
}
else {
System.out.println("Not Polyndrom");
}

//4.1 - 3

String itemName = "Coffee";
double Price = 150.50;

System.out.printf("%-12s%8.2f\n", itemName , Price);

System.out.println("%-12s%8.2f\n, Kruasan dadli");

scanner.close();
}
}