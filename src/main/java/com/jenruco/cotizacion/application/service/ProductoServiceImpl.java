package com.jenruco.cotizacion.application.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jenruco.cotizacion.domain.model.Producto;
import com.jenruco.cotizacion.domain.port.in.ProductoService;
import com.jenruco.cotizacion.domain.port.out.ProductoRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ActCostoPvpProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ProductoResDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.mapper.ProductoMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final static Logger log = LoggerFactory.getLogger(ProductoServiceImpl.class);

    @Override
    @Transactional
    public ProductoResDto crearProducto(ProductoReqDto productoReq) {
        Producto producto = new Producto();
        producto.setNombre(productoReq.getNombre());
        producto.setCosto(productoReq.getCosto());
        producto.setPvp(productoReq.getPvp());
        producto.setEstado(productoReq.getEstado());
        producto.setUsrCreacion(productoReq.getUsrCreacion());
        producto.setFeCreacion(LocalDateTime.now());

        Producto productoRes = productoRepository.save(producto);
        log.info("Producto creado correctamente");

        return productoMapper.toDto(productoRes);
    }

    @Override
    @Transactional
    public ProductoResDto editarProducto(Long id, ProductoReqDto productoReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Producto producto = productoRepository.findById(id);

        producto.setNombre(productoReq.getNombre());
        producto.setCosto(productoReq.getCosto());
        producto.setPvp(productoReq.getPvp());
        producto.setEstado(productoReq.getEstado());
        producto.setUsrUltMod(productoReq.getUsrCreacion());
        producto.setFeUltMod(LocalDateTime.now());

        Producto productoRes = productoRepository.save(producto);
        return productoMapper.toDto(productoRes);
    }

    @Override
    public List<ProductoResDto> obtTodosProductos() {
        List<Producto> listaProductos = productoRepository.findAll();
        return productoMapper.toDtoList(listaProductos);
    }

    @Override
    public ProductoResDto obtProductoById(Long id) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Producto producto = productoRepository.findById(id);
        return productoMapper.toDto(producto);
    }

    @Override
    @Transactional
    public ProductoResDto eliminarProducto(Long id, EliminarRegistroReqDto eliminarProductoReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Producto producto = productoRepository.findById(id);

        producto.setEstado("I");
        producto.setUsrUltMod(eliminarProductoReq.getUsrCreacion());
        producto.setFeUltMod(LocalDateTime.now());

        Producto productoRes = productoRepository.save(producto);
        return productoMapper.toDto(productoRes);
    }

    @Override
    @Transactional
    public ProductoResDto actCostoPvpProducto(Long id, ActCostoPvpProductoReqDto productoReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Producto producto = productoRepository.findById(id);

        producto.setCosto(productoReq.getCosto());
        producto.setPvp(productoReq.getPvp());
        producto.setUsrUltMod(productoReq.getUsrCreacion());
        producto.setFeUltMod(LocalDateTime.now());

        Producto productoRes = productoRepository.save(producto);
        return productoMapper.toDto(productoRes);
    }
}
