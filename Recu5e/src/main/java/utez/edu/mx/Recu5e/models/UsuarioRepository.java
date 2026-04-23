package utez.edu.mx.Recu5e.models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository <BeanUsuario, Integer> {
}
