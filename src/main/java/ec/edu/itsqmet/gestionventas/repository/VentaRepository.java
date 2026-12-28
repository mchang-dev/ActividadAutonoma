package ec.edu.itsqmet.gestionventas.repository;

import ec.edu.itsqmet.gestionventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public interface VentaRepository extends JpaRepository<Venta, Long> {
    Optional<Venta> findByNumeroFactura(String numeroFactura);

    List<Venta> findAllByOrderByFechaDescIdDesc();

    List<Venta> findByNumeroFacturaContainingOrClienteApellidosContainingIgnoreCaseOrClienteCedulaContaining(
            String numeroFactura, String apellidos, String cedula);

    List<Venta> findByFechaBetweenOrderByFechaAscIdAsc(LocalDate desde, LocalDate hasta);

    boolean existsByClienteId(Long clienteId);
}
