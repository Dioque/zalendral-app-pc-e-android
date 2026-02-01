package com.zalendral.shared;

import com.esotericsoftware.kryo.Kryo;

public class Network {
    // Porta que vamos usar
    public static final int PORTA = 8080;

    // O primeiro pacote: Um simples "Olá"
    public static class HelloPacket {
        public String mensagem;
    }

    // Função que registra as classes. CLIENTE e SERVIDOR devem chamar isso!
    public static void registrar(Kryo kryo) {
        kryo.register(HelloPacket.class);
    }

    public static class Login {
        public String nome;
    }
}
