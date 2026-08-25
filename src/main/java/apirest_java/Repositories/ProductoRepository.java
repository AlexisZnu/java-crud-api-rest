package apirest_java.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest_java.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
