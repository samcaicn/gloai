package org.apache.xml.serializer.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class WrappedRuntimeException extends RuntimeException {
    static final long serialVersionUID = 7140414456714658073L;
    private Exception m_exception;

    public WrappedRuntimeException(Exception e) {
        super(e.getMessage());
        this.m_exception = e;
    }

    public WrappedRuntimeException(String msg, Exception e) {
        super(msg);
        this.m_exception = e;
    }

    public Exception getException() {
        return this.m_exception;
    }
}
