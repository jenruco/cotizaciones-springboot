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

    /**
     * Crea una nueva cotización en el sistema.
     *
     * <p>Requiere al menos un ítem en el detalle. Calcula automáticamente el total PVP,
     * total costo y rentabilidad en base a los productos incluidos.</p>
     *
     * @param cotizacionReq {@link CotizacionReqDto} con los datos de la cotización y su detalle.
     *                      Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link CotizacionResDto} con la información de la cotización creada.
     *
     * @throws CustomException si el detalle está vacío, el cliente no existe,
     *         el código ya está registrado, o algún producto del detalle no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PostMapping
    @Operation(summary = "Crear nueva cotización", description = "EndPoint que permite la creación de una nueva cotización")
    public ResponseEntity<CotizacionResDto> crearCotizacion(@RequestBody @Valid CotizacionReqDto cotizacionReq) {
        CotizacionResDto cotizacionRes = cotizacionService.crearCotizacion(cotizacionReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }

    /**
     * Edita una cotización existente y su detalle.
     *
     * <p>Permite modificar el cliente, código y los ítems del detalle. Los ítems que
     * no vengan en la solicitud serán marcados como inactivos (soft-delete). Los ítems
     * nuevos (sin {@code id}) serán creados, y los existentes serán actualizados.
     * Recalcula automáticamente el total PVP, total costo y rentabilidad.</p>
     *
     * @param id                Identificador único de la cotización a editar.
     * @param editCotizacionReq {@link EditarCotizacionReqDto} con los nuevos datos de la cotización y su detalle.
     *                          Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link CotizacionResDto} con la información actualizada de la cotización.
     *
     * @throws CustomException si la cotización no existe, el cliente no existe,
     *         o algún producto del detalle no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PutMapping("/{id}")
    @Operation(summary = "Editar Cotización", description = "EndPoint que permite la edición de una cotización")
    public ResponseEntity<CotizacionResDto> editarCotizacion(@PathVariable Long id, @RequestBody @Valid EditarCotizacionReqDto editCotizacionReq) {
        CotizacionResDto cotizacionRes = cotizacionService.editarCotizacion(id, editCotizacionReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }

    /**
     * Obtiene la lista de todas las cotizaciones registradas en el sistema.
     *
     * <p>Retorna todas las cotizaciones independientemente de su estado (activas e inactivas).</p>
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link List} de {@link CotizacionResDto} con la información de todas las cotizaciones.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping
    @Operation(summary = "Obtener todas las cotizaciones", description = "EndPoint que permite obtener todas las cotizaciones")
    public ResponseEntity<List<CotizacionResDto>> obTodasCotizaciones() {
        List<CotizacionResDto> listaCotizaciones = cotizacionService.obTodasCotizaciones();
        return ResponseEntity.status(HttpStatus.OK).body(listaCotizaciones);
    }

    /**
     * Obtiene la información de una cotización por su identificador.
     *
     * @param id Identificador único de la cotización a consultar.
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link CotizacionResDto} con la información de la cotización encontrada.
     *
     * @throws CustomException si el identificador es nulo o la cotización no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener cotización por id", description = "EndPoint que permite obtener una cotización por su id")
    public ResponseEntity<CotizacionResDto> obtCotizacionById(@PathVariable Long id) {
        CotizacionResDto cotizacion = cotizacionService.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(cotizacion);
    }

    /**
     * Realiza la eliminación lógica (soft-delete) de una cotización y su detalle.
     *
     * <p>No elimina los registros físicamente de la base de datos, sino que actualiza
     * el campo {@code estado} a {@code 'I'} (inactivo) tanto en la cotización
     * como en todos sus ítems de detalle.</p>
     *
     * @param id              Identificador único de la cotización a eliminar.
     * @param eliminarRegReq  {@link EliminarRegistroReqDto} con el usuario que ejecuta la operación.
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link CotizacionResDto} con la información de la cotización tras la eliminación.
     *
     * @throws CustomException si el identificador es nulo o la cotización no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cotización", description = "EndPoint que permite la eliminación de una cotización")
    public ResponseEntity<CotizacionResDto> eliminarCotizacion(@PathVariable Long id, @RequestBody @Valid EliminarRegistroReqDto eliminarRegReq) {
        CotizacionResDto cotizacionRes = cotizacionService.eliminarCotizacion(id, eliminarRegReq);
        return ResponseEntity.status(HttpStatus.OK).body(cotizacionRes);
    }

    /**
     * Agrega un nuevo ítem al detalle de una cotización existente.
     *
     * <p>Tras agregar el ítem, recalcula automáticamente el total PVP,
     * total costo y rentabilidad de la cotización.</p>
     *
     * @param id            Identificador único de la cotización a la que se agrega el ítem.
     * @param detCotizacion {@link AggCotizacionDetalleReqDto} con los datos del ítem a agregar.
     *                      Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link CotizacionResDto} con la información actualizada de la cotización.
     *
     * @throws CustomException si la cotización no existe o el producto no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PutMapping("/{id}/agregar-item")
    @Operation(summary = "Agregar ítem a la cotización", description = "EndPoint que permite agregar un item a la cotización")
    public ResponseEntity<CotizacionResDto> agregaItem(@PathVariable Long id, @RequestBody @Valid AggCotizacionDetalleReqDto detCotizacion) {
        CotizacionResDto cotizacionRes = cotizacionService.agregaItem(id, detCotizacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(cotizacionRes);
    }

    /**
     * Realiza la eliminación lógica (soft-delete) de un ítem del detalle de una cotización.
     *
     * <p>No elimina el registro físicamente de la base de datos, sino que actualiza
     * el campo {@code estado} del ítem a {@code 'I'} (inactivo).</p>
     *
     * @param id            Identificador único de la cotización propietaria del ítem.
     * @param detCotizacion {@link EliminarCotizacionDetalleReqDto} con el identificador del ítem a eliminar.
     *                      Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link CotizacionResDto} con la información actualizada de la cotización.
     *
     * @throws CustomException si la cotización no existe o el ítem de detalle no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @DeleteMapping("/{id}/eliminar-item")
    @Operation(summary = "Eliminar ítem a la cotización", description = "EndPoint que permite eliminar un item a la cotización")
    public ResponseEntity<CotizacionResDto> eliminarItem(@PathVariable Long id, @RequestBody @Valid EliminarCotizacionDetalleReqDto detCotizacion) {
        CotizacionResDto cotizacionRes = cotizacionService.eliminarItem(id, detCotizacion);
        return ResponseEntity.status(HttpStatus.OK).body(cotizacionRes);
    }
    
}
