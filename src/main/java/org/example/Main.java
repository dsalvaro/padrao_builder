package org.example;

import java.util.Date;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Pedido pedido = new PedidoBuilder()
                .setNumero(1234)
                .setCliente("João Pedro")
                .setData(new Date())
                .setEnderecoEntrega("Rua A, 123")
                .setFormaPagamento("Cartão de Crédito")
                .setValorTotal(249.90)
                .setCupom("DESCONTO10")
                .setObservacao("Entregar após as 18h")
                .build();

        System.out.println("Pedido criado com sucesso! Cliente: " + pedido.getCliente());
    }
}