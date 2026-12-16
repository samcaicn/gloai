package com.bytedance.frameworks.baselib.network.http.exception;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NotAllowUseNetworkException extends IOException {
    private static final long serialVersionUID = -210264743726619965L;

    public NotAllowUseNetworkException() {
    }

    public NotAllowUseNetworkException(String str) {
        super(str);
    }

    public NotAllowUseNetworkException(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public NotAllowUseNetworkException(Throwable th) {
        initCause(th);
    }
}
