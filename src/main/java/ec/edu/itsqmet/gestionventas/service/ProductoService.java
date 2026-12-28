package ec.edu.itsqmet.gestionventas.service;

import ec.edu.itsqmet.gestionventas.model.Producto;
import ec.edu.itsqmet.gestionventas.repository.DetalleVentaRepository;
import ec.edu.itsqmet.gestionventas.repository.ProductoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repositorio;
    private final DetalleVentaRepository detalleVentaRepositorio;

    public ProductoService(ProductoRepository repositorio, DetalleVentaRepository detalleVentaRepositorio) {
        this.repositorio = repositorio;
        this.detalleVentaRepositorio = detalleVentaRepositorio;
    }

    public List<Producto> listar(String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return repositorio.findAll(Sort.by("nombre"));
        }
        return repositorio.findByCodigoContainingIgnoreCaseOrNombreContainingIgnoreCase(filtro, filtro);
    }

    public List<Producto> listarActivos() {
        return repositorio.findByActivoTrueOrderByNombreAsc();
    }

    public Optional<Producto> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    public Producto guardar(Producto producto) {
        return repositorio.save(producto);
    }

    public void eliminar(Long id) {
        if (detalleVentaRepositorio.existsByProductoId(id)) {
            throw new ReglaNegocioException("No se puede eliminar: el producto ya fue vendido (se puede desactivar)");
        }
        repositorio.deleteById(id);
    }

    public boolean codigoDuplicado(Producto producto) {
        return repositorio.findByCodigo(producto.getCodigo())
                .filter(existente -> !existente.getId().equals(producto.getId()))
                .isPresent();
    }

    public long contar() {
        return repositorio.count();
    }
}