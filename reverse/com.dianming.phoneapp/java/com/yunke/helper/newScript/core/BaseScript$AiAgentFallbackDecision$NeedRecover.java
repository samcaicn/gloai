package com.yunke.helper.newScript.core;
public final class BaseScript$AiAgentFallbackDecision$NeedRecover extends com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision {
    public static final int c = 8;
    private final String a;
    private final com.yunke.helper.newScript.core.PageNode b;

    static BaseScript$AiAgentFallbackDecision$NeedRecover()
    {
        return;
    }

    public BaseScript$AiAgentFallbackDecision$NeedRecover(String p2, com.yunke.helper.newScript.core.PageNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        super(0);
        super.a = p2;
        super.b = p3;
        return;
    }

    public synthetic BaseScript$AiAgentFallbackDecision$NeedRecover(String p1, com.yunke.helper.newScript.core.PageNode p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover d(com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover p0, String p1, com.yunke.helper.newScript.core.PageNode p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.newScript.core.PageNode b()
    {
        return this.b;
    }

    public final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover c(String p2, com.yunke.helper.newScript.core.PageNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover(p2, p3);
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover) p5).b)) {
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

    public final com.yunke.helper.newScript.core.PageNode f()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_2 = (this.a.hashCode() * 31);
        int v1_0 = this.b;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_2 + v1_1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.newScript.core.PageNode v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("NeedRecover(reason=");
        v2_1.append(v0_0);
        v2_1.append(", targetNode=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
