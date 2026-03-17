public class Libro extends Material implements Prestable {

    private String autor;

    public Libro(String id, String titulo, String autor) {
        super(id, titulo);
        this.autor = autor;
    }

    @Override
    public void prestar() throws MaterialNoDisponibleException {

        if(prestado){
            throw new MaterialNoDisponibleException("El libro ya está prestado");
        }

        prestado = true;
    }

    @Override
    public void devolver() {
        prestado = false;
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }
}
