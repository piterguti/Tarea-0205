package com.mycompany.tarea0205;


import java.math.BigInteger;

/**
 * Valida IBAN de Espana.
 */
public class IBANValidator {

    /**
     * Comprueba formato y digito de control MOD-97.
     *
     * @param iban cadena de entrada
     * @return true si es valido
     */
    public boolean validarIBAN(String iban) {
        if (iban == null) {
            return false;
        }

        iban = iban.replace(" ", "").toUpperCase();

        if (!iban.matches("ES\\d{22}")) {
            return false;
        }

        String movido = iban.substring(4) + iban.substring(0, 4);

        StringBuilder numeros = new StringBuilder();
        for (int i = 0; i < movido.length(); i++) {
            char c = movido.charAt(i);
            if (Character.isDigit(c)) {
                numeros.append(c);
            } else {
                numeros.append(c - 'A' + 10);
            }
        }

        BigInteger valor = new BigInteger(numeros.toString());
        return valor.mod(BigInteger.valueOf(97)).intValue() == 1;
    }
}