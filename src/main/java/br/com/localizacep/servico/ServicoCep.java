package br.com.localizacep.servico;

import br.com.localizacep.cliente.ClienteViaCep;
import br.com.localizacep.mapeador.MapeadorJsonEndereco;
import br.com.localizacep.modelo.Endereco;

import java.io.IOException;
import java.util.NoSuchElementException;

public class ServicoCep {
    private final ClienteViaCep clienteViaCep;
    private final MapeadorJsonEndereco mapeadorJsonEndereco;

    public ServicoCep(ClienteViaCep clienteViaCep, MapeadorJsonEndereco mapeadorJsonEndereco) {
        this.clienteViaCep = clienteViaCep;
        this.mapeadorJsonEndereco = mapeadorJsonEndereco;
    }

    public String buscarEnderecoJson(String cep) throws IOException, InterruptedException {
        String cepNormalizado = normalizarCep(cep);
        String json = clienteViaCep.buscarEnderecoJson(cepNormalizado);

        if (json.contains("\"erro\"")) {
            throw new NoSuchElementException("CEP nao encontrado.");
        }

        return json;
    }

    public Endereco buscarEndereco(String cep) throws IOException, InterruptedException {
        String json = buscarEnderecoJson(cep);
        return mapeadorJsonEndereco.paraEndereco(json);
    }

    private String normalizarCep(String cep) {
        String cepNormalizado = cep == null ? "" : cep.replaceAll("\\D", "");

        if (!cepNormalizado.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP invalido. Envie um CEP com 8 digitos.");
        }

        return cepNormalizado;
    }
}
