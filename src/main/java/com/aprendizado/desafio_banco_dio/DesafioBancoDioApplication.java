package com.aprendizado.desafio_banco_dio;

import com.aprendizado.desafio_banco_dio.dominio.Cliente;
import com.aprendizado.desafio_banco_dio.dominio.contas.Conta;
import com.aprendizado.desafio_banco_dio.dominio.contas.ContaCorrente;
import com.aprendizado.desafio_banco_dio.dominio.contas.ContaPoupanca;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioBancoDioApplication {

    public static void main(String[] args) {
        SpringApplication.run(DesafioBancoDioApplication.class, args);

        Cliente clienteMagno = new Cliente();
        clienteMagno.setNome("Carlos Magno");

        Conta cc = new ContaCorrente(clienteMagno);
        Conta poupanca = new ContaPoupanca(clienteMagno);

        cc.depositar(250.0);
        cc.transferir(100.0, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}