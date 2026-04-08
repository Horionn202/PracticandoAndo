package ejercicios;

public class PruebaJava {

    public static void main(String[] args) {
        estudiante alumno1 = new estudiante("Rafael", 14);
        estudiante alumno2 = new estudiante("Carlos", 1);

        alumno1.agregarNotas(10.0);
        alumno1.agregarNotas(15.5);
        alumno1.agregarNotas(16.4);

        alumno2.agregarNotas(16.0);
        alumno2.agregarNotas(13.5);
        alumno2.agregarNotas(14.4);   

        double promedio =   alumno1.calcularPromedio();
        double promedio2 = alumno2.calcularPromedio();

        String estado = alumno1.obtenerEstado();
        String estado2 = alumno2.obtenerEstado();

        System.out.println("Hola " + alumno1.nombre + "Su promedio es: " +  promedio + "por lo cual usted esta " + estado );
        System.out.println("Hola " + alumno2.nombre + " Su promedio es: " +  promedio2 + " por lo cual usted esta " + estado2 );

        


    }
    
}
