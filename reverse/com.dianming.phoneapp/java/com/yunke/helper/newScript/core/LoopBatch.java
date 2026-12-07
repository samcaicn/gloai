package com.yunke.helper.newScript.core;
public final class LoopBatch {
    public static final int d = 8;
    private final java.util.List a;
    private final boolean b;
    private final Integer c;

    static LoopBatch()
    {
        return;
    }

    public LoopBatch(java.util.List p2, boolean p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic LoopBatch(java.util.List p1, boolean p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.LoopBatch e(com.yunke.helper.newScript.core.LoopBatch p0, java.util.List p1, boolean p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final Integer c()
    {
        return this.c;
    }

    public final com.yunke.helper.newScript.core.LoopBatch d(java.util.List p2, boolean p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        return new com.yunke.helper.newScript.core.LoopBatch(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.LoopBatch)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.newScript.core.LoopBatch) p5).a)) {
                    if (this.b == ((com.yunke.helper.newScript.core.LoopBatch) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.LoopBatch) p5).c)) {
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
            return 1;
        }
    }

    public final boolean f()
    {
        return this.b;
    }

    public final java.util.List g()
    {
        return this.a;
    }

    public final Integer h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_0;
        int v0_5 = (((vtmp1 * 31) + v1_1) * 31);
        int v1_2 = this.c;
        if (v1_2 != 0) {
            v1_0 = v1_2.hashCode();
        } else {
            v1_0 = 0;
        }
        return (v0_5 + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        Integer v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LoopBatch(items=");
        v3_1.append(v0_0);
        v3_1.append(", hasMore=");
        v3_1.append(v1);
        v3_1.append(", total=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
