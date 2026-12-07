package com.yunke.helper.script;
final class StepExecutionEngine$a {
    private final java.util.List a;
    private final java.util.Set b;
    private final java.util.Map c;
    private int d;
    private final java.util.Map e;
    private final java.util.List f;

    public StepExecutionEngine$a()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public StepExecutionEngine$a(java.util.List p2, java.util.Set p3, java.util.Map p4, int p5, java.util.Map p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stepStack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "successSteps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "retryCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "stepResults");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "jumpHistory");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic StepExecutionEngine$a(java.util.List p1, java.util.Set p2, java.util.Map p3, int p4, java.util.Map p5, java.util.List p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p1 = new java.util.ArrayList();
        }
        if ((p7 & 2) != 0) {
            p2 = new java.util.LinkedHashSet();
        }
        if ((p7 & 4) != 0) {
            p3 = new java.util.LinkedHashMap();
        }
        if ((p7 & 8) != 0) {
            p4 = 0;
        }
        if ((p7 & 16) != 0) {
            p5 = new java.util.LinkedHashMap();
        }
        if ((p7 & 32) != 0) {
            p6 = new java.util.ArrayList();
        }
        this(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.helper.script.StepExecutionEngine$a h(com.yunke.helper.script.StepExecutionEngine$a p0, java.util.List p1, java.util.Set p2, java.util.Map p3, int p4, java.util.Map p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.f;
        }
        return p0.g(p1, p2, p3, p4, p5, p6);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final java.util.Set b()
    {
        return this.b;
    }

    public final java.util.Map c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final java.util.Map e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.StepExecutionEngine$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.StepExecutionEngine$a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.StepExecutionEngine$a) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.StepExecutionEngine$a) p5).c)) {
                            if (this.d == ((com.yunke.helper.script.StepExecutionEngine$a) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.script.StepExecutionEngine$a) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.script.StepExecutionEngine$a) p5).f)) {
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

    public final java.util.List f()
    {
        return this.f;
    }

    public final com.yunke.helper.script.StepExecutionEngine$a g(java.util.List p9, java.util.Set p10, java.util.Map p11, int p12, java.util.Map p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "stepStack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "successSteps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "retryCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "stepResults");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "jumpHistory");
        return new com.yunke.helper.script.StepExecutionEngine$a(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        return ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode());
    }

    public final int i()
    {
        return this.d;
    }

    public final java.util.List j()
    {
        return this.f;
    }

    public final java.util.Map k()
    {
        return this.c;
    }

    public final java.util.Map l()
    {
        return this.e;
    }

    public final java.util.List m()
    {
        return this.a;
    }

    public final java.util.Set n()
    {
        return this.b;
    }

    public final void o(int p4, boolean p5)
    {
        this.f.add(kotlin.TuplesKt.to(Integer.valueOf(this.d), Integer.valueOf(p4)));
        if (p5 == null) {
            kotlin.collections.CollectionsKt.removeAll(this.a, new com.yunke.helper.script.StepExecutionEngine$a$a(p4));
            kotlin.collections.CollectionsKt.removeAll(this.b, new com.yunke.helper.script.StepExecutionEngine$a$b(p4));
            kotlin.collections.CollectionsKt.retainAll(this.c.keySet(), new com.yunke.helper.script.StepExecutionEngine$a$c(p4));
        }
        this.d = p4;
        return;
    }

    public final void p()
    {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.e.clear();
        this.f.clear();
        this.d = 0;
        return;
    }

    public final void q(int p1)
    {
        this.d = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.Set v1 = this.b;
        java.util.Map v2 = this.c;
        int v3 = this.d;
        java.util.Map v4 = this.e;
        java.util.List v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ExecutionContext(stepStack=");
        v6_1.append(v0_0);
        v6_1.append(", successSteps=");
        v6_1.append(v1);
        v6_1.append(", retryCount=");
        v6_1.append(v2);
        v6_1.append(", currentStepIndex=");
        v6_1.append(v3);
        v6_1.append(", stepResults=");
        v6_1.append(v4);
        v6_1.append(", jumpHistory=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
