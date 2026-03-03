package com.jenruco.cotizacion.util.validator;

import org.springframework.stereotype.Component;

@Component
public class ValidarRuc {
    public boolean validarRuc(String ruc) {
        if (ruc == null || ruc.length() != 13) return false;
        if (!ruc.matches("\\d{13}")) return false;
        if (!ruc.endsWith("001")) return false;

        int tipo = Integer.parseInt(ruc.substring(2, 3));
        String provincia = ruc.substring(0, 2);
        int codigoProvincia = Integer.parseInt(provincia);

        if (codigoProvincia < 1 || codigoProvincia > 24) return false;

        // Validar persona natular
        if (tipo >= 0 && tipo <= 5) {
            return validarCedula(ruc.substring(0, 10));
        }

        // Si el tercer dígito = 9 es sociedad privada o extranjero
        if (tipo == 9) {
            return validarSocPrivada(ruc.substring(0, 10));
        }

        // Si el tercer dígito = 6 es sociedad pública
        if (tipo == 6) {
            return validarSocPublica(ruc.substring(0, 9));
        }

        return false;
    }

    public static Boolean validarCedula(String numero) {
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;

        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(numero.charAt(i));
            int resultado = digito * coeficientes[i];
            if (resultado >= 10) resultado -= 9;
            suma += resultado;
        }

        int digitoVerificador = Character.getNumericValue(numero.charAt(9));
        int residuo = suma % 10;
        int verificador = (residuo == 0) ? 0 : (10 - residuo);

        return verificador == digitoVerificador;
    }

    public static Boolean validarSocPrivada(String numero) {
        int[] coeficientes = {4, 3, 2, 7, 6, 5, 4, 3, 2};
        int suma = 0;

        for (int i = 0; i < 9; i++) {
            suma += Character.getNumericValue(numero.charAt(i)) * coeficientes[i];
        }

        int digitoVerificador = Character.getNumericValue(numero.charAt(9));
        int residuo = suma % 11;
        int verificador = (residuo == 0) ? 0 : (11 - residuo);

        return verificador == digitoVerificador;
    }

    public static Boolean validarSocPublica(String numero) {
        int[] coeficientes = {3, 2, 7, 6, 5, 4, 3, 2};
        int suma = 0;

        for (int i = 0; i < 8; i++) {
            suma += Character.getNumericValue(numero.charAt(i)) * coeficientes[i];
        }

        int digitoVerificador = Character.getNumericValue(numero.charAt(8));
        int residuo = suma % 11;
        int verificador = (residuo == 0) ? 0 : (11 - residuo);

        return verificador == digitoVerificador;
    }
}
