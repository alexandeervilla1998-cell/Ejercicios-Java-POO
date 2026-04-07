public class Prestamo {

    private Usuario usuario;
    private Libro libro;

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    public void prestarLibro() {
        libro.setDisponible(false);
    }

    public void devolverLibro() {
        libro.setDisponible(true);
    }

    public void mostrarPrestamo() {
        System.out.println("---PRESTAMO---");
        System.out.println("Usuario: " + usuario.getNombre());
        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Disponible: " + libro.isDisponible());
    }

    public Libro getLibro() {
        return libro;
    }
}