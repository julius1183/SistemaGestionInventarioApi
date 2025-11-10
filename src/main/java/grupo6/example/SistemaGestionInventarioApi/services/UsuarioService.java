package grupo6.example.SistemaGestionInventarioApi.services;


import java.util.ArrayList;
import grupo6.example.SistemaGestionInventarioApi.models.UsuarioModel;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import grupo6.example.SistemaGestionInventarioApi.repositories.IUsuarioRepositories;

@Service

public class UsuarioService {
    @Autowired
IUsuarioRepositories usuarioRepository;

//GET
    
    public ArrayList<UsuarioModel> getUsuario() {
        return  (ArrayList<UsuarioModel>) usuarioRepository.findAll();

    }

//POST
    public UsuarioModel saveUsuario(UsuarioModel usuario) {
        return usuarioRepository.save(usuario);
    }

    //GET BY ID
    public UsuarioModel getUsuarioById(Long id)
    {
        return usuarioRepository.findById(id).orElse( null);

    }

    //UPDATE
    public UsuarioModel updateUsuario(UsuarioModel usuario, Long id) {
        UsuarioModel usuarioExistente = usuarioRepository.findById(id).orElse(null);
        if (usuarioExistente != null) {
            usuarioExistente.setNombre(usuario.getNombre());
            usuarioExistente.setDireccion(usuario.getDireccion());
            usuarioExistente.setContacto(usuario.getContacto());
            return usuarioRepository.save(usuarioExistente);
        } else {
            return null;
        }


        //DELETE
        public String deleteUsuario(Long id) {
            try {usuarioRepository.deleteById(id);
                return "Usuario eliminado correctamente";
            } catch (Exception e) {
                return "Error al eliminar el usuario";
            }
    }
}
