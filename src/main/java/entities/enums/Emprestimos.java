package entities.enums;

public enum Emprestimos {
    LIMITE_EMPRESTIMOS("Limite de empréstimos atingido!"),
    EMPRESTIMO_BLOQUEADO_MULTA("Empréstimo bloqueado por multa!"),
    EMPRESTIMO_REALIZADO("Empréstimo realizado com sucesso!"),
    EMPRESTIMO_CANCELADO("Empréstimo cancelado!");

    private String retorno;

    Emprestimos(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
