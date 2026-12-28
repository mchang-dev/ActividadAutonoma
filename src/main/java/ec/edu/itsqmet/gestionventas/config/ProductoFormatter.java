package ec.edu.itsqmet.gestionventas.config;
import ec.edu.itsqmet.gestionventas.model.Producto;
import ec.edu.itsqmet.gestionventas.repository.ProductoRepository;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class ProductoFormatter implements Formatter<Producto> {
    private final ProductoRepository repositorio;
    public ProductoFormatter(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Producto parse(String id, Locale locale) {
        return repositorio.findById(Long.valueOf(id)).orElse(null);
    }

    @Override public String print(Producto producto, Locale locale) {
        return producto.getId() == null ? "" : producto.getId().toString();
    }
}