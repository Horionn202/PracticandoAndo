package ejercicios;
import java.util.ArrayList;
import ejercicios.producto;
public class tienda {
    ArrayList<producto> inventario = new ArrayList<>();
    
    public tienda(){

    }

    public  boolean agregarProducto(producto p){
        if (p != null) {
            inventario.add(p);
            return true;
        }
         return false;
    }

    public void mostrarInventario(){
        for(int i = 0; i < inventario.size(); i++){
            System.out.println(inventario.get(i).describir());
        }
    }

    public producto buscarProducto(String nombre){
        for(int i = 0; i < inventario.size(); i++){
            if (inventario.get(i).nombre.equals(nombre)) {
                return inventario.get(i);
            }
        }
        return null;
    }

    public boolean comprarProducto( String nombre, int cantidad){

        producto encontrado = buscarProducto(nombre);

        if (encontrado == null) {
            return false;
        }

        if (encontrado.stock < cantidad) {
            return false;
        }

        encontrado.stock -= cantidad;

        return true;

    }

    
    
    
}
