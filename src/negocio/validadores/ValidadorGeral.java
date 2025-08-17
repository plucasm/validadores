package negocio.validadores;

import java.util.Arrays;
import java.util.List;

import negocio.interfaces.ValidadorStrategy;

public class ValidadorGeral {
    private List<ValidadorStrategy> validadores;

    public ValidadorGeral () {
        this.validadores = Arrays.asList(
            new ValidadorCNPJ(),
            new ValidadorCPF(),
            new ValidadorEmail(),
            new ValidadorTelefone()
        );
    }

    public String validar(String dado) {
        for (ValidadorStrategy validador : validadores) {
            if (validador.validar(dado)) {
                return validador.getTipo(); // Retorna o tipo quando achar
            }
        }
        return "Não identificado"; // Se nenhum validar
    }
}