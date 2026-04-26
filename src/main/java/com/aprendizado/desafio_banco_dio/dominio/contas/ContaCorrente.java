package com.aprendizado.desafio_banco_dio.dominio.contas;

import com.aprendizado.desafio_banco_dio.dominio.Cliente;

public class ContaCorrente extends Conta {

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        super.imprimirInfosComuns();
    }
}