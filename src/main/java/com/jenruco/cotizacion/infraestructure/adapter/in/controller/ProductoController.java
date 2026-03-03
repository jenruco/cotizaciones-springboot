package com.jenruco.cotizacion.infraestructure.adapter.in.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jenruco.cotizacion.domain.port.in.ProductoService;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ActCostoPvpProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ProductoResDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Operaciones sobre los Productos")
public class ProductoController {

    private final ProductoService productService;

    /**
     * Crea un nuevo producto en el sistema.
     *
     * @param producto {@link ProductoReqDto} con los datos del producto a registrar.
     *                 Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link ProductoResDto} con la información del producto creado.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PostMapping
    @Operation(summary = "Crear nuevo producto", description = "EndPoint que permite la creación de un nuevo producto")
    public ResponseEntity<ProductoResDto> crearProducto(@RequestBody @Valid ProductoReqDto producto) {
        ProductoResDto productoRes = productService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }

    /**
     * Edita los datos de un producto existente.
     *
     * @param id       Identificador único del producto a editar.
     * @param producto {@link ProductoReqDto} con los nuevos datos del producto.
     *                 Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link ProductoResDto} con la información actualizada del producto.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PutMapping("/{id}")
    @Operation(summary = "Editar producto", description = "EndPoint que permite la edición de un producto")
    public ResponseEntity<ProductoResDto> editarProducto(@PathVariable Long id, @RequestBody @Valid ProductoReqDto producto) {
        ProductoResDto productoRes = productService.editarProducto(id, producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }

    /**
     * Obtiene la lista de todos los productos registrados en el sistema.
     *
     * <p>Retorna todos los productos independientemente de su estado (activos e inactivos).</p>
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link List} de {@link ProductoResDto} con la información de todos los productos.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping
    @Operation(summary = "Obtener todos los productos", description = "EndPoint que permite obtener todos los productos")
    public ResponseEntity<List<ProductoResDto>> obtTodosProductos() {
        List<ProductoResDto> listaProductos = productService.obtTodosProductos();
        return ResponseEntity.status(HttpStatus.OK).body(listaProductos);
    }

    /**
     * Obtiene la información de un producto por su identificador.
     *
     * @param id Identificador único del producto a consultar.
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link ProductoResDto} con la información del producto encontrado.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id", description = "EndPoint que permite obtener un producto por su id")
    public ResponseEntity<ProductoResDto> obtProductoById(@PathVariable Long id) {
        ProductoResDto producto = productService.obtProductoById(id);
        return ResponseEntity.status(HttpStatus.OK).body(producto);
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
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link ProductoResDto} con la información del producto tras la eliminación.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Producto", description = "EndPoint que permite la eliminación de un producto")
    public ResponseEntity<ProductoResDto> eliminarProducto(@PathVariable Long id, @RequestBody @Valid EliminarRegistroReqDto producto) {
        ProductoResDto productoRes = productService.eliminarProducto(id, producto);
        return ResponseEntity.status(HttpStatus.OK).body(productoRes);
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
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link ProductoResDto} con la información del producto actualizado.
     *
     * @throws CustomException si el identificador es nulo o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PutMapping("/{id}/costo-producto")
    @Operation(summary = "Editar costo y pvp del producto", description = "EndPoint que permite la edición del costo y pvp de un producto")
    public ResponseEntity<ProductoResDto> actCostoPvpProducto(@PathVariable Long id, @RequestBody @Valid ActCostoPvpProductoReqDto producto) {
        ProductoResDto productoRes = productService.actCostoPvpProducto(id, producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }
    
}
