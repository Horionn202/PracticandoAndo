package ejercicios;

public class cliente {
    String nombre;
    int edad;
    public cliente(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public String presentarse(){
        return "Nombre: " + nombre + ",Edad:" + edad;
    }
}

