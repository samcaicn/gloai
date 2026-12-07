package com.yunke.helper.newScript.core;
public final class ScriptStep$Logic extends com.yunke.helper.newScript.core.ScriptStep {
    public static final int h = 8;
    private final String b;
    private final kotlin.jvm.functions.Function1 c;
    private final boolean d;
    private final int e;
    private final boolean f;
    private final String g;

    static ScriptStep$Logic()
    {
        return;
    }

    public ScriptStep$Logic(String p2, kotlin.jvm.functions.Function1 p3, boolean p4, int p5, boolean p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "aiAgentDescription");
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        super.f = p6;
        super.g = p7;
        return;
    }

    public synthetic ScriptStep$Logic(String p2, kotlin.jvm.functions.Function1 p3, boolean p4, int p5, boolean p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        int v6_1;
        int v7_1;
        String v3_1;
        String v4_1;
        int v8_2;
        kotlin.jvm.functions.Function1 v5_1;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
            v7_1 = p6;
            v6_1 = p5;
            v5_1 = p4;
            v4_1 = p3;
            v3_1 = p2;
        } else {
            v8_2 = p2;
            v7_1 = p6;
            v6_1 = p5;
            v5_1 = p4;
            v4_1 = p3;
            v3_1 = p2;
        }
        this(v3_1, v4_1, v5_1, v6_1, v7_1, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.ScriptStep$Logic m(com.yunke.helper.newScript.core.ScriptStep$Logic p0, String p1, kotlin.jvm.functions.Function1 p2, boolean p3, int p4, boolean p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.c;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.d;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.e;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.f;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.g;
        }
        return p0.l(p1, p2, p3, p4, p5, p6);
    }

    public String a()
    {
        return this.g;
    }

    public boolean b()
    {
        return this.f;
    }

    public int c()
    {
        return this.e;
    }

    public String d()
    {
        return this.b;
    }

    public boolean e()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.ScriptStep$Logic)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).c)) {
                        if (this.d == ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).d) {
                            if (this.e == ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).e) {
                                if (this.f == ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).f) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.newScript.core.ScriptStep$Logic) p5).g)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.b;
    }

    public final kotlin.jvm.functions.Function1 g()
    {
        return this.c;
    }

    public final boolean h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_10 = ((this.b.hashCode() * 31) + this.c.hashCode());
        int v1_0 = this.d;
        boolean v2 = 1;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v0_3 = ((((v0_10 * 31) + v1_0) * 31) + Integer.hashCode(this.e));
        int v1_3 = this.f;
        if (v1_3 == 0) {
            v2 = v1_3;
        }
        return ((((v0_3 * 31) + v2) * 31) + this.g.hashCode());
    }

    public final int i()
    {
        return this.e;
    }

    public final boolean j()
    {
        return this.f;
    }

    public final String k()
    {
        return this.g;
    }

    public final com.yunke.helper.newScript.core.ScriptStep$Logic l(String p9, kotlin.jvm.functions.Function1 p10, boolean p11, int p12, boolean p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "aiAgentDescription");
        return new com.yunke.helper.newScript.core.ScriptStep$Logic(p9, p10, p11, p12, p13, p14);
    }

    public final kotlin.jvm.functions.Function1 n()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.b;
        kotlin.jvm.functions.Function1 v1 = this.c;
        boolean v2 = this.d;
        int v3 = this.e;
        boolean v4 = this.f;
        String v5 = this.g;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("Logic(name=");
        v6_1.append(v0_0);
        v6_1.append(", action=");
        v6_1.append(v1);
        v6_1.append(", optional=");
        v6_1.append(v2);
        v6_1.append(", maxRetry=");
        v6_1.append(v3);
        v6_1.append(", enableAiAgentFallback=");
        v6_1.append(v4);
        v6_1.append(", aiAgentDescription=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
