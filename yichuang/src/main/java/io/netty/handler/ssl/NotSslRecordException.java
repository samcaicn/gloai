package io.netty.handler.ssl;

import javax.net.ssl.SSLException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class NotSslRecordException extends SSLException {
    private static final long serialVersionUID = -4316784434770656841L;

    public NotSslRecordException() {
        super("");
    }

    public NotSslRecordException(String str) {
        super(str);
    }

    public NotSslRecordException(String str, Throwable th) {
        super(str, th);
    }

    public NotSslRecordException(Throwable th) {
        super(th);
    }
}
