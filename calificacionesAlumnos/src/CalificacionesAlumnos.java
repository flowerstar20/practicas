import java.util.Scanner;

public class CalificacionesAlumnos {

    public static void CalificacionesAlumnos(String[] args) {
        int[] notas = capturarCalificaciones();
        mostrarCalificaciones(notas);
        
        int apr = contarAprobados(notas);
        int rep = contarReprobados(notas);
        
        System.out.println("Alumnos aprobados: " + apr);
        System.out.println("Alumnos reprobados: " + rep);
    }

    // captura las 10 calificaciones
    public static int[] capturarCalificaciones() {
        Scanner teclado = new Scanner(System.in);
        int[] califs = new int[10];
        
        for(int i=0; i<10; i++) {
            int c;
            do {
                System.out.print("Captura la calificacion del alumno " + (i+1) + ": ");
                c = teclado.nextInt();
                
                // solo valida que no sea negativa (se me olvido el >100)
                if(c < 0) {
                    System.out.println("Esa calificacion no es valida, vuelve a intentar");
                }
            } while(c < 0);   // aqui no checa si es mayor a 100
            
            califs[i] = c;
        }
        
        return califs;
    }

    public static void mostrarCalificaciones(int[] arr) {
        System.out.println("\nCalificaciones capturadas:");
        // empecé desde 1 y me equivoqué un poco con el índice
        for(int i = 1; i <= arr.length; i++) {
            System.out.println("Alumno " + i + ": " + arr[i-1]);
        }
        System.out.println();
    }

    public static int contarAprobados(int[] califs) {
        int contador = 0;
        for(int i=0; i<califs.length; i++) {
            // puse >70 en vez de >=70 (el 70 lo cuenta como reprobado)
            if(califs[i] > 70)
                contador++;
        }
        return contador;
    }

    public static int contarReprobados(int[] califs) {
        int cont = 0;
        for(int i = 0; i < califs.length; i++) {
            if(califs[i] < 70) {
                cont = cont + 1;
            }
        }
        return cont;
    }
}