package ejercicios;

public class auto extends vehiculo {
    int numeroPuertas;

    public auto(String marca, int velocidadMaxima, int numeroPuertas){
        super(marca, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }

    public String describir(){
        return "marca " + marca + ", velocidad Maxima: " + velocidadMaxima + ", numero de puertas: " + numeroPuertas;
    }
    
}
