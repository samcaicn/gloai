package com.yunke.helper.newScript.core;
public final class BaseScript$AiAgentFallbackDecision$Failed extends com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision {
    public static final int b;
    private final String a;

    static BaseScript$AiAgentFallbackDecision$Failed()
    {
        return;
    }

    public BaseScript$AiAgentFallbackDecision$Failed(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        super(0);
        super.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed c(com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed(p2);
    }

    public final String d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed) p4).a)) {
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
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Failed(reason=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
