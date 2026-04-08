package ejercicios;
import ejercicios.tienda;


public class main {
    public static void main(String[] args) {
        
        tienda miTienda = new tienda();

        producto p1 = new producto("carro", 110,10);
        producto p2 = new producto("moto", 220, 10);
        producto p3 = new producto("bote", 220, 110);
        
        miTienda.agregarProducto(p1);
        miTienda.agregarProducto(p2);
        miTienda.agregarProducto(p3);

        cliente miCliente = new cliente("Jose", 50);

        System.out.println(miCliente.presentarse());

        miTienda.mostrarInventario();

        producto encontrado = miTienda.buscarProducto("carro");

        if (encontrado !=null) {
            encontrado.aplicarDescuento(15);
            System.out.println("Descuento aplicado");
            System.out.println(encontrado.describir());
        } else{
            System.out.println("Producto sin descuento");
        }

        boolean exito = miTienda.comprarProducto("moto", 2);
        
        if (exito) {
            System.out.println("Compra Exitosa");
            miTienda.mostrarInventario();
        }else{
            System.out.println("Error en Compra");
            miTienda.mostrarInventario();
        }
        



      


    }
}
