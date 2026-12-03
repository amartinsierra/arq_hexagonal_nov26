package com.cursospring.pedidos.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.pedidos.application.SagaOrchestrator;
import com.cursospring.pedidos.domain.SagaPedido;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final SagaOrchestrator orchestrator;

    public PedidoController(SagaOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crear(@RequestBody CrearPedidoRequest request) {
        if (request.producto() == null || request.producto().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        if (request.producto().contains("|") || request.importe() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        SagaPedido saga = orchestrator.iniciar(request.producto(), request.importe());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(convertir(saga));
    }

    @GetMapping("/sagas/{idSaga}")
    public ResponseEntity<PedidoResponse> consultar(@PathVariable String idSaga) {
        SagaPedido saga = orchestrator.consultar(idSaga);
        if (saga == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(convertir(saga));
    }

    private PedidoResponse convertir(SagaPedido saga) {
        return new PedidoResponse(saga.getIdSaga(), saga.getProducto(),
                saga.getImporte(), saga.getEstado(), saga.getDetalle());
    }
}
