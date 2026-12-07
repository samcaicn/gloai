package com.yunke.repository.net.model;
public class RequestCallBack implements java.io.Serializable {
    private final String code;
    private final Object data;
    private final String message;
    private final Throwable throwable;

    public RequestCallBack()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public RequestCallBack(Object p1, String p2, String p3, Throwable p4)
    {
        this.data = p1;
        this.code = p2;
        this.message = p3;
        this.throwable = p4;
        return;
    }

    public synthetic RequestCallBack(Object p2, String p3, String p4, Throwable p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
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

    public Throwable getThrowable()
    {
        return this.throwable;
    }

    public final boolean isSuccess()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.getCode(), "10000");
    }

    public String toString()
    {
        String v0_0 = this.getData();
        String v1 = this.getCode();
        String v2 = this.getMessage();
        Throwable v3 = this.getThrowable();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ApiResponse(data=");
        v4_1.append(v0_0);
        v4_1.append(", code=");
        v4_1.append(v1);
        v4_1.append(", message=");
        v4_1.append(v2);
        v4_1.append(", error=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
