package grupo6.example.SistemaGestionInventarioApi.models;

import jakarta.persistence.*;


@Entity
@Table(name = "usuarios")
public class UsuarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;
    
    
    @Column(name = "contactio", nullable = false, length = 100)
    private String contacto;


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getDireccion() {
        return direccion;
    }


    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


    public String getContacto() {
        return contacto;
    }


    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    // Getters y Setters

}
