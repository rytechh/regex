package main;

import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {


        String cep = "44340-000";
        cep = "45A99874AA77";

        String cepLimpo = cep.replaceAll("[^0-9]", "");

        if(cepLimpo.matches("\\d{8}")) {
            System.out.println("CEP " + cepLimpo + " É valido");
        }
        else {
            System.out.println("CEP " + cepLimpo + " Não é valido");
        }

        String email = "email@@email.com";

        boolean emailVerificado =
                Pattern.matches("^[a-zA-z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", email);

        System.out.println(emailVerificado);
    }
}
