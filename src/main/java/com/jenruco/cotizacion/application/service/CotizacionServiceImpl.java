package com.jenruco.cotizacion.application.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jenruco.cotizacion.domain.model.Cliente;
import com.jenruco.cotizacion.domain.model.Cotizacion;
import com.jenruco.cotizacion.domain.model.CotizacionDetalle;
import com.jenruco.cotizacion.domain.model.Producto;
import com.jenruco.cotizacion.domain.port.in.CotizacionService;
import com.jenruco.cotizacion.domain.port.out.ClienteRepository;
import com.jenruco.cotizacion.domain.port.out.CotizacionDetalleRepository;
import com.jenruco.cotizacion.domain.port.out.CotizacionRepository;
import com.jenruco.cotizacion.domain.port.out.ProductoRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.AggCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.CotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.CotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EditarCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EditarCotizacionReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarCotizacionDetalleReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarRegistroReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.CotizacionResDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.mapper.CotizacionMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CotizacionServiceImpl implements CotizacionService {
    private final ProductoRepository productoRepository;
    private final ClienteRepository clieteRepository;
    private final CotizacionRepository cotizacionRepository;
    private final CotizacionDetalleRepository cotizacionDetalleRepository;
    private final CotizacionMapper cotizacionMapper;
    private final static Logger log = LoggerFactory.getLogger(CotizacionServiceImpl.class);

    @Override
    @Transactional
    public CotizacionResDto crearCotizacion(CotizacionReqDto cotizacionReq) {
        
        if(cotizacionReq.getDetalle().isEmpty()) {
            throw new CustomException("Se necesita al menos un item para crear la cotización", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = clieteRepository.findById(cotizacionReq.getClienteId());
        if(cliente == null) {
            throw new CustomException("El cliente no existe", HttpStatus.NOT_FOUND.value());
        }

        if(cotizacionRepository.existsByCodigo(cotizacionReq.getCodigo())) {
            throw new CustomException("El código de la cotización " + cotizacionReq.getCodigo() + " ya se encuentra registrado", HttpStatus.BAD_REQUEST.value());
        }

        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setCliente(cliente);
        cotizacion.setCodigo(cotizacionReq.getCodigo());
        cotizacion.setEstado(cotizacionReq.getEstado());

        BigDecimal total = BigDecimal.ZERO;
        BigDecimal totalCosto = BigDecimal.ZERO;

        List<CotizacionDetalle> listaDetalles = new ArrayList<>();

        for(CotizacionDetalleReqDto item: cotizacionReq.getDetalle()) {
            Producto producto = productoRepository.findById(item.getProductoId());
            if(producto == null || producto.getId() == null) {
                throw new CustomException("El producto con identificador " + item.getProductoId() + " no existe", HttpStatus.NOT_FOUND.value());
            }

            BigDecimal cantidad = item.getCantidad();
            BigDecimal subtotal = cantidad.multiply(producto.getPvp());
            BigDecimal costo = cantidad.multiply(producto.getCosto());

            total = total.add(subtotal);
            totalCosto = totalCosto.add(costo);

            CotizacionDetalle cotDetalle = new CotizacionDetalle();
            // cotDetalle.setCotizacion(cotizacion);
            cotDetalle.setProducto(producto);
            cotDetalle.setCostoUnitario(producto.getCosto());
            cotDetalle.setPvpUnitario(producto.getPvp());
            cotDetalle.setCantidad(cantidad);
            cotDetalle.setSubtotal(subtotal);
            cotDetalle.setEstado(item.getEstado());
            cotDetalle.setUsrCreacion(cotizacionReq.getUsrCreacion());
            cotDetalle.setFeCreacion(LocalDateTime.now());
            listaDetalles.add(cotDetalle);
        }

        BigDecimal rentabilidad = BigDecimal.ZERO;
        if(total.compareTo(BigDecimal.ZERO) > 0) {
            rentabilidad = total.subtract(totalCosto).divide(total, 4, RoundingMode.HALF_UP)
                                .multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP);
        }

        cotizacion.setTotalPvp(total);
        cotizacion.setTotalCosto(totalCosto);
        cotizacion.setRentabilidad(rentabilidad);
        cotizacion.setUsrCreacion(cotizacionReq.getUsrCreacion());
        cotizacion.setFeCreacion(LocalDateTime.now());

        Cotizacion cotizacionGuardad = cotizacionRepository.save(cotizacion);
        
        listaDetalles.forEach(d -> d.setCotizacion(cotizacionGuardad));
        cotizacionDetalleRepository.saveAll(listaDetalles);

        Cotizacion cotizacionRes = cotizacionRepository.findById(cotizacionGuardad.getId());
        log.info("Cotización creada correctamente");
        return cotizacionMapper.toDto(cotizacionRes);
    }

    @Override
    public List<CotizacionResDto> obTodasCotizaciones() {
        List<Cotizacion> lista = cotizacionRepository.findAll();
        return cotizacionMapper.toDtoList(lista);
    }

    @Override
    public CotizacionResDto getById(Long id) {
        Cotizacion cotizacion = cotizacionRepository.findById(id);
        return cotizacionMapper.toDto(cotizacion);
    }

    @Override
    @Transactional
    public CotizacionResDto eliminarCotizacion(Long id, EliminarRegistroReqDto eliminarRegReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cotizacion cotizacion = cotizacionRepository.findById(id);

        cotizacion.setEstado("I");
        cotizacion.setUsrUltMod(eliminarRegReq.getUsrCreacion());
        cotizacion.setFeUltMod(LocalDateTime.now());

        List<CotizacionDetalle> listaDetalle = cotizacionDetalleRepository.findByCotizacionId(id);

        if(!listaDetalle.isEmpty()) {
            listaDetalle.forEach(d -> {
                d.setEstado("I");
                d.setUsrUltMod(eliminarRegReq.getUsrCreacion());
                d.setFeUltMod(LocalDateTime.now());
            });
            cotizacionDetalleRepository.saveAll(listaDetalle);
        }

        cotizacionRepository.save(cotizacion);

        Cotizacion cotizacionRes = cotizacionRepository.findById(id);
        return cotizacionMapper.toDto(cotizacionRes);
    }

    @Override
    @Transactional
    public CotizacionResDto agregaItem(Long id, AggCotizacionDetalleReqDto cotizacionDetReq) {
        Cotizacion cotizacion = cotizacionRepository.findById(id);

        BigDecimal total = cotizacion.getTotalPvp();
        BigDecimal totalCosto = cotizacion.getTotalCosto();

        Producto producto = productoRepository.findById(cotizacionDetReq.getProductoId());
        if(producto == null || producto.getId() == null) {
            throw new CustomException("El producto con identificador " + cotizacionDetReq.getProductoId() + " no existe", HttpStatus.NOT_FOUND.value());
        }

        BigDecimal cantidad = cotizacionDetReq.getCantidad();
        BigDecimal subtotal = cantidad.multiply(producto.getPvp());
        BigDecimal costo = cantidad.multiply(producto.getCosto());

        total = total.add(subtotal);
        totalCosto = totalCosto.add(costo);

        CotizacionDetalle cotDetalle = new CotizacionDetalle();
        cotDetalle.setCotizacion(cotizacion);
        cotDetalle.setProducto(producto);
        cotDetalle.setCostoUnitario(producto.getCosto());
        cotDetalle.setPvpUnitario(producto.getPvp());
        cotDetalle.setCantidad(cantidad);
        cotDetalle.setSubtotal(subtotal);
        cotDetalle.setEstado(cotizacionDetReq.getEstado());
        cotDetalle.setUsrCreacion(cotizacionDetReq.getUsrCreacion());
        cotDetalle.setFeCreacion(LocalDateTime.now());

        BigDecimal rentabilidad = BigDecimal.ZERO;
        if(total.compareTo(BigDecimal.ZERO) > 0) {
            rentabilidad = total.subtract(totalCosto).divide(total, 4, RoundingMode.HALF_UP)
                                .multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP);
        }

        cotizacion.setTotalPvp(total);
        cotizacion.setTotalCosto(totalCosto);
        cotizacion.setRentabilidad(rentabilidad);
        cotizacion.setUsrUltMod(cotizacionDetReq.getUsrCreacion());
        cotizacion.setFeUltMod(LocalDateTime.now());

        cotizacionDetalleRepository.save(cotDetalle);
        cotizacionRepository.save(cotizacion);

        Cotizacion cotizacionRes = cotizacionRepository.findById(id);
        return cotizacionMapper.toDto(cotizacionRes);
    }

    @Override
    @Transactional
    public CotizacionResDto eliminarItem(Long id, EliminarCotizacionDetalleReqDto eliminarItemReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cotizacion cotizacion = cotizacionRepository.findById(id);

        cotizacion.setUsrUltMod(eliminarItemReq.getUsrCreacion());
        cotizacion.setFeUltMod(LocalDateTime.now());

        CotizacionDetalle item = cotizacionDetalleRepository.findById(eliminarItemReq.getId());

        item.setEstado("I");
        item.setUsrUltMod(eliminarItemReq.getUsrCreacion());
        item.setFeUltMod(LocalDateTime.now());

        cotizacionDetalleRepository.save(item);
        cotizacionRepository.save(cotizacion);

        Cotizacion cotizacionRes = cotizacionRepository.findById(id);
        return cotizacionMapper.toDto(cotizacionRes);
    }

    @Override
    @Transactional
    public CotizacionResDto editarCotizacion(Long id, EditarCotizacionReqDto cotizacionReq) {

        Cotizacion cotizacion = cotizacionRepository.findById(id);
        if (cotizacion == null) {
            throw new CustomException("La cotización no existe", HttpStatus.NOT_FOUND.value());
        }

        Cliente cliente = clieteRepository.findById(cotizacionReq.getClienteId());
        if (cliente == null) {
            throw new CustomException("El cliente no existe", HttpStatus.NOT_FOUND.value());
        }

        cotizacion.setCliente(cliente);
        cotizacion.setCodigo(cotizacionReq.getCodigo());
        cotizacion.setUsrUltMod(cotizacionReq.getUsrCreacion());
        cotizacion.setFeUltMod(LocalDateTime.now());

        List<CotizacionDetalle> detallesBD = cotizacionDetalleRepository.findByCotizacionId(id);

        BigDecimal total = BigDecimal.ZERO;
        BigDecimal totalCosto = BigDecimal.ZERO;

        List<Long> idsRequest = new ArrayList<>();

        for (EditarCotizacionDetalleReqDto itemReq : cotizacionReq.getDetalle()) {

            Producto producto = productoRepository.findById(itemReq.getProductoId());
            if (producto == null) {
                throw new CustomException(
                        "El producto con identificador " + itemReq.getProductoId() + " no existe",
                        HttpStatus.NOT_FOUND.value());
            }

            BigDecimal cantidad = itemReq.getCantidad();
            BigDecimal subtotal = cantidad.multiply(producto.getPvp());
            BigDecimal costo = cantidad.multiply(producto.getCosto());

            total = total.add(subtotal);
            totalCosto = totalCosto.add(costo);

            if (itemReq.getId() == null) {

                CotizacionDetalle nuevo = new CotizacionDetalle();
                nuevo.setCotizacion(cotizacion);
                nuevo.setProducto(producto);
                nuevo.setCantidad(cantidad);
                nuevo.setCostoUnitario(producto.getCosto());
                nuevo.setPvpUnitario(producto.getPvp());
                nuevo.setSubtotal(subtotal);
                nuevo.setEstado("A");
                nuevo.setUsrCreacion(cotizacionReq.getUsrCreacion());
                nuevo.setFeCreacion(LocalDateTime.now());

                cotizacionDetalleRepository.save(nuevo);

            } 
            else {

                CotizacionDetalle existente = cotizacionDetalleRepository.findById(itemReq.getId());

                existente.setProducto(producto);
                existente.setCantidad(cantidad);
                existente.setCostoUnitario(producto.getCosto());
                existente.setPvpUnitario(producto.getPvp());
                existente.setSubtotal(subtotal);
                existente.setUsrUltMod(cotizacionReq.getUsrCreacion());
                existente.setFeUltMod(LocalDateTime.now());

                cotizacionDetalleRepository.save(existente);

                idsRequest.add(existente.getId());
            }
        }

        // SOFT DELETE de los items que ya no vienen
        for (CotizacionDetalle detalleBD : detallesBD) {

            boolean existe = cotizacionReq.getDetalle()
                    .stream()
                    .anyMatch(d -> d.getId() != null && d.getId().equals(detalleBD.getId()));

            if (!existe) {
                detalleBD.setEstado("I");
                detalleBD.setUsrUltMod(cotizacionReq.getUsrCreacion());
                detalleBD.setFeUltMod(LocalDateTime.now());

                cotizacionDetalleRepository.save(detalleBD);
            }
        }

        BigDecimal rentabilidad = BigDecimal.ZERO;

        if (total.compareTo(BigDecimal.ZERO) > 0) {
            rentabilidad = total.subtract(totalCosto)
                    .divide(total, 4, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal(100))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        cotizacion.setTotalPvp(total);
        cotizacion.setTotalCosto(totalCosto);
        cotizacion.setRentabilidad(rentabilidad);

        cotizacionRepository.save(cotizacion);

        Cotizacion cotizacionRes = cotizacionRepository.findById(id);
        return cotizacionMapper.toDto(cotizacionRes);
    }
    
}
