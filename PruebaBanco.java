public class PruebaBanco {
    public static void main(String[] args) {
        
        Banco miBanco = new Banco();

    

        Cuenta c1 = new Cuenta("Rafael", 24242342, 111110);
        Cuenta c2 = new Cuenta("Alberto", 9000000, 2132323);

        CuentaAhorros ca1 = new CuentaAhorros("Rafael", 24242342, 11000, 20);
        CuentaAhorros ca2 = new CuentaAhorros("Alberto", 9000000, 2132323, 30);

        c1.depositar(1000);
        c2.retiro(1000);

        miBanco.agregarCuenta(c1);
        miBanco.agregarCuenta(c2);
        miBanco.agregarCuenta(ca1);
        miBanco.agregarCuenta(ca2);

        ca1.aplicarInteres(20);
        ca2.aplicarInteres(20);
        miBanco.mostrarCuentas();

       System.out.println(miBanco.buscarCuenta(24242342).obtenerInfo()); 


    }
}
