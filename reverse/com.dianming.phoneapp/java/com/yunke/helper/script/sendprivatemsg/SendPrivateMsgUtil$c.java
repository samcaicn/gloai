package com.yunke.helper.script.sendprivatemsg;
final class SendPrivateMsgUtil$c {
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final int e;
    private boolean f;

    public SendPrivateMsgUtil$c(String p2, String p3, String p4, long p5, int p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        this.f = p8;
        return;
    }

    public synthetic SendPrivateMsgUtil$c(String p10, String p11, String p12, long p13, int p15, boolean p16, int p17, kotlin.jvm.internal.DefaultConstructorMarker p18)
    {
        boolean v8;
        if ((p17 & 32) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        this(p10, p11, p12, p13, p15, v8);
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c h(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c p0, String p1, String p2, String p3, long p4, int p6, boolean p7, int p8, Object p9)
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

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).d) {
                                if (this.e == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).e) {
                                    if (this.f == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) p8).f) {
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

    public final boolean f()
    {
        return this.f;
    }

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c g(String p10, String p11, String p12, long p13, int p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        return new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c(p10, p11, p12, p13, p15, p16);
    }

    public int hashCode()
    {
        int v0_6 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.d)) * 31) + Integer.hashCode(this.e));
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        return ((v0_6 * 31) + v1_5);
    }

    public final String i()
    {
        return this.c;
    }

    public final long j()
    {
        return this.d;
    }

    public final String k()
    {
        return this.b;
    }

    public final String l()
    {
        return this.a;
    }

    public final int m()
    {
        return this.e;
    }

    public final boolean n()
    {
        return this.f;
    }

    public final void o(boolean p1)
    {
        this.f = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        int v5 = this.e;
        boolean v6 = this.f;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("FullMessageData(wxid=");
        v7_1.append(v0_0);
        v7_1.append(", talker=");
        v7_1.append(v1);
        v7_1.append(", content=");
        v7_1.append(v2);
        v7_1.append(", createTime=");
        v7_1.append(v3);
        v7_1.append(", isSend=");
        v7_1.append(v5);
        v7_1.append(", isSubmitted=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
