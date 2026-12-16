package sun.nio.ch;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import jdk.internal.util.StaticProperty;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class UnixDomainSocketsUtil {
    private UnixDomainSocketsUtil() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Charset getCharset() {
        return StandardCharsets.UTF_8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getTempDir() {
        return StaticProperty.javaIoTmpDir();
    }
}
