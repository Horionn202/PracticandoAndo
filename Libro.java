public class Libro {
    String titulo;
    String autor;
    int anio;
    boolean disponible;

    public Libro(String titulo, String autor, int anio, boolean disponible){
        this.titulo = titulo;
        this.autor  = autor;
        this.anio = anio;
        this.disponible = disponible;
    }

    public boolean prestar(){
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    public void devolver(){
        disponible = true;
    }

    public String obtenerInfo(){
        return "[Titulo]" + titulo + " [Autor] " + autor + " [Anio] " 
        + anio + " | " + "disponible" + disponible;
    }

    
}
