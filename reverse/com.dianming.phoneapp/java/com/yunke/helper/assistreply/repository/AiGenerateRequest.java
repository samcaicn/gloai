package com.yunke.helper.assistreply.repository;
public final class AiGenerateRequest {
    public static final int g = 8;
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final java.util.List e;
    private final com.yunke.helper.assistreply.context.AiContext f;

    static AiGenerateRequest()
    {
        return;
    }

    public AiGenerateRequest(String p2, String p3, String p4, long p5, java.util.List p7, com.yunke.helper.assistreply.context.AiContext p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "triggerMessageIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        this.f = p8;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.repository.AiGenerateRequest h(com.yunke.helper.assistreply.repository.AiGenerateRequest p0, String p1, String p2, String p3, long p4, java.util.List p6, com.yunke.helper.assistreply.context.AiContext p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p6 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p7 = p0.f;
        }
        return p0.g(p1, p2, p3, p4, p6, p7);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final long d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.assistreply.repository.AiGenerateRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).c)) {
                            if (this.d == ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.assistreply.repository.AiGenerateRequest) p8).f)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.assistreply.context.AiContext f()
    {
        return this.f;
    }

    public final com.yunke.helper.assistreply.repository.AiGenerateRequest g(String p10, String p11, String p12, long p13, java.util.List p15, com.yunke.helper.assistreply.context.AiContext p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "triggerMessageIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "context");
        return new com.yunke.helper.assistreply.repository.AiGenerateRequest(p10, p11, p12, p13, p15, p16);
    }

    public int hashCode()
    {
        return ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode());
    }

    public final com.yunke.helper.assistreply.context.AiContext i()
    {
        return this.f;
    }

    public final long j()
    {
        return this.d;
    }

    public final String k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.a;
    }

    public final String m()
    {
        return this.b;
    }

    public final java.util.List n()
    {
        return this.e;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        java.util.List v5 = this.e;
        com.yunke.helper.assistreply.context.AiContext v6 = this.f;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("AiGenerateRequest(requestId=");
        v7_1.append(v0_0);
        v7_1.append(", sessionId=");
        v7_1.append(v1);
        v7_1.append(", conversationTitle=");
        v7_1.append(v2);
        v7_1.append(", contextVersion=");
        v7_1.append(v3);
        v7_1.append(", triggerMessageIds=");
        v7_1.append(v5);
        v7_1.append(", context=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
