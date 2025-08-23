package apresentacao;

import negocio.validadores.ValidadorCNPJ;
import negocio.validadores.ValidadorGeral;

public class Main {
    public static void main(String[] args) {
        ValidadorGeral validadorGeral = new ValidadorGeral();
        ValidadorCNPJ validadorCNPJ = new ValidadorCNPJ();
        System.out.println(validadorCNPJ.validar("01203512488")); //Retorna false para inválido

        String[] testes = {
            "025.126.324-19", //CPF inválido
            "13.145.265/0001-65", //CNPJ inválido
            "pedro@gmail.com", //email válido
            "(11) 99126-4578", //telefone válido
            "pedro" //invalido
        };

        for(String teste : testes) {
            String resultado = validadorGeral.validar(teste);
            System.out.println(teste  + resultado);
        }
    }
    
}
