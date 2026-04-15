import java.util.ArrayList;

public class Biblioteca {
    ArrayList<Libro> catalogo;

    public Biblioteca (){
        catalogo = new ArrayList<>();
    }

    public void agregarLibro(Libro l){
        catalogo.add(l);
    }

    public ArrayList<Libro> buscarPorAutor(String autor){
         ArrayList<Libro> resultado = new ArrayList<>();

         for (Libro libro : catalogo){
            if (libro.autor.equals(autor)) {
                resultado.add(libro);
            }
         }
         return resultado;
    }

    public void listarDisponibles(){
        for (Libro libro : catalogo){
            if (libro.disponible) {
                System.out.println(libro.obtenerInfo());   
            }
        }
    }

    public boolean prestarLibro(String titulo){
        for (Libro libro : catalogo){
            if(libro.titulo !=null && libro.titulo.equals(titulo)){
                if (libro.disponible) {
                    libro.disponible = false;
                    return true;
                }
                return false;
            }
        }
        return false;
    }


}


