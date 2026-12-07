package com.yunke.helper.newScript.core;
public final class ScriptResult$Failed extends com.yunke.helper.newScript.core.ScriptResult {
    public static final int d;
    private final String b;
    private final String c;

    static ScriptResult$Failed()
    {
        return;
    }

    public ScriptResult$Failed(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stepName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.ScriptResult$Failed f(com.yunke.helper.newScript.core.ScriptResult$Failed p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.e(p1, p2);
    }

    public final String c()
    {
        return this.b;
    }

    public final String d()
    {
        return this.c;
    }

    public final com.yunke.helper.newScript.core.ScriptResult$Failed e(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stepName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        return new com.yunke.helper.newScript.core.ScriptResult$Failed(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.ScriptResult$Failed) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.ScriptResult$Failed) p5).c)) {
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

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((this.b.hashCode() * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Failed(stepName=");
        v2_1.append(v0_0);
        v2_1.append(", reason=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
