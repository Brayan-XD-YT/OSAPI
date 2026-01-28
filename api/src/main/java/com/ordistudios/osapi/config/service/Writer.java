package com.ordistudios.osapi.config.service;

import java.nio.file.Path;

public interface Writer {

    boolean write(Path path, String toWrite);
}
