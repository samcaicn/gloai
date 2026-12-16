package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.jni_zero.JNINamespace;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class BaseFeatureMap extends FeatureMap {
    private static final BaseFeatureMap sInstance = new BaseFeatureMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        long getNativeMap();
    }

    private BaseFeatureMap() {
    }

    public static BaseFeatureMap getInstance() {
        return sInstance;
    }

    public static boolean isEnabled(String featureName) {
        return getInstance().isEnabledInNative(featureName);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap
    protected long getNativeMap() {
        return BaseFeatureMapJni.get().getNativeMap();
    }
}
