public class Revista extends Material implements Prestable {

    private int numero;

    public Revista(String id, String titulo, int numero) {
        super(id, titulo);
        this.numero = numero;
    }

    @Override
    public void prestar() throws MaterialNoDisponibleException {

        if(prestado){
            throw new MaterialNoDisponibleException("La revista ya está prestada");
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