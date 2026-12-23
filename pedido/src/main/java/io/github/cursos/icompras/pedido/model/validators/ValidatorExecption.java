package io.github.cursos.icompras.pedido.model.validators;

import lombok.Getter;

@Getter
public class ValidatorExecption extends RuntimeException {
    private String field;
    private String message;

    public ValidatorExecption(String message, String field, String message1) {
        super(message);
        this.field = field;
        this.message = message1;
    }
}
