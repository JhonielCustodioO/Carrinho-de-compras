package com.example.Atividade3.model.form;

import jakarta.validation.constraints.NotNull;

public class FinalizarVendaForm {

    @NotNull(message = "Selecione um cliente para finalizar a compra")
    private Long clienteId;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
}
