package br.com.localizacep.mapeador;

import br.com.localizacep.modelo.Endereco;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MapeadorJsonEndereco {
    public Endereco paraEndereco(String json) {
        return new Endereco(
                extrairValor(json, "cep"),
                extrairValor(json, "logradouro"),
                extrairValor(json, "complemento"),
                extrairValor(json, "bairro"),
                extrairValor(json, "localidade"),
                extrairValor(json, "uf")
        );
    }

    private String extrairValor(String json, String nomeCampo) {
        Pattern pattern = Pattern.compile("\"" + nomeCampo + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return "";
    }
}
