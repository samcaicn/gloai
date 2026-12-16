package java.nio.charset.spi;

import java.nio.charset.Charset;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CharsetProvider {
    public abstract Charset charsetForName(String str);

    public abstract Iterator<Charset> charsets();

    private static Void checkPermission() {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("charsetProvider"));
            return null;
        }
        return null;
    }

    private CharsetProvider(Void ignore) {
    }

    protected CharsetProvider() {
        this(checkPermission());
    }
}
