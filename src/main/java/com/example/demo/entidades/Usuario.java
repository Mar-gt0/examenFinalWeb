@Entity
class Usuario {
    @Id @GeneratedValue
    public Long id;
    public String nombre;
    public String email;
    public String tipo; // NORMAL o ADMIN
    public boolean activo;
}