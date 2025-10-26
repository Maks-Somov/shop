package ru.vtb.discountapi.exception;

public class DuplicatesException extends RuntimeException {

    public DuplicatesException(String message) {
        super(message);
    }
}
