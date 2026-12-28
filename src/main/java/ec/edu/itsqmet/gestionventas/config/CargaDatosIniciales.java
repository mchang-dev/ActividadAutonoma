package ec.edu.itsqmet.gestionventas.config;

import ec.edu.itsqmet.gestionventas.model.Cliente;
import ec.edu.itsqmet.gestionventas.model.Producto;
import ec.edu.itsqmet.gestionventas.model.Proveedor;
import ec.edu.itsqmet.gestionventas.model.Venta;
import ec.edu.itsqmet.gestionventas.repository.ClienteRepository;
import ec.edu.itsqmet.gestionventas.repository.ProductoRepository;
import ec.edu.itsqmet.gestionventas.repository.ProveedorRepository;
import ec.edu.itsqmet.gestionventas.service.VentaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class CargaDatosIniciales implements CommandLineRunner {

    private final ProveedorRepository proveedorRepositorio;
    private final ProductoRepository productoRepositorio;
    private final ClienteRepository clienteRepositorio;
    private final VentaService ventaService;

    @Value("${app.datos-iniciales:true}")
    private boolean cargarDatos;

    public CargaDatosIniciales(ProveedorRepository proveedorRepositorio, ProductoRepository productoRepositorio,
                               ClienteRepository clienteRepositorio, VentaService ventaService) {
        this.proveedorRepositorio = proveedorRepositorio;
        this.productoRepositorio = productoRepositorio;
        this.clienteRepositorio = clienteRepositorio;
        this.ventaService = ventaService;
    }

    @Override
    public void run(String... args) {
        if (!cargarDatos || proveedorRepositorio.count() > 0) {
            return;
        }
        System.out.println(">>> Cargando datos iniciales...");

        Proveedor tecno = proveedorRepositorio.save(proveedor("1790012345001", "Distribuidora Tecnológica S.A.",
                "Jorge Salazar", "022345678", "ventas@distritec.com", "Av. 6 de Diciembre, Quito"));
        Proveedor andina = proveedorRepositorio.save(proveedor("0991234567001", "Comercial Andina Cía. Ltda.",
                "María Cevallos", "0998765432", "pedidos@comandina.com", "Av. 9 de Octubre, Guayaquil"));

        Producto laptop = productoRepositorio.save(producto("PRD-001", "Laptop 14 pulgadas",
                "Procesador i5, 16 GB RAM, SSD 512 GB", "Electrónica", "749.90", 12, tecno));
        Producto mouse = productoRepositorio.save(producto("PRD-002", "Mouse inalámbrico",
                "Conexión USB, 1600 DPI", "Electrónica", "18.50", 60, tecno));
        Producto monitor = productoRepositorio.save(producto("PRD-003", "Monitor 24 pulgadas",
                "Full HD, entrada HDMI", "Electrónica", "189.00", 10, tecno));
        Producto silla = productoRepositorio.save(producto("PRD-004", "Silla ergonómica",
                "Respaldo de malla y apoyabrazos", "Oficina", "129.00", 8, andina));
        Producto cafetera = productoRepositorio.save(producto("PRD-005", "Cafetera eléctrica",
                "Capacidad de 12 tazas", "Hogar", "45.75", 15, andina));

        Cliente ana = clienteRepositorio.save(cliente("1712345675", "Ana María", "Pérez Ruiz",
                "ana.perez@correo.com", "0987654321", "Av. Amazonas y Colón, Quito"));
        Cliente carlos = clienteRepositorio.save(cliente("1723456789", "Carlos Andrés", "Gómez Vera",
                "carlos.gomez@correo.com", "0991234567", "La Carolina, Quito"));
        Cliente lucia = clienteRepositorio.save(cliente("1709876543", "Lucía Fernanda", "Torres Mena",
                "lucia.torres@correo.com", "0976543210", "Cumbayá, Quito"));

        Venta v1 = ventaService.guardar(venta("001-001-000000001", LocalDate.now().minusDays(10), ana, "Tarjeta"));
        ventaService.agregarDetalle(v1.getId(), laptop.getId(), 1);
        ventaService.agregarDetalle(v1.getId(), mouse.getId(), 2);

        Venta v2 = ventaService.guardar(venta("001-001-000000002", LocalDate.now().minusDays(5), carlos, "Efectivo"));
        ventaService.agregarDetalle(v2.getId(), silla.getId(), 2);
        ventaService.agregarDetalle(v2.getId(), cafetera.getId(), 1);

        Venta v3 = ventaService.guardar(venta("001-001-000000003", LocalDate.now().minusDays(1), ana, "Transferencia"));
        ventaService.agregarDetalle(v3.getId(), monitor.getId(), 2);

        Venta v4 = ventaService.guardar(venta("001-001-000000004", LocalDate.now(), lucia, "Efectivo"));
        ventaService.agregarDetalle(v4.getId(), mouse.getId(), 3);

        System.out.println(">>> Datos iniciales cargados correctamente");
    }

    private Proveedor proveedor(String ruc, String razon, String contacto, String tel, String email, String dir) {
        Proveedor p = new Proveedor();
        p.setRuc(ruc); p.setRazonSocial(razon); p.setContacto(contacto);
        p.setTelefono(tel); p.setEmail(email); p.setDireccion(dir);
        return p;
    }

    private Producto producto(String codigo, String nombre, String desc, String cat,
                              String precio, int stock, Proveedor proveedor) {
        Producto p = new Producto();
        p.setCodigo(codigo); p.setNombre(nombre); p.setDescripcion(desc); p.setCategoria(cat);
        p.setPrecio(new BigDecimal(precio)); p.setStock(stock); p.setActivo(true);
        p.setProveedor(proveedor);
        return p;
    }

    private Cliente cliente(String cedula, String nombres, String apellidos, String email, String tel, String dir) {
        Cliente c = new Cliente();
        c.setCedula(cedula); c.setNombres(nombres); c.setApellidos(apellidos);
        c.setEmail(email); c.setTelefono(tel); c.setDireccion(dir);
        return c;
    }

    private Venta venta(String factura, LocalDate fecha, Cliente cliente, String pago) {
        Venta v = new Venta();
        v.setNumeroFactura(factura); v.setFecha(fecha); v.setCliente(cliente); v.setMetodoPago(pago);
        return v;
    }
}
