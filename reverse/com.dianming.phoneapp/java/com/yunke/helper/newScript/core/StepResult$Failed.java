package com.yunke.helper.newScript.core;
public final class StepResult$Failed extends com.yunke.helper.newScript.core.StepResult {
    public static final int c;
    private final String b;

    static StepResult$Failed()
    {
        return;
    }

    public StepResult$Failed(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        super(0);
        super.b = p2;
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.StepResult$Failed c(com.yunke.helper.newScript.core.StepResult$Failed p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.b;
        }
        return p0.b(p1);
    }

    public final String a()
    {
        return this.b;
    }

    public final com.yunke.helper.newScript.core.StepResult$Failed b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.StepResult$Failed(p2);
    }

    public final String d()
    {
        return this.b;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.StepResult$Failed) p4).b)) {
                    return 1;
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

    public int hashCode()
    {
        return this.b.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Failed(reason=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
