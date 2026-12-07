package com.yunke.home.model.response;
public final class HBHttpResult implements com.android.sdk.net.core.result.Result {
    private final String code;
    private final Object data;
    private final String message;

    public HBHttpResult(Object p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "code");
        this.data = p2;
        this.code = p3;
        this.message = p4;
        return;
    }

    public String getCode()
    {
        return this.code;
    }

    public Object getData()
    {
        return this.data;
    }

    public String getMessage()
    {
        return this.message;
    }

    public boolean isSuccess()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.getCode(), "0");
    }
}
