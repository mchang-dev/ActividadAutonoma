package ec.edu.itsqmet.gestionventas.repository;

import ec.edu.itsqmet.gestionventas.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    boolean existsByProductoId(Long productoId);
}