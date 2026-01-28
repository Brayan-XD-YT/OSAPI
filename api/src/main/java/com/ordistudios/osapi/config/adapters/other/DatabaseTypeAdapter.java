package com.ordistudios.osapi.config.adapters.other;

import com.ordistudios.osapi.config.adapters.TypeAdapter;
import com.ordistudios.osapi.config.adapters.TypeAdapterHolder;
import com.ordistudios.osapi.database.DatabaseType;
import com.ordistudios.osapi.database.DatabaseTypes;

import java.lang.reflect.Type;
import java.util.List;

public final class DatabaseTypeAdapter implements TypeAdapter<DatabaseType, String> {

    @Override
    public DatabaseType deserialize(TypeAdapterHolder holder, Object input, Type type) {
        if (input instanceof DatabaseType databaseType) {
            return databaseType;
        }

        if (input instanceof String string) {
            return DatabaseTypes.fetch(string);
        }

        throw new IllegalArgumentException();
    }

    @Override
    public String serialize(TypeAdapterHolder holder, DatabaseType value, Type type) {
        return value.name();
    }

    @Override
    public List<String> values(Type type) {
        return DatabaseTypes.keys();
    }
}
