package ec.edu.itsqmet.gestionventas.service;

import ec.edu.itsqmet.gestionventas.model.Cliente;
import ec.edu.itsqmet.gestionventas.repository.ClienteRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repositorio;

    public ClienteService(ClienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Cliente> listar(String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return repositorio.findAll(Sort.by("apellidos"));
        }
    return repositorio.findByCedulaContainingOrNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(filtro, filtro, filtro);
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    public Cliente guardar(Cliente cliente) {
    return repositorio.save(cliente);
    }


    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }

    public boolean cedulaDuplicado(Cliente cliente) {
        return repositorio.findByCedula(cliente.getCedula())
                .filter(existente -> !existente.getId().equals(cliente.getId()))
                .isPresent();
    }

    public long contar() {
        return repositorio.count();
    }
    }
