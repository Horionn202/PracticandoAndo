import java.util.ArrayList;

public class PruebaBiblioteca {

    public static void main(String[] args) {
        Biblioteca miBiblioteca = new Biblioteca();

        Libro l1 = new Libro("test", "Jorge", 3, true);
        Libro l2 = new Libro("test2", "Jorge2", 3, false);
        Libro l3 = new Libro("test3", "Jorge3", 3, true);
        Libro l4 = new Libro("test4", "Jorge4", 3, false);

        miBiblioteca.agregarLibro(l1);
        miBiblioteca.agregarLibro(l2);
        miBiblioteca.agregarLibro(l3);
        miBiblioteca.agregarLibro(l4);

        miBiblioteca.prestarLibro("test");
        miBiblioteca.prestarLibro("test3");

        miBiblioteca.listarDisponibles();

        ArrayList<Libro> encontrado = miBiblioteca.buscarPorAutor("Jorge");
        for(Libro libro : encontrado){
            System.out.println(libro.obtenerInfo());
        }

        System.out.println(miBiblioteca.prestarLibro("test"));



    }
}   
