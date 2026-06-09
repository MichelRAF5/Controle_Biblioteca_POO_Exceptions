package entities.enums;

public enum Alunos {
    ALUNO_NAO_ENCONTRADO("Aluno não encontrado!"),
    MATRICULA_INVALIDA("Matrícula inválida!");

    private String retorno;

    private Alunos(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
