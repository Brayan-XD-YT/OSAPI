package com.ordistudios.osapi.placeholders.exception;

public abstract class PlaceholderException extends Exception {

    public PlaceholderException() {
        super();
    }

    public PlaceholderException(String message) {
        super(message);
    }
}
