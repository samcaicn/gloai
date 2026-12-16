package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Bundle {
    private final android.os.Bundle mBundle;

    public Bundle(android.os.Bundle bundle) {
        this.mBundle = bundle;
    }

    public void putObject(String key, Object value) {
        this.mBundle.putObject(key, value);
    }

    public int getSize() {
        return this.mBundle.getSize();
    }
}
