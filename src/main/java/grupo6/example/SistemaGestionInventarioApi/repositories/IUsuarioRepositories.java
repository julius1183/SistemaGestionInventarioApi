package grupo6.example.SistemaGestionInventarioApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import grupo6.example.SistemaGestionInventarioApi.models.UsuarioModel;
@Repository
public interface IUsuarioRepositories extends JpaRepository<UsuarioModel, Long> {

}
