package android.net.connectivity.org.chromium.base;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface Callback<T> {
    /* renamed from: onResult, reason: merged with bridge method [inline-methods] */
    void lambda$bind$0(T t);

    default Runnable bind(final T result) {
        return new Runnable() { // from class: android.net.connectivity.org.chromium.base.Callback$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Callback.this.lambda$bind$0(result);
            }
        };
    }

    static <T> void runNullSafe(Callback<T> callback, T object) {
        if (callback != null) {
            callback.lambda$bind$0(object);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Helper {
        static void onObjectResultFromNative(Callback callback, Object result) {
            callback.lambda$bind$0(result);
        }

        static void onBooleanResultFromNative(Callback callback, boolean result) {
            callback.lambda$bind$0(Boolean.valueOf(result));
        }

        static void onIntResultFromNative(Callback callback, int result) {
            callback.lambda$bind$0(Integer.valueOf(result));
        }

        static void onLongResultFromNative(Callback callback, long result) {
            callback.lambda$bind$0(Long.valueOf(result));
        }

        static void onTimeResultFromNative(Callback callback, long result) {
            callback.lambda$bind$0(Long.valueOf(result));
        }

        static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }
}
