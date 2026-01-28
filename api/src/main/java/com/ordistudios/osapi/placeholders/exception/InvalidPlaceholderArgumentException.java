package com.ordistudios.osapi.placeholders.exception;

public class InvalidPlaceholderArgumentException extends PlaceholderException {

    public InvalidPlaceholderArgumentException(String placeholder) {
        super("Invalid placeholder argument, %s!".formatted(placeholder));
    }
}
