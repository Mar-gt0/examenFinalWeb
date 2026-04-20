interface PrestamoRepo extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByUsuarioAndEstadoIn(Usuario u, List<String> estados);
}