package com.yunke.module_auxiliary.http.bean;
public final class CallScriptDelta implements java.io.Serializable {
    private final String text;

    public CallScriptDelta()
    {
        this(0, 1, 0);
        return;
    }

    public CallScriptDelta(String p1)
    {
        this.text = p1;
        return;
    }

    public synthetic CallScriptDelta(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallScriptDelta copy$default(com.yunke.module_auxiliary.http.bean.CallScriptDelta p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.text;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.text;
    }

    public final com.yunke.module_auxiliary.http.bean.CallScriptDelta copy(String p2)
    {
        return new com.yunke.module_auxiliary.http.bean.CallScriptDelta(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.CallScriptDelta)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_auxiliary.http.bean.CallScriptDelta) p4).text)) {
                    return 1;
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

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.text;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        return g.k("CallScriptDelta(text=", this.text, ")");
    }
}
