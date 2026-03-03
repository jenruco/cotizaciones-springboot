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

    @PostMapping
    @Operation(summary = "Crear nuevo Producto", description = "EndPoint que permite la creación de un nuevo producto")
    public ResponseEntity<ProductoResDto> crearProducto(@RequestBody @Valid ProductoReqDto producto) {
        ProductoResDto productoRes = productService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar Producto", description = "EndPoint que permite la edición de un producto")
    public ResponseEntity<ProductoResDto> editarProducto(@PathVariable Long id, @RequestBody @Valid ProductoReqDto producto) {
        ProductoResDto productoRes = productService.editarProducto(id, producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los productos", description = "EndPoint que permite obtener todos los productos")
    public ResponseEntity<List<ProductoResDto>> obtTodosProductos() {
        List<ProductoResDto> listaProductos = productService.obtTodosProductos();
        return ResponseEntity.status(HttpStatus.OK).body(listaProductos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id", description = "EndPoint que permite obtener un producto por su id")
    public ResponseEntity<ProductoResDto> obtProductoById(@PathVariable Long id) {
        ProductoResDto producto = productService.obtProductoById(id);
        return ResponseEntity.status(HttpStatus.OK).body(producto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Producto", description = "EndPoint que permite la eliminación de un producto")
    public ResponseEntity<ProductoResDto> eliminarProducto(@PathVariable Long id, @RequestBody @Valid EliminarRegistroReqDto producto) {
        ProductoResDto productoRes = productService.eliminarProducto(id, producto);
        return ResponseEntity.status(HttpStatus.OK).body(productoRes);
    }

    @PutMapping("/costo-producto/{id}")
    @Operation(summary = "Editar costo y pvp del producto", description = "EndPoint que permite la edición del costo y pvp de un producto")
    public ResponseEntity<ProductoResDto> actCostoPvpProducto(@PathVariable Long id, @RequestBody @Valid ActCostoPvpProductoReqDto producto) {
        ProductoResDto productoRes = productService.actCostoPvpProducto(id, producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }
    
}
