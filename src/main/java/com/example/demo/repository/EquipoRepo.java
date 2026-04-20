interface EquipoRepo extends JpaRepository<Equipo, Long> {
    List<Equipo> findByNombreContainingAndDisponibleTrue(String nombre);
}