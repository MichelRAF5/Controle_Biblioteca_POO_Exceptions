package entities.enums;

public enum Livros {
    LIVRO_INDISPONIVEL("Livro indisponível no momento."),
    LIVRO_NAO_ENCONTRADO("Livro não encontrado!"),
    LIVRO_INVALIDO("Livro inválido!");

    private String retorno;

    Livros(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
