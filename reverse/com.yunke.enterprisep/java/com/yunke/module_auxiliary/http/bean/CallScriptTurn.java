package com.yunke.module_auxiliary.http.bean;
public final class CallScriptTurn implements java.io.Serializable {
    private final String role;
    private final String text;

    public CallScriptTurn(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.role = p2;
        this.text = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallScriptTurn copy$default(com.yunke.module_auxiliary.http.bean.CallScriptTurn p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.text;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.role;
    }

    public final String component2()
    {
        return this.text;
    }

    public final com.yunke.module_auxiliary.http.bean.CallScriptTurn copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        return new com.yunke.module_auxiliary.http.bean.CallScriptTurn(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.CallScriptTurn)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.module_auxiliary.http.bean.CallScriptTurn) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_auxiliary.http.bean.CallScriptTurn) p5).text)) {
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

    public final String getRole()
    {
        return this.role;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        return (this.text.hashCode() + (this.role.hashCode() * 31));
    }

    public String toString()
    {
        return g.m("CallScriptTurn(role=", this.role, ", text=", this.text, ")");
    }
}
