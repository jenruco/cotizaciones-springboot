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

import com.jenruco.cotizacion.domain.port.in.CotizacionService;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.AggCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.CotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EditarCotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.CotizacionResDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cotizaciones")
@RequiredArgsConstructor
@Tag(name = "Cotizaciones", description = "Operaciones sobre las cotizaciones")
public class CotizacionController {

    private final CotizacionService cotizacionService;

    @PostMapping
    @Operation(summary = "Crear nueva cotización", description = "EndPoint que permite la creación de una nueva cotización")
    public ResponseEntity<CotizacionResDto> crearProducto(@RequestBody @Valid CotizacionReqDto cotizacionReq) {
        CotizacionResDto cotizacionRes = cotizacionService.crearCotizacion(cotizacionReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar Cotización", description = "EndPoint que permite la edición de una cotización")
    public ResponseEntity<CotizacionResDto> editarProducto(@PathVariable Long id, @RequestBody @Valid EditarCotizacionReqDto editCotizacionReq) {
        CotizacionResDto productoRes = cotizacionService.editarCotizacion(id, editCotizacionReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRes);
    }

    @GetMapping
    @Operation(summary = "Obtener todas las cotizaciones", description = "EndPoint que permite obtener todas las cotizaciones")
    public ResponseEntity<List<CotizacionResDto>> obtTodosProductos() {
        List<CotizacionResDto> listaCotizaciones = cotizacionService.obTodasCotizaciones();
        return ResponseEntity.status(HttpStatus.OK).body(listaCotizaciones);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cotización por id", description = "EndPoint que permite obtener una cotización por su id")
    public ResponseEntity<CotizacionResDto> obtCotizacionById(@PathVariable Long id) {
        CotizacionResDto cotizacion = cotizacionService.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(cotizacion);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cotización", description = "EndPoint que permite la eliminación de una cotización")
    public ResponseEntity<CotizacionResDto> eliminarCotizacion(@PathVariable Long id, @RequestBody @Valid EliminarRegistroReqDto eliminarRegReq) {
        CotizacionResDto cotizacionRes = cotizacionService.eliminarCotizacion(id, eliminarRegReq);
        return ResponseEntity.status(HttpStatus.OK).body(cotizacionRes);
    }

    @PutMapping("/agregar-item/{id}")
    @Operation(summary = "Agregar ítem a la cotización", description = "EndPoint que permite agregar un item a la cotización")
    public ResponseEntity<CotizacionResDto> actCostoPvpProducto(@PathVariable Long id, @RequestBody @Valid AggCotizacionDetalleReqDto detCotizacion) {
        CotizacionResDto cotizacionRes = cotizacionService.agregaItem(id, detCotizacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }

    @DeleteMapping("/eliminar-item/{id}")
    @Operation(summary = "Eliminar ítem a la cotización", description = "EndPoint que permite eliminar un item a la cotización")
    public ResponseEntity<CotizacionResDto> eliminarItem(@PathVariable Long id, @RequestBody @Valid EliminarCotizacionDetalleReqDto detCotizacion) {
        CotizacionResDto cotizacionRes = cotizacionService.eliminarItem(id, detCotizacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }
    
}
