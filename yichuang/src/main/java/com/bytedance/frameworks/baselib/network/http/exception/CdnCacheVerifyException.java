package com.bytedance.frameworks.baselib.network.http.exception;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CdnCacheVerifyException extends IOException {
    public CdnCacheVerifyException() {
    }

    public CdnCacheVerifyException(String str) {
        super(str);
    }

    public CdnCacheVerifyException(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public CdnCacheVerifyException(Throwable th) {
        initCause(th);
    }
}
