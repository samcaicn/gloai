package com.yunke.helper.assistreply.context;
public final class AiContext {
    public static final int h = 8;
    private final String a;
    private final java.util.List b;
    private final java.util.List c;
    private final String d;
    private final java.util.List e;
    private final boolean f;
    private final int g;

    static AiContext()
    {
        return;
    }

    public AiContext(String p2, java.util.List p3, java.util.List p4, String p5, java.util.List p6, boolean p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionTurns");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "visibleMessages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "basisMessages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.context.AiContext i(com.yunke.helper.assistreply.context.AiContext p0, String p1, java.util.List p2, java.util.List p3, String p4, java.util.List p5, boolean p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.context.AiContext)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.assistreply.context.AiContext) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.context.AiContext) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.context.AiContext) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.assistreply.context.AiContext) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.assistreply.context.AiContext) p5).e)) {
                                    if (this.f == ((com.yunke.helper.assistreply.context.AiContext) p5).f) {
                                        if (this.g == ((com.yunke.helper.assistreply.context.AiContext) p5).g) {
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

    public final boolean f()
    {
        return this.f;
    }

    public final int g()
    {
        return this.g;
    }

    public final com.yunke.helper.assistreply.context.AiContext h(String p10, java.util.List p11, java.util.List p12, String p13, java.util.List p14, boolean p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "sessionTurns");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "visibleMessages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "basisMessages");
        return new com.yunke.helper.assistreply.context.AiContext(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v0_6 = ((((((((v0_9 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        int v1_6 = this.f;
        if (v1_6 != 0) {
            v1_6 = 1;
        }
        return ((((v0_6 * 31) + v1_6) * 31) + Integer.hashCode(this.g));
    }

    public final String j()
    {
        return this.d;
    }

    public final boolean k()
    {
        return this.f;
    }

    public final java.util.List l()
    {
        return this.e;
    }

    public final String m()
    {
        return this.a;
    }

    public final java.util.List n()
    {
        return this.b;
    }

    public final int o()
    {
        return this.g;
    }

    public final java.util.List p()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        java.util.List v2 = this.c;
        String v3 = this.d;
        java.util.List v4 = this.e;
        boolean v5 = this.f;
        int v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("AiContext(previousSummary=");
        v7_1.append(v0_0);
        v7_1.append(", sessionTurns=");
        v7_1.append(v1);
        v7_1.append(", visibleMessages=");
        v7_1.append(v2);
        v7_1.append(", agentId=");
        v7_1.append(v3);
        v7_1.append(", basisMessages=");
        v7_1.append(v4);
        v7_1.append(", basisIsMulti=");
        v7_1.append(v5);
        v7_1.append(", taskMaxChars=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
