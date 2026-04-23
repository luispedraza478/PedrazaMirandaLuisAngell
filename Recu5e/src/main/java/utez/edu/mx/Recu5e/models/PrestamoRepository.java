package utez.edu.mx.Recu5e.models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository <BeanPrestamo, Integer> {
    List<BeanPrestamo>findByUsuario(BeanUsuario usuario);
}
