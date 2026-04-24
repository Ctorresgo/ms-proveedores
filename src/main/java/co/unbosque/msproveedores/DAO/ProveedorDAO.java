package co.unbosque.msproveedores.DAO;

import org.springframework.data.mongodb.repository.MongoRepository;
import co.unbosque.msproveedores.DTO.Proveedor;

public interface ProveedorDAO extends MongoRepository<Proveedor, String> {

}