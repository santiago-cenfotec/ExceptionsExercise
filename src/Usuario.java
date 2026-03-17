import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int id;
    private String nombre;
    private List<Material> prestamos;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void prestarMaterial(Material m) throws MaximoPrestamosException {

        if(prestamos.size() >= 3){
            throw new MaximoPrestamosException("El usuario alcanzó el máximo de préstamos");
        }

        prestamos.add(m);
    }

    public void devolverMaterial(Material m) {
        prestamos.remove(m);
    }

    public int cantidadPrestamos() {
        return prestamos.size();
    }
}