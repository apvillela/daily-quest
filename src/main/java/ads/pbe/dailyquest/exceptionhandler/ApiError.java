package ads.pbe.dailyquest.exceptionhandler;

import lombok.Getter;

import java.util.List;

@Getter
public class ApiError {

    private final String mensagem;
    private final List<String> erros;

    public ApiError(String mensagem, List<String> erros) {
        this.mensagem = mensagem;
        this.erros = erros;
    }

    public ApiError(String mensagem) {
        this.mensagem = mensagem;
        this.erros = List.of();
    }
}
