
public class Cuenta {
    
    String titular;
    int numeroCuenta;
    double saldo;



    public Cuenta(String titular, int numeroCuenta, double saldo ){
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public boolean depositar(double monto){

        if (monto <= 0) {
            return false;
        }else{
            saldo += monto;
            return true;
        }

        
        
    }

    public boolean retiro(double monto){
        
        if (monto > saldo || monto <= 0 ) {
            
            return false;
        }else{
            saldo -= monto;
            return true;
        }
        
    }

    public String obtenerInfo(){
        return "Titular " + titular  + " Cuenta: " + " Saldo: " + saldo;
    }

}
