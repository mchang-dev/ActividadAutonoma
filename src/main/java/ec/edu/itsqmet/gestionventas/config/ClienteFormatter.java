package ec.edu.itsqmet.gestionventas.config;
import ec.edu.itsqmet.gestionventas.model.Cliente;
import ec.edu.itsqmet.gestionventas.repository.ClienteRepository;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class ClienteFormatter implements Formatter<Cliente> {
    private final ClienteRepository repositorio;
    public ClienteFormatter(ClienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Cliente parse(String id, Locale locale) {
        return repositorio.findById(Long.valueOf(id)).orElse(null);
    }

    @Override public String print(Cliente cliente, Locale locale) {
        return cliente.getId() == null ? "" : cliente.getId().toString();
    }
}