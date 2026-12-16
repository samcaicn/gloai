package jdk.internal.ref;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class CleanerFactory {
    private static final java.lang.ref.Cleaner commonCleaner = java.lang.ref.Cleaner.createSystemCleaner();

    public static java.lang.ref.Cleaner cleaner() {
        return commonCleaner;
    }
}
