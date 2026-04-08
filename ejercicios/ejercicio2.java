package ejercicios;

public class ejercicio2 {
    public static void main(String[] args) {
        int nota = 94;

        System.out.println(calificar(nota));

        for (int i = 1; i <=10; i++){
            System.out.println(i);
        }

        for (int i = 1; i<=20; i++){
            if (i %2 == 0) {
                System.out.println(i);
            }
        }
    }


    public static String calificar(int nota){
        if (nota>= 90 ) {
            return "Excelente";
        } else if (nota >= 70) {
          return "Aprobado";
        } else{
            return "Desaprobado";
        }
    }
}
