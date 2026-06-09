package entities.enums;

public enum Sistema {
    FECHAR_SISTEMA("Fechando o sistema..."),
    OPCAO_INVALIDA("Opção inválida!");

    private String retorno;

    Sistema(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
