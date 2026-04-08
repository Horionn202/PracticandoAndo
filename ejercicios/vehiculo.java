package ejercicios;

public class vehiculo {
    String marca;
    int velocidadMaxima;

    public vehiculo(String marca, int velocidadMaxima){
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String describir(){
        return "marca " + marca + ", velocidad Maxima: " + velocidadMaxima;
    }
}
