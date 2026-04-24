package co.unbosque.msproveedores.BO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import co.unbosque.msproveedores.DAO.ProveedorDAO;
import co.unbosque.msproveedores.DTO.Proveedor;

@RestController
@CrossOrigin(origins = "*")
public class ProveedorBO {

    @Autowired
    ProveedorDAO proveedorDAO;

    @GetMapping("/proveedores/listar")
    public List<Proveedor> listar() {
        return proveedorDAO.findAll();
    }

    @PostMapping("/proveedores/guardar")
    public void guardar(@RequestBody Proveedor proveedor) {
        proveedorDAO.save(proveedor);
    }

    @PutMapping("/proveedores/actualizar")
    public void actualizar(@RequestBody Proveedor proveedor) {
        proveedorDAO.save(proveedor);
    }

    @DeleteMapping("/proveedores/eliminar/{id}")
    public void eliminar(@PathVariable String id) {
        proveedorDAO.deleteById(id);
    }
}