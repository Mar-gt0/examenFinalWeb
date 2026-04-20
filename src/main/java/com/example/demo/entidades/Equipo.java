
@Entity
class Equipo {
    @Id @GeneratedValue
    public Long id;
    public String nombre;
    public String tipo; // LAPTOP, TABLET, etc
    public boolean disponible;
}