public class BibliotecaServicelmpl implements BibliotecaService {

    @Override
    public void gestionarPrestamo(Prestamo prestamo) {

        if (prestamo.getLibro().isDisponible()) {
            System.out.println("Prestando libro...");
            prestamo.prestarLibro();
        } else {
            System.out.println("El libro no está disponible");
        }
    }
}