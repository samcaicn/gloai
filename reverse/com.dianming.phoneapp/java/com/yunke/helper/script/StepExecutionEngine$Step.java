package com.yunke.helper.script;
public final class StepExecutionEngine$Step {
    public static final int h = 8;
    private final String a;
    private final kotlin.jvm.functions.Function2 b;
    private final kotlin.jvm.functions.Function2 c;
    private final kotlin.jvm.functions.Function2 d;
    private final int e;
    private final kotlin.jvm.functions.Function2 f;
    private final kotlin.jvm.functions.Function5 g;

    static StepExecutionEngine$Step()
    {
        return;
    }

    public StepExecutionEngine$Step(String p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function2 p4, kotlin.jvm.functions.Function2 p5, int p6, kotlin.jvm.functions.Function2 p7, kotlin.jvm.functions.Function5 p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "action");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic StepExecutionEngine$Step(String p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function2 p4, kotlin.jvm.functions.Function2 p5, int p6, kotlin.jvm.functions.Function2 p7, kotlin.jvm.functions.Function5 p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 3;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        kotlin.jvm.functions.Function5 v9_2;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
        } else {
            v9_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, v9_2);
        return;
    }

    public static synthetic com.yunke.helper.script.StepExecutionEngine$Step i(com.yunke.helper.script.StepExecutionEngine$Step p0, String p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function2 p4, int p5, kotlin.jvm.functions.Function2 p6, kotlin.jvm.functions.Function5 p7, int p8, Object p9)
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

    public final kotlin.jvm.functions.Function2 b()
    {
        return this.b;
    }

    public final kotlin.jvm.functions.Function2 c()
    {
        return this.c;
    }

    public final kotlin.jvm.functions.Function2 d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.StepExecutionEngine$Step)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).d)) {
                                if (this.e == ((com.yunke.helper.script.StepExecutionEngine$Step) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.script.StepExecutionEngine$Step) p5).g)) {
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

    public final kotlin.jvm.functions.Function2 f()
    {
        return this.f;
    }

    public final kotlin.jvm.functions.Function5 g()
    {
        return this.g;
    }

    public final com.yunke.helper.script.StepExecutionEngine$Step h(String p10, kotlin.jvm.functions.Function2 p11, kotlin.jvm.functions.Function2 p12, kotlin.jvm.functions.Function2 p13, int p14, kotlin.jvm.functions.Function2 p15, kotlin.jvm.functions.Function5 p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "action");
        return new com.yunke.helper.script.StepExecutionEngine$Step(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        kotlin.jvm.functions.Function5 v1_0;
        int v0_13 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        kotlin.jvm.functions.Function5 v1_10 = this.c;
        int v2 = 0;
        if (v1_10 != null) {
            v1_0 = v1_10.hashCode();
        } else {
            v1_0 = 0;
        }
        kotlin.jvm.functions.Function5 v1_2;
        int v0_2 = ((v0_13 + v1_0) * 31);
        kotlin.jvm.functions.Function5 v1_1 = this.d;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        kotlin.jvm.functions.Function5 v1_6;
        int v0_7 = ((((v0_2 + v1_2) * 31) + Integer.hashCode(this.e)) * 31);
        kotlin.jvm.functions.Function5 v1_5 = this.f;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_7 + v1_6) * 31);
        kotlin.jvm.functions.Function5 v1_7 = this.g;
        if (v1_7 != null) {
            v2 = v1_7.hashCode();
        }
        return (v0_10 + v2);
    }

    public final kotlin.jvm.functions.Function2 j()
    {
        return this.b;
    }

    public final kotlin.jvm.functions.Function5 k()
    {
        return this.g;
    }

    public final kotlin.jvm.functions.Function2 l()
    {
        return this.f;
    }

    public final int m()
    {
        return this.e;
    }

    public final String n()
    {
        return this.a;
    }

    public final kotlin.jvm.functions.Function2 o()
    {
        return this.d;
    }

    public final kotlin.jvm.functions.Function2 p()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        kotlin.jvm.functions.Function2 v1 = this.b;
        kotlin.jvm.functions.Function2 v2 = this.c;
        kotlin.jvm.functions.Function2 v3 = this.d;
        int v4 = this.e;
        kotlin.jvm.functions.Function2 v5 = this.f;
        kotlin.jvm.functions.Function5 v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("Step(name=");
        v7_1.append(v0_0);
        v7_1.append(", action=");
        v7_1.append(v1);
        v7_1.append(", verify=");
        v7_1.append(v2);
        v7_1.append(", onRollback=");
        v7_1.append(v3);
        v7_1.append(", maxRetry=");
        v7_1.append(v4);
        v7_1.append(", canSkip=");
        v7_1.append(v5);
        v7_1.append(", aiDecisionHandler=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
