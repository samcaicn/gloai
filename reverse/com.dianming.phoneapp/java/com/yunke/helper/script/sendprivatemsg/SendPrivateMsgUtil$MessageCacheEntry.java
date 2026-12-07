package com.yunke.helper.script.sendprivatemsg;
public final class SendPrivateMsgUtil$MessageCacheEntry {
    public static final int f;
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final long e;

    static SendPrivateMsgUtil$MessageCacheEntry()
    {
        return;
    }

    public SendPrivateMsgUtil$MessageCacheEntry(String p2, String p3, String p4, long p5, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry g(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry p0, String p1, String p2, String p3, long p4, long p6, int p8, Object p9)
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
        return p0.f(p1, p2, p3, p4, p6);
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

    public final long e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) p8).d) {
                                if (this.e == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) p8).e) {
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

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry f(String p10, String p11, String p12, long p13, long p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        return new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry(p10, p11, p12, p13, p15);
    }

    public final String h()
    {
        return this.c;
    }

    public int hashCode()
    {
        return ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.d)) * 31) + Long.hashCode(this.e));
    }

    public final long i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.b;
    }

    public final long k()
    {
        return this.e;
    }

    public final String l()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        long v5 = this.e;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("MessageCacheEntry(wxid=");
        v7_1.append(v0_0);
        v7_1.append(", talker=");
        v7_1.append(v1);
        v7_1.append(", content=");
        v7_1.append(v2);
        v7_1.append(", createTime=");
        v7_1.append(v3);
        v7_1.append(", timestamp=");
        v7_1.append(v5);
        v7_1.append(")");
        return v7_1.toString();
    }
}
