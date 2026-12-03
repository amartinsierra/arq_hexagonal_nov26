package com.cursospring.pedidos.domain;

public class SagaPedido {

    private final String idSaga;
    private final String producto;
    private final double importe;
    private volatile EstadoSaga estado;
    private volatile String detalle;

    public SagaPedido(String idSaga, String producto, double importe) {
        this.idSaga = idSaga;
        this.producto = producto;
        this.importe = importe;
        this.estado = EstadoSaga.PENDIENTE_PAGO;
        this.detalle = "Esperando el resultado del pago";
    }

    public String getIdSaga() { return idSaga; }
    public String getProducto() { return producto; }
    public double getImporte() { return importe; }
    public EstadoSaga getEstado() { return estado; }
    public String getDetalle() { return detalle; }

    public synchronized void cambiarEstado(EstadoSaga nuevoEstado, String nuevoDetalle) {
        this.estado = nuevoEstado;
        this.detalle = nuevoDetalle;
    }
}
