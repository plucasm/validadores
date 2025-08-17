package negocio.validadores;

import negocio.interfaces.ValidadorStrategy;

public class ValidadorCPF implements ValidadorStrategy{

    @Override
    public boolean validar(String cpf) {
        
        //remove caracteres não numéricos
        cpf = cpf.replaceAll("[^0-9]", "");

        //Verifica se tem 11 digitos ou se tem uma sequencia igual
        if(cpf.length() != 11 || cpf.matches(cpf.charAt(0) + "{11}")) {
            return false; 
        }

        //Calculo do primeiro digito
        int soma = 0;
        for(int i=0; i < 9; i++) {
            soma += (10 - i) * Character.getNumericValue(cpf.charAt(i));
        }
        int digito1 = 11 - (soma % 11);
        if (digito1 > 9) digito1 = 0;

        //Calculo do segundo digito
        soma = 0;
        for(int i =0; i < 10; i++) {
            soma += (11 - i) * Character.getNumericValue(cpf.charAt(i));
        }
        int digito2 = 11 - (soma % 11);
        if (digito2 > 9) digito2 = 0;

        //Verificação
        return (Character.getNumericValue(cpf.charAt(9)) == digito1) &&
                (Character.getNumericValue(cpf.charAt(10)) == digito2);
    }

    @Override
    public String getTipo() {
        return "cpf";
    }
    
}
