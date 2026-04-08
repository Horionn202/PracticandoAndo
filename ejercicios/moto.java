package ejercicios;

public class moto extends vehiculo {
    boolean  tieneSidecar;

    public moto(String marca, int velocidadMaxima, boolean tieneSidecar){
        super(marca, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }

    
    public String describir(){
        return "marca " + marca + ", velocidad Maxima: " + velocidadMaxima + ", tiene sidecar " + tieneSidecar;
    }
    
}
