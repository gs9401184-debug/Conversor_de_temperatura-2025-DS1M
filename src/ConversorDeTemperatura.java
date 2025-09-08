import java.util.Scanner;

public class ConversorDeTemperatura {
    Scanner leitor= new Scanner(System.in);

    double celsius;
    double kelvin;
    double fahrenheit;

    public void obterDados(){
        System.out.println("Digite a temperatura em Celsius: ");
        celsius = leitor.nextDouble();

        exibirReultados();
    }
    public void converterTemperatura(){
        //calcular em Fahrenheit.
        fahrenheit = (celsius * 9/5) + 32;

        ///calcular em Kelvin.
        kelvin = celsius + 273.15;
    }
    public void exibirReultados(){
        converterTemperatura();
        System.out.println("======================");
        System.out.println(" R E S U L T A D O ");
        System.out.println(celsius + "°C equivalem a:");
        System.out.println(fahrenheit + "°F (Fahrenheit)");
        System.out.println(kelvin + "K (Kelvin)");
        System.out.println("======================");

    }
}
