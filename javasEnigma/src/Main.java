import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the first number: ");
//        int number1 = sc.nextInt();
//        System.out.println("Enter The second number: ");
//        int number2 = sc.nextInt();
//        int sum = number1 + number2;
//        System.out.println("The sum is: "+sum);
//        int diff = number1 - number2;
//        System.out.println("The difference is: "+ diff);
//        int mult = number1 * number2;
//        System.out.println("The mult is: "+ mult);
//        if (number2 != 0){
//            int div = number1 / number2;
//            System.out.println("The division is: " + div);
//        }
//        else
//            System.out.println("Division bye zero is not possible");
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a string: ");
//        String input = sc.nextLine().toLowerCase();
//
//        int vowels = 0;
//        int consonants = 0;
//
//        for (int i = 0; i < input.length(); i++){
//            char ch = input.charAt(i);
//            if(Character.isLetter(ch)){
//                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//                    vowels++;
//                }
//                else {
//                    consonants++;
//                }
//            }
//        }
//        System.out.println("Number of vowels: " + vowels);
//        System.out.println("Number of consonants: "+ consonants);

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter temperature in fahrenheit: ");
//        double fahrenheit = sc.nextDouble();
//        double celsius = (fahrenheit - 32)* 5/9;
//        System.out.println("Temperature in celsius is: " + celsius);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();
        System.out.println("Enter the third number: ");
        int c = sc.nextInt();
        int maxnumber = max(a, b, c);
        System.out.println("The maximum number is "+ maxnumber);

        }
    public static int max(int a, int b, int c){
        if(a>b && a>c){
            return a;
        }
        else if(b>a && b>c){
            return b;
        }
        else{
            return c;
        }
    }
    }