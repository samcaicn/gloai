package com.yunke.helper.script.sendprivatemsg;
final class SendPrivateMsgUtil$d {
    private final String a;
    private final String b;
    private final String c;
    private final long d;

    public SendPrivateMsgUtil$d(String p2, String p3, String p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d f(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d p0, String p1, String p2, String p3, long p4, int p6, Object p7)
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
        return p0.e(p1, p2, p3, p4);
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

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d e(String p8, String p9, String p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        return new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d(p8, p9, p10, p11);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) p8).d) {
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
            return 1;
        }
    }

    public final String g()
    {
        return this.c;
    }

    public final long h()
    {
        return this.d;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.d));
    }

    public final String i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("MessageData(wxid=");
        v5_1.append(v0_0);
        v5_1.append(", talker=");
        v5_1.append(v1);
        v5_1.append(", content=");
        v5_1.append(v2);
        v5_1.append(", createTime=");
        v5_1.append(v3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
