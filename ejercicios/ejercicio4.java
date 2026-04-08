package ejercicios;


public class ejercicio4 {
    public static void main(String[] args) {
        producto p1 = new producto("laptop", 12.00, 4);
        producto p2 = new producto("mouse", 23, 44);

        System.out.println(p1.describir());
       p2.aplicarDescuento(10);
       System.out.println(p2.describir());
    }
}
