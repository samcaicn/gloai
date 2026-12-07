package com.yunke.helper.assistreply.session;
public final class StartCheckResult$Proceed extends com.yunke.helper.assistreply.session.StartCheckResult {
    public static final int d;
    private final com.yunke.helper.accessibility.chatdetect.VisibleMessage b;
    private final boolean c;

    static StartCheckResult$Proceed()
    {
        return;
    }

    public StartCheckResult$Proceed(com.yunke.helper.accessibility.chatdetect.VisibleMessage p2, boolean p3)
    {
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.session.StartCheckResult$Proceed d(com.yunke.helper.assistreply.session.StartCheckResult$Proceed p0, com.yunke.helper.accessibility.chatdetect.VisibleMessage p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.c(p1, p2);
    }

    public final com.yunke.helper.accessibility.chatdetect.VisibleMessage a()
    {
        return this.b;
    }

    public final boolean b()
    {
        return this.c;
    }

    public final com.yunke.helper.assistreply.session.StartCheckResult$Proceed c(com.yunke.helper.accessibility.chatdetect.VisibleMessage p2, boolean p3)
    {
        return new com.yunke.helper.assistreply.session.StartCheckResult$Proceed(p2, p3);
    }

    public final boolean e()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.session.StartCheckResult$Proceed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.session.StartCheckResult$Proceed) p5).b)) {
                    if (this.c == ((com.yunke.helper.assistreply.session.StartCheckResult$Proceed) p5).c) {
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

    public final com.yunke.helper.accessibility.chatdetect.VisibleMessage f()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        int v1 = this.c;
        if (v1 != 0) {
            v1 = 1;
        }
        return ((v0_1 * 31) + v1);
    }

    public String toString()
    {
        String v0_0 = this.b;
        boolean v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Proceed(lastMessage=");
        v2_1.append(v0_0);
        v2_1.append(", hasCustomerMessage=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
