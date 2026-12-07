package com.yunke.helper.assistreply.session;
public final class CurrentScreen {
    public static final int e;
    private final String a;
    private final com.yunke.helper.assistreply.session.ScreenType b;
    private final String c;
    private final long d;

    static CurrentScreen()
    {
        return;
    }

    public CurrentScreen(String p2, com.yunke.helper.assistreply.session.ScreenType p3, String p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "screenType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic CurrentScreen(String p7, com.yunke.helper.assistreply.session.ScreenType p8, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p10 = System.currentTimeMillis();
        }
        this(p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.helper.assistreply.session.CurrentScreen f(com.yunke.helper.assistreply.session.CurrentScreen p0, String p1, com.yunke.helper.assistreply.session.ScreenType p2, String p3, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.assistreply.session.ScreenType b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final long d()
    {
        return this.d;
    }

    public final com.yunke.helper.assistreply.session.CurrentScreen e(String p8, com.yunke.helper.assistreply.session.ScreenType p9, String p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "screenType");
        return new com.yunke.helper.assistreply.session.CurrentScreen(p8, p9, p10, p11);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.assistreply.session.CurrentScreen)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.assistreply.session.CurrentScreen) p8).a)) {
                    if (this.b == ((com.yunke.helper.assistreply.session.CurrentScreen) p8).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.session.CurrentScreen) p8).c)) {
                            if (this.d == ((com.yunke.helper.assistreply.session.CurrentScreen) p8).d) {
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
        int v0_6;
        int v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v0_2 = (((v0_6 * 31) + this.b.hashCode()) * 31);
        String v2_0 = this.c;
        if (v2_0 != null) {
            v1_0 = v2_0.hashCode();
        }
        return (((v0_2 + v1_0) * 31) + Long.hashCode(this.d));
    }

    public final com.yunke.helper.assistreply.session.ScreenType i()
    {
        return this.b;
    }

    public final long j()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.assistreply.session.ScreenType v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("CurrentScreen(packageName=");
        v5_1.append(v0_0);
        v5_1.append(", screenType=");
        v5_1.append(v1);
        v5_1.append(", conversationTitle=");
        v5_1.append(v2);
        v5_1.append(", updatedAt=");
        v5_1.append(v3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
