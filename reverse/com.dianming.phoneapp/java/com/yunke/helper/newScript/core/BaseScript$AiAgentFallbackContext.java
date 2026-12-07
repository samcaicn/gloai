package com.yunke.helper.newScript.core;
public final class BaseScript$AiAgentFallbackContext {
    private final com.yunke.helper.newScript.core.ScriptStep a;
    private final com.yunke.helper.newScript.core.PageNode b;
    private final String c;
    private final String d;
    private final int e;

    public BaseScript$AiAgentFallbackContext(com.yunke.helper.newScript.core.ScriptStep p2, com.yunke.helper.newScript.core.PageNode p3, String p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "step");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "failedReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "aiAgentDescription");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext g(com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext p0, com.yunke.helper.newScript.core.ScriptStep p1, com.yunke.helper.newScript.core.PageNode p2, String p3, String p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final com.yunke.helper.newScript.core.ScriptStep a()
    {
        return this.a;
    }

    public final com.yunke.helper.newScript.core.PageNode b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext) p5).d)) {
                                if (this.e == ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext) p5).e) {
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
            return 1;
        }
    }

    public final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext f(com.yunke.helper.newScript.core.ScriptStep p8, com.yunke.helper.newScript.core.PageNode p9, String p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "step");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "failedReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "aiAgentDescription");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v1_7;
        int v0_8 = (this.a.hashCode() * 31);
        int v1_6 = this.b;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        return (((((((v0_8 + v1_7) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Integer.hashCode(this.e));
    }

    public final String i()
    {
        return this.c;
    }

    public final int j()
    {
        return this.e;
    }

    public final com.yunke.helper.newScript.core.ScriptStep k()
    {
        return this.a;
    }

    public final com.yunke.helper.newScript.core.PageNode l()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.newScript.core.PageNode v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        int v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AiAgentFallbackContext(step=");
        v5_1.append(v0_0);
        v5_1.append(", targetNode=");
        v5_1.append(v1);
        v5_1.append(", failedReason=");
        v5_1.append(v2);
        v5_1.append(", aiAgentDescription=");
        v5_1.append(v3);
        v5_1.append(", progress=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
