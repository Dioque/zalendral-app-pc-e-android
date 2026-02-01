package com.zalendral.shared;

public class Packets {
    public static class LoginRequest {
        public String nome;
    }

    public static class LoginResponse {
        public Boolean sucesso;
        public String mensagem;
    }
}
