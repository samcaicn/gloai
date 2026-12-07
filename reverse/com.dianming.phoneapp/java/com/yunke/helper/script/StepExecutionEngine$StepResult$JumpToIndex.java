package com.yunke.helper.script;
public final class StepExecutionEngine$StepResult$JumpToIndex extends com.yunke.helper.script.StepExecutionEngine$StepResult {
    public static final int d;
    private final int b;
    private final String c;

    static StepExecutionEngine$StepResult$JumpToIndex()
    {
        return;
    }

    public StepExecutionEngine$StepResult$JumpToIndex(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public synthetic StepExecutionEngine$StepResult$JumpToIndex(int p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex d(com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.c(p1, p2);
    }

    public final int a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex c(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex(p2, p3);
    }

    public final String e()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex)) {
                if (this.b == ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p5).b) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p5).c)) {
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

    public final int f()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.b) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("JumpToIndex(targetIndex=");
        v2_1.append(v0_0);
        v2_1.append(", reason=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
