package com.yunke.tingwuasr.sdk;
public final class PhraseException extends java.lang.Exception {
    private final String code;
    private final String message;

    public PhraseException(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        String v0_4 = new StringBuilder("[");
        v0_4.append(p3);
        v0_4.append("] ");
        v0_4.append(p4);
        super(v0_4.toString());
        super.code = p3;
        super.message = p4;
        return;
    }

    public final String getCode()
    {
        return this.code;
    }

    public String getMessage()
    {
        return this.message;
    }
}
