package equilibra.service;

/** Lançada quando o recurso não existe ou pertence a outro usuário. */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
