package com.yunke.module_auxiliary.http.bean;
public final class CallScriptError implements java.io.Serializable {
    private final String code;
    private final String msg;

    public CallScriptError()
    {
        this(0, 0, 3, 0);
        return;
    }

    public CallScriptError(String p1, String p2)
    {
        this.code = p1;
        this.msg = p2;
        return;
    }

    public synthetic CallScriptError(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallScriptError copy$default(com.yunke.module_auxiliary.http.bean.CallScriptError p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.msg;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.msg;
    }

    public final com.yunke.module_auxiliary.http.bean.CallScriptError copy(String p2, String p3)
    {
        return new com.yunke.module_auxiliary.http.bean.CallScriptError(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.CallScriptError)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_auxiliary.http.bean.CallScriptError) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.module_auxiliary.http.bean.CallScriptError) p5).msg)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final String getMsg()
    {
        return this.msg;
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
        String v2 = this.msg;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return g.m("CallScriptError(code=", this.code, ", msg=", this.msg, ")");
    }
}
