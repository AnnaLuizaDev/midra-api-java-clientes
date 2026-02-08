package com.br.integracao.cliente.java.utils;

import java.util.regex.Pattern;

public class ValidationUtils  {
    public static boolean validarTexto(String s) {
        if (s == null || s.trim().isEmpty()) {
            return false;
        }
        return s.trim().matches("^[\\p{L} ]+$");
    }

    public static boolean validarId(int id) {
        return id <= 0;
    }
}
