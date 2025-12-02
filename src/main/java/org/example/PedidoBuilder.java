package org.example;

import java.util.Date;

public class PedidoBuilder {

    private Pedido pedido = new Pedido();

    public Pedido build() {
        if (this.pedido.getNumero() == 0) {
            throw new IllegalArgumentException("Número do pedido inválido");
        } else if (this.pedido.getCliente() == null || this.pedido.getCliente().equals("")) {
            throw new IllegalArgumentException("Cliente inválido");
        } else if (this.pedido.getValorTotal() <= 0) {
            throw new IllegalArgumentException("Valor total inválido");
        }
        return this.pedido;
    }

    public PedidoBuilder setNumero(int numero) {
        this.pedido.setNumero(numero);
        return this;
    }

    public PedidoBuilder setCliente(String cliente) {
        this.pedido.setCliente(cliente);
        return this;
    }

    public PedidoBuilder setData(Date data) {
        this.pedido.setData(data);
        return this;
    }

    public PedidoBuilder setEnderecoEntrega(String endereco) {
        this.pedido.setEnderecoEntrega(endereco);
        return this;
    }

    public PedidoBuilder setFormaPagamento(String formaPagamento) {
        this.pedido.setFormaPagamento(formaPagamento);
        return this;
    }

    public PedidoBuilder setValorTotal(double valorTotal) {
        this.pedido.setValorTotal(valorTotal);
        return this;
    }

    public PedidoBuilder setCupom(String cupom) {
        this.pedido.setCupom(cupom);
        return this;
    }

    public PedidoBuilder setObservacao(String observacao) {
        this.pedido.setObservacao(observacao);
        return this;
    }
}
