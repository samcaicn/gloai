package com.yunke.helper.newScript.core;
public final class ScriptStep$Loop extends com.yunke.helper.newScript.core.ScriptStep {
    public static final com.yunke.helper.newScript.core.ScriptStep$Loop$Companion l;
    public static final int m;
    private final String b;
    private final kotlin.jvm.functions.Function1 c;
    private final kotlin.jvm.functions.Function3 d;
    private final kotlin.jvm.functions.Function4 e;
    private final com.yunke.helper.newScript.core.LoopErrorStrategy f;
    private final kotlin.jvm.functions.Function2 g;
    private final boolean h;
    private final int i;
    private final boolean j;
    private final String k;

    static ScriptStep$Loop()
    {
        com.yunke.helper.newScript.core.ScriptStep$Loop.l = new com.yunke.helper.newScript.core.ScriptStep$Loop$Companion(0);
        com.yunke.helper.newScript.core.ScriptStep$Loop.m = 8;
        return;
    }

    public ScriptStep$Loop(String p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function3 p4, kotlin.jvm.functions.Function4 p5, com.yunke.helper.newScript.core.LoopErrorStrategy p6, kotlin.jvm.functions.Function2 p7, boolean p8, int p9, boolean p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "iterator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "itemName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "itemSteps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onItemError");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "aiAgentDescription");
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        super.f = p6;
        super.g = p7;
        super.h = p8;
        super.i = p9;
        super.j = p10;
        super.k = p11;
        return;
    }

    public synthetic ScriptStep$Loop(String p14, kotlin.jvm.functions.Function1 p15, kotlin.jvm.functions.Function3 p16, kotlin.jvm.functions.Function4 p17, com.yunke.helper.newScript.core.LoopErrorStrategy p18, kotlin.jvm.functions.Function2 p19, boolean p20, int p21, boolean p22, String p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        kotlin.jvm.functions.Function3 v5;
        if ((p24 & 4) == 0) {
            v5 = p16;
        } else {
            v5 = com.yunke.helper.newScript.core.ScriptStep$Loop$a.a;
        }
        com.yunke.helper.newScript.core.LoopErrorStrategy v7;
        if ((p24 & 16) == 0) {
            v7 = p18;
        } else {
            v7 = com.yunke.helper.newScript.core.LoopErrorStrategy.a;
        }
        kotlin.jvm.functions.Function2 v8;
        if ((p24 & 32) == 0) {
            v8 = p19;
        } else {
            v8 = 0;
        }
        boolean v9;
        if ((p24 & 64) == 0) {
            v9 = p20;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p24 & 128) == 0) {
            v10 = p21;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p24 & 256) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p24 & 512) == 0) {
            v12 = p23;
        } else {
            v12 = p14;
        }
        this(p14, p15, v5, p17, v7, v8, v9, v10, v11, v12);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.ScriptStep$Loop q(com.yunke.helper.newScript.core.ScriptStep$Loop p0, String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function3 p3, kotlin.jvm.functions.Function4 p4, com.yunke.helper.newScript.core.LoopErrorStrategy p5, kotlin.jvm.functions.Function2 p6, boolean p7, int p8, boolean p9, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.c;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.d;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.e;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.f;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.g;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.h;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.i;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.j;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.k;
        }
        return p0.p(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public String a()
    {
        return this.k;
    }

    public boolean b()
    {
        return this.j;
    }

    public int c()
    {
        return this.i;
    }

    public String d()
    {
        return this.b;
    }

    public boolean e()
    {
        return this.h;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.ScriptStep$Loop)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).c)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).d)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).e)) {
                                if (this.f == ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).f) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).g)) {
                                        if (this.h == ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).h) {
                                            if (this.i == ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).i) {
                                                if (this.j == ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).j) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.newScript.core.ScriptStep$Loop) p5).k)) {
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

    public final String g()
    {
        return this.k;
    }

    public final kotlin.jvm.functions.Function1 h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31);
        int v1_5 = this.g;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_7 = this.h;
        boolean v2 = 1;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        int v0_13 = (((((v0_7 + v1_6) * 31) + v1_7) * 31) + Integer.hashCode(this.i));
        int v1_11 = this.j;
        if (v1_11 == 0) {
            v2 = v1_11;
        }
        return ((((v0_13 * 31) + v2) * 31) + this.k.hashCode());
    }

    public final kotlin.jvm.functions.Function3 i()
    {
        return this.d;
    }

    public final kotlin.jvm.functions.Function4 j()
    {
        return this.e;
    }

    public final com.yunke.helper.newScript.core.LoopErrorStrategy k()
    {
        return this.f;
    }

    public final kotlin.jvm.functions.Function2 l()
    {
        return this.g;
    }

    public final boolean m()
    {
        return this.h;
    }

    public final int n()
    {
        return this.i;
    }

    public final boolean o()
    {
        return this.j;
    }

    public final com.yunke.helper.newScript.core.ScriptStep$Loop p(String p13, kotlin.jvm.functions.Function1 p14, kotlin.jvm.functions.Function3 p15, kotlin.jvm.functions.Function4 p16, com.yunke.helper.newScript.core.LoopErrorStrategy p17, kotlin.jvm.functions.Function2 p18, boolean p19, int p20, boolean p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "iterator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "itemName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "itemSteps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onItemError");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "aiAgentDescription");
        return new com.yunke.helper.newScript.core.ScriptStep$Loop(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public final kotlin.jvm.functions.Function3 r()
    {
        return this.d;
    }

    public final kotlin.jvm.functions.Function4 s()
    {
        return this.e;
    }

    public final kotlin.jvm.functions.Function1 t()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.b;
        kotlin.jvm.functions.Function1 v1 = this.c;
        kotlin.jvm.functions.Function3 v2 = this.d;
        kotlin.jvm.functions.Function4 v3 = this.e;
        com.yunke.helper.newScript.core.LoopErrorStrategy v4 = this.f;
        kotlin.jvm.functions.Function2 v5 = this.g;
        boolean v6 = this.h;
        int v7 = this.i;
        boolean v8 = this.j;
        String v9 = this.k;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("Loop(name=");
        v10_1.append(v0_0);
        v10_1.append(", iterator=");
        v10_1.append(v1);
        v10_1.append(", itemName=");
        v10_1.append(v2);
        v10_1.append(", itemSteps=");
        v10_1.append(v3);
        v10_1.append(", onItemError=");
        v10_1.append(v4);
        v10_1.append(", onItemFailed=");
        v10_1.append(v5);
        v10_1.append(", optional=");
        v10_1.append(v6);
        v10_1.append(", maxRetry=");
        v10_1.append(v7);
        v10_1.append(", enableAiAgentFallback=");
        v10_1.append(v8);
        v10_1.append(", aiAgentDescription=");
        v10_1.append(v9);
        v10_1.append(")");
        return v10_1.toString();
    }

    public final com.yunke.helper.newScript.core.LoopErrorStrategy u()
    {
        return this.f;
    }

    public final kotlin.jvm.functions.Function2 v()
    {
        return this.g;
    }
}
