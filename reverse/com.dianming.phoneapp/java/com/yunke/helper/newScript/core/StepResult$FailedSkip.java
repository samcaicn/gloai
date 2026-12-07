package com.yunke.helper.newScript.core;
public final class StepResult$FailedSkip extends com.yunke.helper.newScript.core.StepResult {
    public static final int c = 8;
    private String b;

    static StepResult$FailedSkip()
    {
        return;
    }

    public StepResult$FailedSkip()
    {
        this(0, 1, 0);
        return;
    }

    public StepResult$FailedSkip(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        super(0);
        super.b = p2;
        return;
    }

    public synthetic StepResult$FailedSkip(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.StepResult$FailedSkip c(com.yunke.helper.newScript.core.StepResult$FailedSkip p0, String p1, int p2, Object p3)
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

    public final com.yunke.helper.newScript.core.StepResult$FailedSkip b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(p2);
    }

    public final String d()
    {
        return this.b;
    }

    public final void e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.StepResult$FailedSkip) p4).b)) {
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
        v1_1.append("FailedSkip(message=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
