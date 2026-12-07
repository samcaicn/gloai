package com.yunke.helper.assistreply.session;
public final class AssistSession {
    public static final int i;
    private final String a;
    private final String b;
    private final String c;
    private final com.yunke.helper.assistreply.session.AssistSessionState d;
    private final long e;
    private final long f;
    private final Long g;
    private final Long h;

    static AssistSession()
    {
        return;
    }

    public AssistSession(String p2, String p3, String p4, com.yunke.helper.assistreply.session.AssistSessionState p5, long p6, long p8, Long p10, Long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "state");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p8;
        this.g = p10;
        this.h = p11;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.session.AssistSession j(com.yunke.helper.assistreply.session.AssistSession p0, String p1, String p2, String p3, com.yunke.helper.assistreply.session.AssistSessionState p4, long p5, long p7, Long p9, Long p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p11 & 32) != 0) {
            p7 = p0.f;
        }
        if ((p11 & 64) != 0) {
            p9 = p0.g;
        }
        if ((p11 & 128) != 0) {
            p10 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p7, p9, p10);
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

    public final com.yunke.helper.assistreply.session.AssistSessionState d()
    {
        return this.d;
    }

    public final long e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.assistreply.session.AssistSession)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.assistreply.session.AssistSession) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.session.AssistSession) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.session.AssistSession) p8).c)) {
                            if (this.d == ((com.yunke.helper.assistreply.session.AssistSession) p8).d) {
                                if (this.e == ((com.yunke.helper.assistreply.session.AssistSession) p8).e) {
                                    if (this.f == ((com.yunke.helper.assistreply.session.AssistSession) p8).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.assistreply.session.AssistSession) p8).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.assistreply.session.AssistSession) p8).h)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long f()
    {
        return this.f;
    }

    public final Long g()
    {
        return this.g;
    }

    public final Long h()
    {
        return this.h;
    }

    public int hashCode()
    {
        Long v1_8;
        int v0_9 = (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Long.hashCode(this.e)) * 31) + Long.hashCode(this.f)) * 31);
        Long v1_7 = this.g;
        int v2 = 0;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_12 = ((v0_9 + v1_8) * 31);
        Long v1_9 = this.h;
        if (v1_9 != null) {
            v2 = v1_9.hashCode();
        }
        return (v0_12 + v2);
    }

    public final com.yunke.helper.assistreply.session.AssistSession i(String p13, String p14, String p15, com.yunke.helper.assistreply.session.AssistSessionState p16, long p17, long p19, Long p21, Long p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "state");
        return new com.yunke.helper.assistreply.session.AssistSession(p13, p14, p15, p16, p17, p19, p21, p22);
    }

    public final String k()
    {
        return this.c;
    }

    public final long l()
    {
        return this.e;
    }

    public final String m()
    {
        return this.b;
    }

    public final String n()
    {
        return this.a;
    }

    public final long o()
    {
        return this.f;
    }

    public final com.yunke.helper.assistreply.session.AssistSessionState p()
    {
        return this.d;
    }

    public final Long q()
    {
        return this.h;
    }

    public final Long r()
    {
        return this.g;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        com.yunke.helper.assistreply.session.AssistSessionState v3 = this.d;
        long v4 = this.e;
        long v6 = this.f;
        Long v8 = this.g;
        Long v9 = this.h;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("AssistSession(sessionId=");
        v10_1.append(v0_0);
        v10_1.append(", conversationTitle=");
        v10_1.append(v1);
        v10_1.append(", agentId=");
        v10_1.append(v2);
        v10_1.append(", state=");
        v10_1.append(v3);
        v10_1.append(", contextVersion=");
        v10_1.append(v4);
        v10_1.append(", startedAt=");
        v10_1.append(v6);
        v10_1.append(", suspendedAt=");
        v10_1.append(v8);
        v10_1.append(", suspendDeadline=");
        v10_1.append(v9);
        v10_1.append(")");
        return v10_1.toString();
    }
}
