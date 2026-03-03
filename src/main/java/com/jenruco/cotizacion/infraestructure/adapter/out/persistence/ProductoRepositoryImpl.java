package com.jenruco.cotizacion.infraestructure.adapter.out.persistence;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.domain.model.Producto;
import com.jenruco.cotizacion.domain.port.out.ProductoRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.ProductoEntity;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper.ProductoEntityMapper;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository.ProductoJpaRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ProductoRepositoryImpl implements ProductoRepository {
    private final ProductoJpaRepository productoRepository;
    private final ProductoEntityMapper productoEntityMapper;
    private final static Logger log = LoggerFactory.getLogger(ProductoRepositoryImpl.class);

    @Override
    public Producto save(Producto producto) {
        ProductoEntity prodEntity = productoEntityMapper.toEntity(producto);
        ProductoEntity productoGuardado = productoRepository.save(prodEntity);
        return productoEntityMapper.toModel(productoGuardado);
    }

    @Override
    public Producto findById(Long id) {
        ProductoEntity producto = productoRepository.findById(id).orElseThrow(
            () -> new CustomException("Producto no encontrado", HttpStatus.NOT_FOUND.value())
        );

        log.info("proddddbb: {}", producto);
        log.info("prodd: {}", productoEntityMapper.toModel(producto));

        return productoEntityMapper.toModel(producto);
    }

    @Override
    public List<Producto> findAll() {
        List<ProductoEntity> listaProductos = productoRepository.findAll();
        return productoEntityMapper.toModelList(listaProductos);
    }
}
