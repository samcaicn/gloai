package com.yunke.base.model;
public final class HttpStringDataResult10000 implements com.android.sdk.net.core.result.Result {
    private final String code;
    private final Object data;
    private final String message;

    public HttpStringDataResult10000(String p2, String p3, Object p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "code");
        this.message = p2;
        this.code = p3;
        this.data = p4;
        return;
    }

    public static synthetic com.yunke.base.model.HttpStringDataResult10000 copy$default(com.yunke.base.model.HttpStringDataResult10000 p0, String p1, String p2, Object p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.message;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.code;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.data;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.message;
    }

    public final String component2()
    {
        return this.code;
    }

    public final Object component3()
    {
        return this.data;
    }

    public final com.yunke.base.model.HttpStringDataResult10000 copy(String p1, String p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "code");
        com.yunke.base.model.HttpStringDataResult10000 v0_1 = new com.yunke.base.model.HttpStringDataResult10000;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.HttpStringDataResult10000)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.base.model.HttpStringDataResult10000) p5).message)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.base.model.HttpStringDataResult10000) p5).code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.base.model.HttpStringDataResult10000) p5).data)) {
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

    public Object getData()
    {
        return this.data;
    }

    public String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.message;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v0_2 = (((v0_4 * 31) + this.code.hashCode()) * 31);
        Object v3_1 = this.data;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public boolean isSuccess()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.getCode(), "10000");
    }

    public String toString()
    {
        String v0_0 = this.message;
        String v1 = this.code;
        String v4_3 = this.data;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("HttpStringDataResult10000(message=");
        v2_1.append(v0_0);
        v2_1.append(", code=");
        v2_1.append(v1);
        v2_1.append(", data=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
