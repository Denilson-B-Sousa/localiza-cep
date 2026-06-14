package br.com.localizacep.protocolo;

import br.com.localizacep.formatador.FormatadorEndereco;
import br.com.localizacep.modelo.Endereco;
import br.com.localizacep.servico.ServicoCep;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.NoSuchElementException;

public class TratadorRequisicao {
    private static final String VERSAO = "1.0";
    private static final String DISCO_PRINCIPAL = "/";

    private final ServicoCep servicoCep;
    private final FormatadorEndereco formatadorEndereco;

    public TratadorRequisicao(ServicoCep servicoCep, FormatadorEndereco formatadorEndereco) {
        this.servicoCep = servicoCep;
        this.formatadorEndereco = formatadorEndereco;
    }

    public String tratar(String entrada) {
        Comando comando = Comando.de(entrada);

        try {
            return switch (comando) {
                case OBTER_VERSAO -> VERSAO;
                case OBTER_HORA_SERVIDOR -> LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                case OBTER_ESPACO_LIVRE -> "Espaco disponivel = " + new File(DISCO_PRINCIPAL).getFreeSpace();
                case OBTER_CEP_COMO_JSON -> servicoCep.buscarEnderecoJson(extrairCep(entrada));
                case OBTER_CEP_COMO_TEXTO -> {
                    Endereco endereco = servicoCep.buscarEndereco(extrairCep(entrada));
                    yield formatadorEndereco.formatar(endereco);
                }
                case ENCERRAR -> "goodbye";
                case DESCONHECIDO -> "Comando desconhecido. Envie um CEP, 'json CEP', versao, hora, espaco ou fim.";
            };
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            return exception.getMessage();
        } catch (IOException exception) {
            return "Erro ao consultar API de CEP: " + exception.getMessage();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            return "Consulta de CEP interrompida.";
        }
    }

    public boolean deveFecharConexao(String entrada) {
        return Comando.de(entrada) == Comando.ENCERRAR;
    }

    private String extrairCep(String entrada) {
        return entrada.replaceFirst("(?i)^json\\s+", "").replaceAll("\\D", "");
    }
}
