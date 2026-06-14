package br.com.localizacep.servidor;

import br.com.localizacep.protocolo.TratadorRequisicao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServidorCep {
    private final int porta;
    private final TratadorRequisicao tratadorRequisicao;

    public ServidorCep(int porta, TratadorRequisicao tratadorRequisicao) {
        this.porta = porta;
        this.tratadorRequisicao = tratadorRequisicao;
    }

    public void iniciar() {
        try (ServerSocket serverSocket = new ServerSocket(porta)) {
            System.out.println("Servidor iniciado na porta " + porta);

            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("Conexao estabelecida com " + clientSocket.getRemoteSocketAddress());
                    atenderCliente(clientSocket);
                } catch (IOException exception) {
                    System.out.println("Erro ao atender cliente: " + exception.getMessage());
                }
            }
        } catch (IOException exception) {
            System.out.println("Nao foi possivel iniciar o servidor: " + exception.getMessage());
        }
    }

    private void atenderCliente(Socket clientSocket) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(
                clientSocket.getInputStream(),
                StandardCharsets.UTF_8));

        PrintWriter saida = new PrintWriter(
                new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8),
                true
        );
        String linhaEntrada;

        while ((linhaEntrada = entrada.readLine()) != null) {
            String linhaSaida = tratadorRequisicao.tratar(linhaEntrada);

            saida.println(linhaSaida);
            saida.flush();

            if (tratadorRequisicao.deveFecharConexao(linhaEntrada)) {
                break;
            }
        }
    }
}
