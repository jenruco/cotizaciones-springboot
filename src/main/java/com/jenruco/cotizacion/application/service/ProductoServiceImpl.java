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

    /**
     * Crea un nuevo producto en el sistema.
     *
     * @param producto {@link ProductoReqDto} con los datos del producto a registrar.
     *
     * @return {@link ProductoResDto} con la información del producto creado.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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

    /**
     * Edita los datos de un producto existente.
     *
     * @param id       Identificador único del producto a editar.
     * @param producto {@link ProductoReqDto} con los nuevos datos del producto.
     *
     * @return {@link ProductoResDto} con la información actualizada del producto.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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

    /**
     * Obtiene la lista de todos los productos registrados en el sistema.
     *
     * <p>Retorna todos los productos independientemente de su estado (activos e inactivos).</p>
     *
     * @return {@link List} de {@link ProductoResDto} con la información de todos los productos.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @Override
    public List<ProductoResDto> obtTodosProductos() {
        List<Producto> listaProductos = productoRepository.findAll();
        return productoMapper.toDtoList(listaProductos);
    }

    /**
     * Obtiene la información de un producto por su identificador.
     *
     * @param id Identificador único del producto a consultar.
     *
     * @return {@link ProductoResDto} con la información del producto encontrado.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @Override
    public ProductoResDto obtProductoById(Long id) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Producto producto = productoRepository.findById(id);
        return productoMapper.toDto(producto);
    }

    /**
     * Realiza la eliminación lógica (soft-delete) de un producto.
     *
     * <p>No elimina el registro físicamente de la base de datos, sino que
     * actualiza el campo {@code estado} a {@code 'I'} (inactivo).</p>
     *
     * @param id       Identificador único del producto a eliminar.
     * @param producto {@link EliminarRegistroReqDto} con el usuario que ejecuta la operación.
     *
     * @return {@link ProductoResDto} con la información del producto tras la eliminación.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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

    /**
     * Actualiza el costo y el precio de venta al público (PVP) de un producto.
     *
     * <p>Este endpoint está destinado exclusivamente a la actualización de precios,
     * sin modificar los demás atributos del producto.</p>
     *
     * @param id       Identificador único del producto a actualizar.
     * @param producto {@link ActCostoPvpProductoReqDto} con el nuevo costo y PVP del producto.
     *
     * @return {@link ProductoResDto} con la información del producto actualizado.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     */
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
