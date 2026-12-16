package sun.nio.fs;

import java.nio.file.FileSystems;
import java.nio.file.spi.FileSystemProvider;
import java.nio.file.spi.FileTypeDetector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DefaultFileTypeDetector {
    private DefaultFileTypeDetector() {
    }

    public static FileTypeDetector create() {
        FileSystemProvider provider = FileSystems.getDefault().provider();
        return ((UnixFileSystemProvider) provider).getFileTypeDetector();
    }
}
