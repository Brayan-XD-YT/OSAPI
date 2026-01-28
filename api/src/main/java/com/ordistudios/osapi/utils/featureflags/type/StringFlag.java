package com.ordistudios.osapi.utils.featureflags.type;

import com.ordistudios.osapi.utils.featureflags.FeatureFlag;

public final class StringFlag extends FeatureFlag<String> {
    public static final StringFlag TRANSFORMER = new StringFlag("");

    public StringFlag(String def) {
        super(def);
    }

    @Override
    public String transform(String string) {
        return string;
    }
}
