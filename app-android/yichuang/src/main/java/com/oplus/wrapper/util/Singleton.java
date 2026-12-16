package com.oplus.wrapper.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class Singleton<T> {
    private final android.util.Singleton<T> mSingleton = new android.util.Singleton<T>() { // from class: com.oplus.wrapper.util.Singleton.1
        protected T create() {
            return (T) Singleton.this.create();
        }
    };

    protected abstract T create();

    public final T get() {
        return (T) this.mSingleton.get();
    }
}
