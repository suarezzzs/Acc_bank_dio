package com.aprendizado.desafio_banco_dio.dominio;

import com.aprendizado.desafio_banco_dio.dominio.contas.Conta;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class Banco {
    private String nome;
    private List<Conta> contas;
}