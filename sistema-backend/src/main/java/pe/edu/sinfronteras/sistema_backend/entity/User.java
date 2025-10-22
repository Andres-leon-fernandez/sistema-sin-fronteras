package pe.edu.sinfronteras.sistema_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.sinfronteras.sistema_backend.entity.enums.UserRol;

@Entity
@Table(name = "usuarios")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long idUser;

    @Column(name = "codigo_usurario",length = 15,unique = true,nullable = false)
    private String codigoUsuario;

    @Column(name = "contraseña",length = 50)
    private  String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol_usuario",nullable = false)
    private UserRol userRol;
}
