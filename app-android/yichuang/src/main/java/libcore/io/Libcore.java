package libcore.io;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class Libcore {
    public static final Os rawOs = new Linux();
    public static volatile Os os = new BlockGuardOs(rawOs);

    private Libcore() {
    }

    public static Os getOs() {
        return os;
    }

    public static boolean compareAndSetOs(Os expect, Os update) {
        boolean result;
        Objects.requireNonNull(update);
        if (os != expect) {
            return false;
        }
        synchronized (Libcore.class) {
            result = os == expect;
            if (result) {
                os = update;
            }
        }
        return result;
    }
}
