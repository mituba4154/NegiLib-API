package org.mituba01.negilib.api.asset;

import java.io.IOException;
import java.io.InputStream;

// ネストした公開enumからKotlin固有型を漏らさないためJavaで保持する。
public interface ResourcePackSource {
    String id();
    InputStream open() throws IOException;
    Kind kind();
    enum Kind { ZIP, DIRECTORY_ARCHIVE, GENERATED }
}
