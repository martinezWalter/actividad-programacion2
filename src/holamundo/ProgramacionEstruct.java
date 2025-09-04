package holamundo;
import java.util.Scanner;

/**
 *
 * @author Joel_
 */
public class ProgramacionEstructurada {
    
    static double DESCUENTO_ESPECIAL = 0.10;
    
    public static void main(String[] args) {
        anioBisiesto();
    }
    
    // Ejercicio 1
    private static void anioBisiesto() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese un año: ");
        int año = scan.nextInt();

        if ((año % 4 == 0 && año % 100 != 0) || (año % 400 == 0)) {
            System.out.println("El año " + año + " es bisiesto.");
        } else {
            System.out.println("El año " + año + " no es bisiesto.");
        }
    }
    
    // Ejercicio 2
    private static void determinarNumeroMayor(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int a = scan.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int b = scan.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int c = scan.nextInt();

        int mayor = a;
        if (b > mayor) mayor = b;
        if (c > mayor) mayor = c;

        System.out.println("El mayor es: " + mayor);
    }
    
    // Ejercicio 3
    private static void clasificacionEdad() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = scan.nextInt();

        if (edad < 12) System.out.println("Sos un niño");
        else if (edad <= 17) System.out.println("Sos un adolescente");
        else if (edad <= 59) System.out.println("Sos un adulto");
        else System.out.println("Sos un adulto mayor");
    }
    
    // Ejercicio 4
    private static void calculadoraDescuento() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precio = scan.nextDouble();
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = scan.next();

        double descuento = 0;
        switch(categoria.toUpperCase()) {
            case "A": descuento = 0.10; break;
            case "B": descuento = 0.15; break;
            case "C": descuento = 0.20; break;
            default: System.out.println("Categoría inválida."); return;
        }

        double precioFinal = precio * (1 - descuento);
        System.out.println("Descuento aplicado: " + (descuento*100) + "%");
        System.out.println("Precio final: " + precioFinal);
    }
    
    // Ejercicio 5
    private static void sumaNumerosPares() {
        Scanner scan = new Scanner(System.in);
        int suma = 0;
        int num;

        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            num = scan.nextInt();
            if (num % 2 == 0) suma += num;
        } while(num != 0);

        System.out.println("La suma de los números pares es: " + suma);
    }
    
    // Ejercicio 6
    private static void contadorPosNegCeros() {
        Scanner scan = new Scanner(System.in);
        int positivos = 0, negativos = 0, ceros = 0;

        for(int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int num = scan.nextInt();
            if (num > 0) positivos++;
            else if (num < 0) negativos++;
            else ceros++;
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }
    
    // Ejercicio 7
    private static void validacionNotas() {
        Scanner scan = new Scanner(System.in);
        int nota;

        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scan.nextInt();
            if (nota < 0 || nota > 10)
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10");
        } while(nota < 0 || nota > 10);

        System.out.println("Nota guardada correctamente");
    }
    
    // Ejercicio 8
    private static void calculoPrecio() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scan.nextDouble();
        System.out.print("Ingrese el impuesto en porcentaje: ");
        double impuesto = scan.nextDouble();
        System.out.print("Ingrese el descuento en porcentaje: ");
        double descuento = scan.nextDouble();

        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        System.out.println("El precio final del producto es: " + precioFinal);
    }
    private static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        return precioBase + (precioBase * impuesto/100) - (precioBase * descuento/100);
    }
    
    // Ejercicio 9
    private static void calcularCostos() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precio = scan.nextDouble();
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scan.nextDouble();
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scan.next();

        double total = calcularTotalCompra(precio, peso, zona);
        System.out.println("El total a pagar es: " + total);
    }
    private static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) return 5 * peso;
        else return 10 * peso;
    }
    private static double calcularTotalCompra(double precioProducto, double peso, String zona) {
        double costoEnvio = calcularCostoEnvio(peso, zona);
        System.out.println("El costo de envío es: " + costoEnvio);
        return precioProducto + costoEnvio;
    }
    
    // Ejercicio 10
    private static void actualizacionStock() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scan.nextInt();
        System.out.print("Ingrese la cantidad vendida: ");
        int vendida = scan.nextInt();
        System.out.print("Ingrese la cantidad recibida: ");
        int recibida = scan.nextInt();

        int nuevoStock = actualizarStock(stockActual, vendida, recibida);
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
    }
    private static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }
    
    // Ejercicio 11
    private static void calculoDescuento() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precio = scan.nextDouble();
        calcularDescuentoEspecial(precio);
    }
    private static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
    
    // Ejercicio 12
    private static void modificacionArrayPrecios() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        for(double p : precios) System.out.println("Precio: $" + p);

        precios[2] = 129.99;

        System.out.println("Precios modificados:");
        for(double p : precios) System.out.println("Precio: $" + p);
    }
    
    // Ejercicio 13
    private static void impresiónRecursivaArrays() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        imprimirArray(precios, 0);

        precios[2] = 129.99;

        System.out.println("Precios modificados:");
        imprimirArray(precios, 0);
    }
    private static void imprimirArray(double[] arr, int indice) {
        if(indice == arr.length) return;
        System.out.println("Precio: $" + arr[indice]);
        imprimirArray(arr, indice + 1);
    }
}
