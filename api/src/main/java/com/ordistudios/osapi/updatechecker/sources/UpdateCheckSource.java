package com.ordistudios.osapi.updatechecker.sources;

import com.ordistudios.osapi.updatechecker.ArtifactVersion;
import com.ordistudios.osapi.updatechecker.UpdateCheck;

public interface UpdateCheckSource {

    UpdateCheck check(ArtifactVersion current);
}
