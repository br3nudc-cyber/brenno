import  java.util.Scanner;
public class conversao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Entrada da temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius:");
        double celsius = scanner.nextDouble();
        //Conversão para Fahrenheit
        double fahrenheit = (celsius * 9/5)+ 32;
        double Kelvin = celsius + 273.15;
        //Saida
        System.out.println("\n Resultado");
        System.out.printf ("Temperatura em Celsius: %.2f%n °C%n", celsius);
        System.out.printf ("Temperatura em Fahrenheit: %.2f%n °F%n",fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f%n °K%n",Kelvin);
        scanner.close();
    }
}
