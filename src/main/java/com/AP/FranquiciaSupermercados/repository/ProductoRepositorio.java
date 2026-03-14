package com.AP.FranquiciaSupermercados.repository;

import com.AP.FranquiciaSupermercados.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepositorio  extends JpaRepository<Producto,Long> {

}
