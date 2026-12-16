package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.jni_zero.JNINamespace;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class PathService {
    public static final int DIR_MODULE = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        void override(int i, String str);
    }

    private PathService() {
    }

    public static void override(int what, String path) {
        PathServiceJni.get().override(what, path);
    }
}
