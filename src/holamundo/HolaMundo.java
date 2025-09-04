package holamundo;
import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Ejercicio 2
        System.out.print("¡Hola, Java!");
        
        // Ejercicio 3
        String nombre = "José";
        int edad = 20;
        double altura = 1.75;
        boolean estudiante = true;
        System.out.print("\nNombre: " + nombre);
        System.out.print("\nEdad: " + String.valueOf(edad));
        System.out.print("\nAltura: " + String.valueOf(altura));
        System.out.print("\nEs estudiante: " + String.valueOf(estudiante) + "\n");
        
        // Ejercicio 4
        int valorEdad;
        String valorNombre;

        System.out.print("\nIngrese edad: ");
        valorEdad = Integer.parseInt(input.nextLine());

        System.out.print("Ingrese nombre: ");
        valorNombre = input.nextLine();

        System.out.println("La edad ingresada es " + valorEdad + " y el nombre es " + valorNombre);
        
        // Ejercicio 5
        int num1, num2;
        
        System.out.print("\nIngrese numero 1: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese numero 2: ");
        num2 = Integer.parseInt(input.nextLine());
        
        System.out.print("\nResultados");
        System.out.print("\n" + num1 + " + " + num2 + " = " + String.valueOf(num1+num2));
        System.out.print("\n" + num1 + " - " + num2 + " = " + String.valueOf(num1-num2));
        System.out.print("\n" + num1 + " * " + num2 + " = " + String.valueOf(num1*num2));
        System.out.print("\n" + num1 + " / " + num2 + " = " + String.valueOf(num1/num2) + "\n");
        
        // Ejercicio 6
        System.out.println("\nNombre: Juan Pérez");
        System.out.println("\nEdad: 30 años");
        System.out.println("\nDirección: \"Calle Falsa 123\"\n");
        
        // Ejercicio 7
        /*Analiza el siguiente código y responde: ¿Cuáles son expresiones y cuáles son
        instrucciones? Explica la diferencia en un breve párrafo.*/
        int x = 10; // Línea 1
        x = x + 5; // Línea 2 
        System.out.println(x); // Instrucción
        // Las 3 líneas son instrucciónes, ya que cada una realiza una acción o cambio sobre el código. Las expresiones que podemos ver son por ejemplo el calculo (x+5), la asignación de valor a x(10) y el uso de x sobre el print.
        
        // Ejercicio 8
        int numUno, numDos, resultado;
        double resultado2;
        
        System.out.print("\nIngrese numero 1: ");
        numUno = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese numero 2: ");
        numDos = Integer.parseInt(input.nextLine());
        
        resultado = numUno/numDos;
        resultado2 = (double) numUno/numDos;
        
        System.out.print("\nResultado con int: ");
        System.out.println("\n" + numUno + "/" + numDos + " = " + String.valueOf(resultado) + "\n");
        System.out.print("Resultado con double: ");
        System.out.println("\n" + numUno + "/" + numDos + " = " + String.valueOf(resultado2) + "\n");
        
        // Ejercicio 9
        System.out.print("Ingresa tu nombre: ");
        String name = input.nextLine();
        System.out.println("Hola, " + name);
        //Da error de incopatibilidad, ya que la función propia de Scanner llamada nextInt retorna un valor de tipo entero(int) y la variable nombre es de tipo String. La solución es utilizar la función nextLine ya que retorna un String y lo que buscamos es obtener un nombre.
        
        // Ejercicio 10
        int a = 5;
        int b = 2;
        int result = a / b;
        System.out.println("Resultado: " + result);
    }
}
