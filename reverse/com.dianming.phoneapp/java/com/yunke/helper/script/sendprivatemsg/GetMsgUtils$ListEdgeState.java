package com.yunke.helper.script.sendprivatemsg;
public final class GetMsgUtils$ListEdgeState {
    public static final int e = 8;
    private String a;
    private int b;
    private String c;
    private int d;

    static GetMsgUtils$ListEdgeState()
    {
        return;
    }

    public GetMsgUtils$ListEdgeState()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetMsgUtils$ListEdgeState(String p2, int p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lastTopItemMarker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lastBottomItemMarker");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic GetMsgUtils$ListEdgeState(String p3, int p4, String p5, int p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p3 = "";
        }
        if ((p7 & 2) != 0) {
            p4 = 0;
        }
        if ((p7 & 4) != 0) {
            p5 = "";
        }
        if ((p7 & 8) != 0) {
            p6 = 0;
        }
        this(p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState f(com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p0, String p1, int p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState e(String p2, int p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lastTopItemMarker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lastBottomItemMarker");
        return new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) p5).a)) {
                    if (this.b == ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) p5).c)) {
                            if (this.d == ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) p5).d) {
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

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d));
    }

    public final int i()
    {
        return this.d;
    }

    public final int j()
    {
        return this.b;
    }

    public final void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void m(int p1)
    {
        this.d = p1;
        return;
    }

    public final void n(int p1)
    {
        this.b = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v2 = this.c;
        int v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ListEdgeState(lastTopItemMarker=");
        v4_1.append(v0_0);
        v4_1.append(", repeatedTopItemCount=");
        v4_1.append(v1);
        v4_1.append(", lastBottomItemMarker=");
        v4_1.append(v2);
        v4_1.append(", repeatedBottomItemCount=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
