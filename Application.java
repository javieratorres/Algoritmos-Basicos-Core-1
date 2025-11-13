import clases.Algoritmos;

public class Application {
    public static void main(String[] args) {
        int numero1 = 4;
        int numero2 = 7;
        int numero3 = 11;
        String palabra = "Javiera";

        System.out.println("¿Estos numeros son pares?");
        System.out.println(numero1 + " es par? " + Algoritmos.esPar(numero1));
        System.out.println(numero2 + " es par? " + Algoritmos.esPar(numero2));


        
        System.out.println("¿Estos numeros son primos?");
        System.out.println(numero1 + " es primo? " + Algoritmos.esPrimo(numero1));
        System.out.println(numero3 + " es primo? " + Algoritmos.esPrimo(numero3));

        System.out.println("¿Como se veria esta palabra en reversa?");
        System.out.println("Original: " + palabra + " Reversa: " + Algoritmos.stringEnReversa(palabra));

        System.out.println("PALINDROMO");
        System.out.println(Algoritmos.esPalindromo("ana"));
        System.out.println(Algoritmos.esPalindromo("ane")); 

        Algoritmos.secuenciaFizzBuzz(15);

    }
}


