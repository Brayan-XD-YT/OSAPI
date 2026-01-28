package com.ordistudios.osapi.utils.featureflags.type;

import com.ordistudios.osapi.utils.featureflags.FeatureFlag;

public final class LongFlag extends FeatureFlag<Long> {
    public static final LongFlag TRANSFORMER = new LongFlag(0L);

    public LongFlag(Long def) {
        super(def);
    }

    @Override
    public Long transform(String string) {
        if (string == null) {
            return null;
        }

        return Long.parseLong(string);
    }
}
