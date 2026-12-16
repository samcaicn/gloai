package dalvik.system;

import java.util.Objects;
import java.util.zip.ZipException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class ZipPathValidator {
    public static final Callback DEFAULT = new Callback() { // from class: dalvik.system.ZipPathValidator.1
    };
    private static volatile Callback sInstance = DEFAULT;

    public static void clearCallback() {
        sInstance = DEFAULT;
    }

    public static void setCallback(Callback callback) {
        sInstance = (Callback) Objects.requireNonNull(callback);
    }

    public static Callback getInstance() {
        return sInstance;
    }

    public static boolean isClear() {
        return sInstance.equals(DEFAULT);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Callback {
        default void onZipEntryAccess(String path) throws ZipException {
        }
    }

    private ZipPathValidator() {
    }
}
