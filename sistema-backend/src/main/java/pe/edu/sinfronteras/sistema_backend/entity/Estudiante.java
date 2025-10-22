package pe.edu.sinfronteras.sistema_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estudiantes")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Estudiante extends Persona{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEstudiante;

    private String curso;
    private String grado;
}
