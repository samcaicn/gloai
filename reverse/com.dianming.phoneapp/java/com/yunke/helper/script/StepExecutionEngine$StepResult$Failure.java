package com.yunke.helper.script;
public final class StepExecutionEngine$StepResult$Failure extends com.yunke.helper.script.StepExecutionEngine$StepResult {
    public static final int c;
    private final String b;

    static StepExecutionEngine$StepResult$Failure()
    {
        return;
    }

    public StepExecutionEngine$StepResult$Failure(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        super(0);
        super.b = p2;
        return;
    }

    public static synthetic com.yunke.helper.script.StepExecutionEngine$StepResult$Failure c(com.yunke.helper.script.StepExecutionEngine$StepResult$Failure p0, String p1, int p2, Object p3)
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

    public final com.yunke.helper.script.StepExecutionEngine$StepResult$Failure b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(p2);
    }

    public final String d()
    {
        return this.b;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Failure)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) p4).b)) {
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
        v1_1.append("Failure(reason=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
