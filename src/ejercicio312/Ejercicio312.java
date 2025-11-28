package ejercicio312;

/**
 * Ejercicio 3.12
 * fecha de entrega: 27/11/2025
 * @author Emmanuel Ponce Humildad
 */
public class Ejercicio312 
{
    
    // devuelve el cuadrado de un numero ENTERO
    public static int cuadrado(int num)
    {
        return num * num;
    }

    // devuelve el cuadrado de un numero DOUBLE
    public static double cuadrado(double num)
    {
        return num * num;
    }

    public static void main(String[] args) 
    {
        
        //probamos su funcionamiento
        int numInt = 9;
        double numDouble = 4.5;

        System.out.println("El cuadrado de " + numInt + " es: " + cuadrado(numInt));
        System.out.println("El cuadrado de " + numDouble + " es: " + cuadrado(numDouble));
    }

}
