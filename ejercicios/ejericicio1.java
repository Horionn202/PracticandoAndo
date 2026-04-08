package ejercicios;

public class ejericicio1 {

    public static void main(String[] args) {
        String nombre = "Rafael";
        int edad = 22;
        double promedio = 18;
        boolean aprobado = true;

        System.out.println(nombre);
        System.out.println(edad);
        System.out.println(promedio);
        System.out.println(aprobado);
        System.out.println(Saludar(nombre));
    }

    public static String Saludar(String nombre){
        return "hola, " + nombre;
       
    }
}

