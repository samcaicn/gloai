package android.window;

import android.os.SystemProperties;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface OnBackInvokedDispatcher {
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final int PRIORITY_DEFAULT = 0;
    public static final int PRIORITY_OVERLAY = 1000000;
    public static final int PRIORITY_SYSTEM = -1;
    public static final String TAG = "OnBackInvokedDispatcher";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public @interface Priority {
    }

    void registerOnBackInvokedCallback(int i, OnBackInvokedCallback onBackInvokedCallback);

    void unregisterOnBackInvokedCallback(OnBackInvokedCallback onBackInvokedCallback);

    default void registerSystemOnBackInvokedCallback(OnBackInvokedCallback callback) {
    }

    default void setImeOnBackInvokedDispatcher(ImeOnBackInvokedDispatcher imeDispatcher) {
    }
}
