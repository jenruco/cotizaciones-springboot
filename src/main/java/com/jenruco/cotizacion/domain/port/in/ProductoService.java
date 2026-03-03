package com.jenruco.cotizacion.domain.port.in;

import java.util.List;

import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ActCostoPvpProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ProductoReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ProductoResDto;

public interface ProductoService {
    ProductoResDto crearProducto(ProductoReqDto producto);
    ProductoResDto editarProducto(Long id, ProductoReqDto producto);
    List<ProductoResDto> obtTodosProductos();
    ProductoResDto obtProductoById(Long id);
    ProductoResDto eliminarProducto(Long id, EliminarRegistroReqDto eliminarProductoReq);
    ProductoResDto actCostoPvpProducto(Long id, ActCostoPvpProductoReqDto productoReq);
}
