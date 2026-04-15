
public class CuentaAhorros extends Cuenta{
    
    double tasaInteres;
    public CuentaAhorros(String titular, int numeroCuenta,double saldo,double tasaInteres){
        super(titular, numeroCuenta, saldo);
        this.tasaInteres = tasaInteres;
    }


    public double aplicarInteres(double tasainteres){
        return saldo += tasainteres;
    }

    public String obtenerInfo(){
        return super.obtenerInfo() + "el interes es " + tasaInteres;
    }
    
}
