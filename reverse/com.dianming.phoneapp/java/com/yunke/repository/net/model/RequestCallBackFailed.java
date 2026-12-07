package com.yunke.repository.net.model;
public final class RequestCallBackFailed extends com.yunke.repository.net.model.RequestCallBack {
    private final String code;
    private final String message;

    public RequestCallBackFailed(String p8, String p9)
    {
        com.yunke.repository.net.model.RequestCallBackFailed v0_1 = super(0, p8, p9, 0, 9, 0);
        v0_1.code = p8;
        v0_1.message = p9;
        return;
    }

    public static synthetic com.yunke.repository.net.model.RequestCallBackFailed copy$default(com.yunke.repository.net.model.RequestCallBackFailed p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.repository.net.model.RequestCallBackFailed copy(String p2, String p3)
    {
        return new com.yunke.repository.net.model.RequestCallBackFailed(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.net.model.RequestCallBackFailed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.repository.net.model.RequestCallBackFailed) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.net.model.RequestCallBackFailed) p5).message)) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public String getCode()
    {
        return this.code;
    }

    public String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.code;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.message;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.code;
        String v1 = this.message;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("RequestCallBackFailed(code=");
        v2_1.append(v0_0);
        v2_1.append(", message=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
