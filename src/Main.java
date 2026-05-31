import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese un número");
        int numeroEntrada = entrada.nextInt();


        conteo();
        tablaDeMultiplicar(numeroEntrada);
        adivinanza(entrada);

        entrada.close();

    }

    public static void conteo(){
        System.out.println("Conteo de 1 al 10");
        for(int i =1; i <=10; i++){
            System.out.println("Número : "+i);
        }
    }

    public static void tablaDeMultiplicar(int numero){
        System.out.println("Tabla de multiplicar del "+numero);
        int sumatoria =0;
        for(int i=1; i<=10; i++){
            System.out.println(numero+" * "+i+" = "+numero*i);
            sumatoria+=numero*i;
        }
        System.out.println("La sumatoria es : "+sumatoria);
    }

    public static void adivinanza(Scanner entrada){
        int numero=0;
        while(numero != 5){
            System.out.println("Ingresa un numero del 1 al 10");
            numero = entrada.nextInt();
            if(numero < 1  || numero >10){
                System.out.println("El valor debe ser entre 1 y 10");
            }
        }
        System.out.println("¡Correcto!");
    }




}