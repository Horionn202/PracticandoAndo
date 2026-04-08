package ejercicios;

public class EjercicioHerencia {
    public static void main(String[] args) {
        vehiculo auto = new auto("kia", 180, 4);
        vehiculo moto = new moto("Nexus", 125, true);
        
        System.out.println(auto.describir());
        System.out.println(moto.describir());
    }
}
