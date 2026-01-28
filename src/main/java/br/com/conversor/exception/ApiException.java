package br.com.conversor.exception;

public class ApiException extends RuntimeException {

    public ApiException(String message) {
        super(message);
    }
}
