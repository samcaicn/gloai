package com.yunke.helper.newScript.core;
public final class ScriptStep$Action extends com.yunke.helper.newScript.core.ScriptStep {
    public static final int i = 8;
    private final String b;
    private final com.yunke.helper.newScript.core.PageNode c;
    private final kotlin.jvm.functions.Function1 d;
    private final boolean e;
    private final int f;
    private final boolean g;
    private final String h;

    static ScriptStep$Action()
    {
        return;
    }

    public ScriptStep$Action(String p2, com.yunke.helper.newScript.core.PageNode p3, kotlin.jvm.functions.Function1 p4, boolean p5, int p6, boolean p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "aiAgentDescription");
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        super.f = p6;
        super.g = p7;
        super.h = p8;
        return;
    }

    public synthetic ScriptStep$Action(String p2, com.yunke.helper.newScript.core.PageNode p3, kotlin.jvm.functions.Function1 p4, boolean p5, int p6, boolean p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 3;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        kotlin.jvm.functions.Function1 v6_1;
        int v9_2;
        int v7_1;
        com.yunke.helper.newScript.core.PageNode v5_1;
        String v3_1;
        int v8_1;
        String v4_1;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
            v8_1 = p7;
            v7_1 = p6;
            v6_1 = p5;
            v5_1 = p4;
            v4_1 = p3;
            v3_1 = p2;
        } else {
            v9_2 = p2;
            v8_1 = p7;
            v7_1 = p6;
            v6_1 = p5;
            v5_1 = p4;
            v4_1 = p3;
            v3_1 = p2;
        }
        this(v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_2);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.ScriptStep$Action n(com.yunke.helper.newScript.core.ScriptStep$Action p0, String p1, com.yunke.helper.newScript.core.PageNode p2, kotlin.jvm.functions.Function1 p3, boolean p4, int p5, boolean p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.c;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.d;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.e;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.f;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.g;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.h;
        }
        return p0.m(p1, p2, p3, p4, p5, p6, p7);
    }

    public String a()
    {
        return this.h;
    }

    public boolean b()
    {
        return this.g;
    }

    public int c()
    {
        return this.f;
    }

    public String d()
    {
        return this.b;
    }

    public boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.ScriptStep$Action)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).c)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).d)) {
                            if (this.e == ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).e) {
                                if (this.f == ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).f) {
                                    if (this.g == ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).g) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.newScript.core.ScriptStep$Action) p5).h)) {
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

    public final String f()
    {
        return this.b;
    }

    public final com.yunke.helper.newScript.core.PageNode g()
    {
        return this.c;
    }

    public final kotlin.jvm.functions.Function1 h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode());
        int v1_1 = this.e;
        boolean v2 = 1;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v0_6 = ((((v0_1 * 31) + v1_1) * 31) + Integer.hashCode(this.f));
        int v1_4 = this.g;
        if (v1_4 == 0) {
            v2 = v1_4;
        }
        return ((((v0_6 * 31) + v2) * 31) + this.h.hashCode());
    }

    public final boolean i()
    {
        return this.e;
    }

    public final int j()
    {
        return this.f;
    }

    public final boolean k()
    {
        return this.g;
    }

    public final String l()
    {
        return this.h;
    }

    public final com.yunke.helper.newScript.core.ScriptStep$Action m(String p10, com.yunke.helper.newScript.core.PageNode p11, kotlin.jvm.functions.Function1 p12, boolean p13, int p14, boolean p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "node");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "aiAgentDescription");
        return new com.yunke.helper.newScript.core.ScriptStep$Action(p10, p11, p12, p13, p14, p15, p16);
    }

    public final kotlin.jvm.functions.Function1 o()
    {
        return this.d;
    }

    public final com.yunke.helper.newScript.core.PageNode p()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.b;
        com.yunke.helper.newScript.core.PageNode v1 = this.c;
        kotlin.jvm.functions.Function1 v2 = this.d;
        boolean v3 = this.e;
        int v4 = this.f;
        boolean v5 = this.g;
        String v6 = this.h;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("Action(name=");
        v7_1.append(v0_0);
        v7_1.append(", node=");
        v7_1.append(v1);
        v7_1.append(", action=");
        v7_1.append(v2);
        v7_1.append(", optional=");
        v7_1.append(v3);
        v7_1.append(", maxRetry=");
        v7_1.append(v4);
        v7_1.append(", enableAiAgentFallback=");
        v7_1.append(v5);
        v7_1.append(", aiAgentDescription=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
