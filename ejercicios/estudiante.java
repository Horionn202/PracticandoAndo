package ejercicios;

import java.util.ArrayList;

public class estudiante {
    
    String nombre;
    int codigo;
    ArrayList<Double> notas;

    public estudiante(String nombre, int codigo){
        this.nombre = nombre;
        this.codigo = codigo;
        this.notas = new ArrayList<>();
    }

    public boolean agregarNotas(Double n){
        if (n != null) {
            notas.add(n);
            return true;
        } return false;
    }

    public double  calcularPromedio(){
        if (notas.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;

        for (Double nota : notas){
            suma +=nota;
        }
        return suma / notas.size();
    }

    public String obtenerEstado(){
        if (calcularPromedio()>= 11) {
            return "aprobado";
        } else{
          return "desaprobado";
        }
    }

}
