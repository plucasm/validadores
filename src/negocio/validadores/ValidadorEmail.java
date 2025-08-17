package negocio.validadores;

import negocio.interfaces.ValidadorStrategy;

public class ValidadorEmail implements ValidadorStrategy{

    @Override
    public boolean validar(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        //Validar email
        String padraoEmail = "^[\\w-]+(\\.[\\w-]+)*@([\\w-]+\\.)+[\\w-]{2,}$";
        return email.matches(padraoEmail);
        //Matches -> Se o e-mail seguir exatamente o padrão definido, retorna true
    }

    @Override
    public String getTipo() {
        return "email";
    }
    
}
