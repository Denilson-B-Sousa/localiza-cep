package br.com.localizacep.formatador;

import br.com.localizacep.modelo.Endereco;

public class FormatadorEndereco {
    public String formatar(Endereco endereco) {
        return "CEP: " + endereco.obterCep()
                + " | Logradouro: " + endereco.obterLogradouro()
                + " | Complemento: " + endereco.obterComplemento()
                + " | Bairro: " + endereco.obterBairro()
                + " | Cidade: " + endereco.obterLocalidade()
                + " | UF: " + endereco.obterUf();
    }
}
