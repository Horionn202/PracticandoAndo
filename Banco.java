import java.util.ArrayList;

public class Banco {

    ArrayList<Cuenta>cuentas;

    public Banco(){
        cuentas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta c){
        cuentas.add(c);
    }

    public Cuenta buscarCuenta(int numeroCuenta){
        for(Cuenta cuenta : cuentas){
            if(cuenta.numeroCuenta == numeroCuenta){
                return cuenta;
            }
        }
        return null;
    }

    public void mostrarCuentas(){
        for (Cuenta cuenta : cuentas){
            System.out.println(cuenta.obtenerInfo());
        }
    }



}
