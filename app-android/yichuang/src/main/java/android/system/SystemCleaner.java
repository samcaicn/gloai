package android.system;

import java.lang.ref.Cleaner;
import jdk.internal.ref.CleanerFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class SystemCleaner {
    private SystemCleaner() {
    }

    public static Cleaner cleaner() {
        return CleanerFactory.cleaner();
    }
}
