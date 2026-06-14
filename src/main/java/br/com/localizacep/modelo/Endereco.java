package br.com.localizacep.modelo;

public class Endereco {
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;

    public Endereco() {
    }

    public Endereco(String cep, String logradouro, String complemento, String bairro, String localidade, String uf) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.complemento = complemento;
        this.bairro = bairro;
        this.localidade = localidade;
        this.uf = uf;
    }

    public String obterCep() {
        return cep;
    }

    public void definirCep(String cep) {
        this.cep = cep;
    }

    public String obterLogradouro() {
        return logradouro;
    }

    public void definirLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String obterComplemento() {
        return complemento;
    }

    public void definirComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String obterBairro() {
        return bairro;
    }

    public void definirBairro(String bairro) {
        this.bairro = bairro;
    }

    public String obterLocalidade() {
        return localidade;
    }

    public void definirLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String obterUf() {
        return uf;
    }

    public void definirUf(String uf) {
        this.uf = uf;
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "cep='" + cep + '\'' +
                ", logradouro='" + logradouro + '\'' +
                ", complemento='" + complemento + '\'' +
                ", bairro='" + bairro + '\'' +
                ", localidade='" + localidade + '\'' +
                ", uf='" + uf + '\'' +
                '}';
    }
}
