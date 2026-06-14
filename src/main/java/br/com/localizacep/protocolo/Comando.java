package br.com.localizacep.protocolo;

public enum Comando {
    OBTER_VERSAO,
    OBTER_HORA_SERVIDOR,
    OBTER_ESPACO_LIVRE,
    OBTER_CEP_COMO_JSON,
    OBTER_CEP_COMO_TEXTO,
    ENCERRAR,
    DESCONHECIDO;

    public static Comando de(String entrada) {
        if (entrada == null || entrada.isBlank()) {
            return DESCONHECIDO;
        }

        String entradaNormalizada = entrada.trim();

        return switch (entradaNormalizada) {
            case "getVersion", "versao" -> OBTER_VERSAO;
            case "getServerTime", "hora" -> OBTER_HORA_SERVIDOR;
            case "getFreeSpace", "espaco" -> OBTER_ESPACO_LIVRE;
            case "end", "fim" -> ENCERRAR;
            default -> {
                if (entradaNormalizada.matches("(?i)^json\\s+\\d{5}-?\\d{3}$")) {
                    yield OBTER_CEP_COMO_JSON;
                }

                if (entradaNormalizada.matches("^\\d{5}-?\\d{3}$")) {
                    yield OBTER_CEP_COMO_TEXTO;
                }

                yield DESCONHECIDO;
            }
        };
    }
}
