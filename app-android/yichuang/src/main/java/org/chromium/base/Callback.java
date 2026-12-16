package org.chromium.base;

import WV.RunnableC1361kc;
import java.util.Optional;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface Callback {

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public abstract class Helper {
        public static void onBooleanResultFromNative(Callback callback, boolean z) {
            callback.a(Boolean.valueOf(z));
        }

        public static void onIntResultFromNative(Callback callback, int i) {
            callback.a(Integer.valueOf(i));
        }

        public static void onLongResultFromNative(Callback callback, long j) {
            callback.a(Long.valueOf(j));
        }

        public static void onObjectResultFromNative(Callback callback, Object obj) {
            callback.a(obj);
        }

        public static void onOptionalStringResultFromNative(Callback callback, boolean z, String str) {
            Optional empty;
            if (z) {
                empty = Optional.of(str);
            } else {
                empty = Optional.empty();
            }
            callback.a(empty);
        }

        public static void onTimeResultFromNative(Callback callback, long j) {
            callback.a(Long.valueOf(j));
        }

        public static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }

    default RunnableC1361kc b(Object obj) {
        return new RunnableC1361kc(this, obj);
    }

    /* renamed from: onResult, reason: merged with bridge method [inline-methods] */
    void a(Object obj);
}
