package com.yunke.helper.action;
final class WechatScriptLableUtil$ListEdgeState {
    private String a;
    private int b;

    public WechatScriptLableUtil$ListEdgeState()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WechatScriptLableUtil$ListEdgeState(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lastBottomItemMarker");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic WechatScriptLableUtil$ListEdgeState(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState d(com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState c(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lastBottomItemMarker");
        return new com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState(p2, p3);
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState) p5).a)) {
                    if (this.b == ((com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState) p5).b) {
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

    public final int f()
    {
        return this.b;
    }

    public final void g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void h(int p1)
    {
        this.b = p1;
        return;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + Integer.hashCode(this.b));
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ListEdgeState(lastBottomItemMarker=");
        v0_1.append(this.a);
        v0_1.append(", repeatedBottomItemCount=");
        v0_1.append(this.b);
        v0_1.append(41);
        return v0_1.toString();
    }
}
