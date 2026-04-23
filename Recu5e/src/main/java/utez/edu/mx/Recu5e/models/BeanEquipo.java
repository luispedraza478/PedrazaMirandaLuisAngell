package utez.edu.mx.Recu5e.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "equipo")
@Data
@NoArgsConstructor
public class BeanEquipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String tipo;
    private boolean disponible;
}
