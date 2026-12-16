package com.bytedance.pipeline.exception;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RequestInterceptException extends RuntimeException {
    private int code;

    public RequestInterceptException(String str, Throwable th) {
        super(str, th);
    }

    public RequestInterceptException(int i, String str, Throwable th) {
        super(str + ":[code:" + i + "]", th);
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }
}
