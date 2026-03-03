package com.jenruco.cotizacion.domain.port.in;

import java.util.List;

import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.AggCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.CotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EditarCotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.CotizacionResDto;

public interface CotizacionService {
    CotizacionResDto crearCotizacion(CotizacionReqDto cotizacionReq);
    List<CotizacionResDto> obTodasCotizaciones();
    CotizacionResDto getById(Long id);
    CotizacionResDto eliminarCotizacion(Long id, EliminarRegistroReqDto eliminarRegReq);
    CotizacionResDto agregaItem(Long id, AggCotizacionDetalleReqDto cotizacionDetReq);
    CotizacionResDto eliminarItem(Long id, EliminarCotizacionDetalleReqDto eliminarItemReq);
    CotizacionResDto editarCotizacion(Long id, EditarCotizacionReqDto cotizacionReq);
}
