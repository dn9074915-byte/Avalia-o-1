
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double celsius;
        double fahrenheit;
        double kelvin;

        System.out.println("Digite a temperatura em Celsius:");
        celsius = entrada.nextDouble();

        fahrenheit = (celsius * 9/5) + 32;
        kelvin = celsius + 273.15;

        System.out.println("Temperatura em Celsius: " + celsius + " °C");
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Temperatura em Kelvin: " + kelvin + " K");
    }
}