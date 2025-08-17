package negocio.validadores;

import negocio.interfaces.ValidadorStrategy;

public class ValidadorCNPJ implements ValidadorStrategy{

    @Override
    public boolean validar(String cnpj) {
        // Remove caracteres não numéricos
        cnpj = cnpj.replaceAll("[^0-9]", "");

        // Verifica se tem 14 dígitos ou se digitos sao iguais
        if (cnpj.length() != 14 || cnpj.matches(cnpj.charAt(0) + "{14}")) {
            return false;
        }

        //calculo do primeiro digito
        int soma =0;
        int peso =5;
        for(int i=0; i< 12; i++) {
            soma += peso * Character.getNumericValue(cnpj.charAt(i));
            peso = (peso ==2) ? 9 : peso - 1;
        }
        int digito1 = 11 - (soma % 11);
        if (digito1 > 9) digito1 = 0;

        //calculo do segundo digito
        soma = 0;
        peso = 6;
        for(int i=0; i< 13; i++) {
            soma += peso * Character.getNumericValue(cnpj.charAt(i));
            peso = (peso == 2)? 9 : peso - 1;
        }
        int digito2 = 11 - (soma % 11);
        if(digito2 > 9) digito2 = 0;

        return (Character.getNumericValue(cnpj.charAt(12)) == digito1) &&
               (Character.getNumericValue(cnpj.charAt(13)) == digito2);
    }

    @Override
    public String getTipo() {
        return "cnpj";
    }

    
}
