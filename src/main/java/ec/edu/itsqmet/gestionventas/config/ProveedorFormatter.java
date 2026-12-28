package ec.edu.itsqmet.gestionventas.config;
import ec.edu.itsqmet.gestionventas.model.Proveedor;
import ec.edu.itsqmet.gestionventas.repository.ProveedorRepository;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class ProveedorFormatter implements Formatter<Proveedor> {
    private final ProveedorRepository repositorio;
    public ProveedorFormatter(ProveedorRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Proveedor parse(String id, Locale locale) {
        return repositorio.findById(Long.valueOf(id)).orElse(null);
    }

    @Override public String print(Proveedor proveedor, Locale locale) {
        return proveedor.getId() == null ? "" : proveedor.getId().toString();
    }
}