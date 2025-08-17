package negocio.validadores;

import negocio.interfaces.ValidadorStrategy;

public class ValidadorTelefone implements ValidadorStrategy{

    @Override
    public boolean validar(String telefone) {
        // Remove caracteres não numéricos
        String limpo = telefone.replaceAll("[^0-9]", "");

        // Verifica se tem entre 10 e 11 dígitos (incluindo DDD)
        if (limpo.length() < 10 || limpo.length() > 11) {
            return false;
        }
        try {
            // DDD válido (11 a 99)
            int ddd = Integer.parseInt(limpo.substring(0, 2));
            return ddd >= 11 && ddd <= 99;
        } catch (NumberFormatException e) {
            return false; // Caso não consiga converter para número
        }
    }

    @Override
    public String getTipo() {
        return "telefone";
    }
    
}
