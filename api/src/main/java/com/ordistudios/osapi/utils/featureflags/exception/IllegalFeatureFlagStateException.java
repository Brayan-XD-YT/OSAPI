package com.ordistudios.osapi.utils.featureflags.exception;

public class IllegalFeatureFlagStateException extends IllegalStateException {

    public IllegalFeatureFlagStateException(String featureFlag) {
        super(featureFlag);
    }
}
