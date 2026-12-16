package com.android.okhttp;

import com.android.okhttp.ConnectionSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public class ConnectionSpecs {
    private ConnectionSpecs() {
    }

    public static ConnectionSpec.Builder builder(boolean tls) {
        return new ConnectionSpec.Builder(tls);
    }
}
