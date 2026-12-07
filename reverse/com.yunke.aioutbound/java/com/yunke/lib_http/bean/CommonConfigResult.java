package com.yunke.lib_http.bean;
public final class CommonConfigResult implements java.io.Serializable {
    private Double code;
    private Object data;
    private String message;
    private boolean success;

    public CommonConfigResult()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CommonConfigResult(Double p1, String p2, boolean p3, Object p4)
    {
        this.code = p1;
        this.message = p2;
        this.success = p3;
        this.data = p4;
        return;
    }

    public synthetic CommonConfigResult(Double p3, String p4, boolean p5, Object p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p3 = Double.valueOf(0);
        }
        if ((p7 & 2) != 0) {
            p4 = 0;
        }
        if ((p7 & 4) != 0) {
            p5 = 0;
        }
        if ((p7 & 8) != 0) {
            p6 = 0;
        }
        this(p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.lib_http.bean.CommonConfigResult copy$default(com.yunke.lib_http.bean.CommonConfigResult p0, Double p1, String p2, boolean p3, Object p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.success;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.data;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final Double component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final boolean component3()
    {
        return this.success;
    }

    public final Object component4()
    {
        return this.data;
    }

    public final com.yunke.lib_http.bean.CommonConfigResult copy(Double p1, String p2, boolean p3, Object p4)
    {
        this = new com.yunke.lib_http.bean.CommonConfigResult;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.bean.CommonConfigResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.lib_http.bean.CommonConfigResult) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.lib_http.bean.CommonConfigResult) p5).message)) {
                        if (this.success == ((com.yunke.lib_http.bean.CommonConfigResult) p5).success) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.lib_http.bean.CommonConfigResult) p5).data)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final Double getCode()
    {
        return this.code;
    }

    public final Object getData()
    {
        return this.data;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.code;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        boolean v3_0;
        int v0_6 = (v0_5 * 31);
        boolean v3_2 = this.message;
        if (v3_2) {
            v3_0 = v3_2.hashCode();
        } else {
            v3_0 = 0;
        }
        int v0_3 = qq0.c(((v0_6 + v3_0) * 31), 31, this.success);
        Object v4_1 = this.data;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setCode(Double p1)
    {
        this.code = p1;
        return;
    }

    public final void setData(Object p1)
    {
        this.data = p1;
        return;
    }

    public final void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public final void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.code;
        String v1 = this.message;
        boolean v2 = this.success;
        String v5_3 = this.data;
        StringBuilder v3_1 = new StringBuilder("CommonConfigResult(code=");
        v3_1.append(v0_0);
        v3_1.append(", message=");
        v3_1.append(v1);
        v3_1.append(", success=");
        v3_1.append(v2);
        v3_1.append(", data=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
