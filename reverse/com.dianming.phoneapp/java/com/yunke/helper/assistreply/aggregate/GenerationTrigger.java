package com.yunke.helper.assistreply.aggregate;
public final class GenerationTrigger {
    public static final int e = 8;
    private final com.yunke.helper.assistreply.aggregate.TriggerSource a;
    private final java.util.List b;
    private final boolean c;
    private final boolean d;

    static GenerationTrigger()
    {
        return;
    }

    public GenerationTrigger(com.yunke.helper.assistreply.aggregate.TriggerSource p2, java.util.List p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "customerMessages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.aggregate.GenerationTrigger f(com.yunke.helper.assistreply.aggregate.GenerationTrigger p0, com.yunke.helper.assistreply.aggregate.TriggerSource p1, java.util.List p2, boolean p3, boolean p4, int p5, Object p6)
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

    public final com.yunke.helper.assistreply.aggregate.TriggerSource a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.d;
    }

    public final com.yunke.helper.assistreply.aggregate.GenerationTrigger e(com.yunke.helper.assistreply.aggregate.TriggerSource p2, java.util.List p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "customerMessages");
        return new com.yunke.helper.assistreply.aggregate.GenerationTrigger(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.aggregate.GenerationTrigger)) {
                if (this.a == ((com.yunke.helper.assistreply.aggregate.GenerationTrigger) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.aggregate.GenerationTrigger) p5).b)) {
                        if (this.c == ((com.yunke.helper.assistreply.aggregate.GenerationTrigger) p5).c) {
                            if (this.d == ((com.yunke.helper.assistreply.aggregate.GenerationTrigger) p5).d) {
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

    public final java.util.List g()
    {
        return this.b;
    }

    public final boolean h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_6 = ((this.a.hashCode() * 31) + this.b.hashCode());
        boolean v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0) {
            v1_0 = 1;
        }
        boolean v1_1 = this.d;
        if (!v1_1) {
            v2 = v1_1;
        }
        return ((((v0_6 * 31) + v1_0) * 31) + v2);
    }

    public final com.yunke.helper.assistreply.aggregate.TriggerSource i()
    {
        return this.a;
    }

    public final boolean j()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GenerationTrigger(source=");
        v4_1.append(v0_0);
        v4_1.append(", customerMessages=");
        v4_1.append(v1);
        v4_1.append(", isMulti=");
        v4_1.append(v2);
        v4_1.append(", forced=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
