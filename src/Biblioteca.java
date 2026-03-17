import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Material> materiales;
    private List<Usuario> usuarios;

    public Biblioteca() {
        materiales = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    public void registrarMaterial(Material m){
        materiales.add(m);
    }

    public void registrarUsuario(Usuario u){
        usuarios.add(u);
    }

    public Material buscarMaterial(String id) throws MaterialNoEncontradoException {

        for(Material m : materiales){
            if(m.getId().equals(id)){
                return m;
            }
        }

        throw new MaterialNoEncontradoException("Material no encontrado");
    }

    public Usuario buscarUsuario(int id) throws UsuarioNoEncontradoException {

        for(Usuario u : usuarios){
            if(u.getId() == id){
                return u;
            }
        }

        throw new UsuarioNoEncontradoException("Usuario no encontrado");
    }

    public void prestarMaterial(int usuarioId, String materialId)
            throws UsuarioNoEncontradoException,
            MaterialNoEncontradoException,
            MaterialNoDisponibleException,
            MaximoPrestamosException {

        Usuario u = buscarUsuario(usuarioId);
        Material m = buscarMaterial(materialId);

        if(m.estaPrestado()){
            throw new MaterialNoDisponibleException("Material ya prestado");
        }

        ((Prestable)m).prestar();
        u.prestarMaterial(m);
    }

    public void devolverMaterial(int usuarioId, String materialId)
            throws UsuarioNoEncontradoException,
            MaterialNoEncontradoException {

        Usuario u = buscarUsuario(usuarioId);
        Material m = buscarMaterial(materialId);

        ((Prestable)m).devolver();
        u.devolverMaterial(m);
    }
}