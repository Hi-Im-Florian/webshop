package de.szut.webshop.exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class ValidationErrorMessage {

    @JsonProperty("field")
    private final String field;

    @JsonProperty("message")
    private final String message;

    public ValidationErrorMessage(String field, String message) {
        this.field = field;
        this.message = message;
    }
}
