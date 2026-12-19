package br.udesc.ceavi.sistemaTestes.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    private final String recurso;
    private final Long id;

    public RecursoNaoEncontradoException(String recurso, Long id) {
        super(recurso + " não encontrado(a) com ID: " + id);
        this.recurso = recurso;
        this.id = id;
    }

    public String getRecurso() { return recurso; }
    public Long getId() { return id; }
}
