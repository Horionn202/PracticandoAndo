package ejercicios;

public class producto {

        String nombre ;
        double precio ;
        int stock ;

        public producto(String nombre, double precio, int stock){
            this.nombre = nombre ;
            this.precio = precio;
            this.stock = stock;
        }

        public String describir(){
            return "Producto: " + nombre + ", Precio: " + precio + ", Stock: " + stock;
        }

        public void aplicarDescuento( double porcentaje){
            this.precio = this.precio - (porcentaje * this.precio / 100);
        }

}
