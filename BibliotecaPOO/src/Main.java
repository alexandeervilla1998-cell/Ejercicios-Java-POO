
public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario(22, "Pedro", 1);

        Libro libro = new Libro("Java", "pedrinho", true);

        Prestamo prestamo = new Prestamo(usuario, libro);

        BibliotecaService servicio = new BibliotecaServicelmpl();

        servicio.gestionarPrestamo(prestamo);
        prestamo.mostrarPrestamo();

        prestamo.devolverLibro();
        prestamo.mostrarPrestamo();
        }
    }
