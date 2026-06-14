package br.com.localizacep;

import br.com.localizacep.cliente.ClienteViaCep;
import br.com.localizacep.formatador.FormatadorEndereco;
import br.com.localizacep.mapeador.MapeadorJsonEndereco;
import br.com.localizacep.protocolo.TratadorRequisicao;
import br.com.localizacep.servico.ServicoCep;
import br.com.localizacep.servidor.ServidorCep;

public class Main {
    public static void main(String[] args) {
        ClienteViaCep clienteViaCep = new ClienteViaCep();

        MapeadorJsonEndereco mapeadorJsonEndereco = new MapeadorJsonEndereco();

        ServicoCep servicoCep = new ServicoCep(clienteViaCep, mapeadorJsonEndereco);

        FormatadorEndereco formatadorEndereco = new FormatadorEndereco();


        TratadorRequisicao tratadorRequisicao = new TratadorRequisicao(servicoCep, formatadorEndereco);
        ServidorCep servidorCep = new ServidorCep(4444, tratadorRequisicao);

        servidorCep.iniciar();
    }
}
