import java.util.Scanner;
public  class Main {
    public static void menu(){
        System.out.println("elige una opcion");
        System.out.println("1.sumar");
        System.out.println("2.Restar");
        System.out.println("3.Multiplicar");
        System.out.println("4.Dividir");
        System.out.println("5.salir de el programa");
    }
    public static int sumar(int a,int b){
        return a + b;
    }
    public static int restar(int a,int b){
        return a - b;
    }
    public static int multiplicar(int a,int b){
        return a * b;
    }
    public static int Dividir(int a,int b){
        return a / b;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        menu();
        System.out.println("Ingrese una opcion");
        int opcion = sc.nextInt();
        if (opcion == 1){
        System.out.println("ingrese el primer numero");
        int primer_numero = sc.nextInt();
        System.out.println("Ingrese la segunda opcion");
        int segundo_numero = sc.nextInt();
        int suma = sumar(primer_numero,segundo_numero);
        System.out.println("El resultado es " +suma);
        } else if (opcion == 2){
            System.out.println("ingrese el primer numero");
            int primer_numero = sc.nextInt();
            System.out.println("ingrese el segundo numero");
            int segundo_numero = sc.nextInt();
            int resta = restar(primer_numero,segundo_numero);
            System.out.println("El resultado es " +resta);

        } else if (opcion == 3){
            System.out.println("ingrese el primer numero");
            int primer_numero = sc.nextInt();
            System.out.println("ingrese el segundo numero");
            int segundo_numero = sc.nextInt();
            int multiplicacion = multiplicar(primer_numero,segundo_numero);
            System.out.println("El resultado es " + multiplicacion);
        } else if (opcion == 4) {
            System.out.println("ingrese el primer numero");
            int primer_numero = sc.nextInt();
            System.out.println("ingrese el segundo numero");
            int segundo_numero = sc.nextInt();
            int division = Dividir(primer_numero,segundo_numero);
            System.out.println("El resultado es " + division);

        }
        else {
            System.out.println("Saliendo ...");
        }

    }


    }
