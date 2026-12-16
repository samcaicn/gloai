package java.nio.file.spi;

import java.io.IOException;
import java.nio.file.Path;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class FileTypeDetector {
    public abstract String probeContentType(Path path) throws IOException;

    private static Void checkPermission() {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("fileTypeDetector"));
            return null;
        }
        return null;
    }

    private FileTypeDetector(Void ignore) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FileTypeDetector() {
        this(checkPermission());
    }
}
