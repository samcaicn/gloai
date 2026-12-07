package com.yunke.helper.script.sendprivatemsg;
final class SendPrivateMsgUtil$e {
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;

    public SendPrivateMsgUtil$e(String p2, String p3, String p4, long p5, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "thirdFriendNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "thirdUserNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "originalWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "originalTalker");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        return;
    }

    public synthetic SendPrivateMsgUtil$e(String p2, String p3, String p4, long p5, String p7, String p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 16) != 0) {
            p7 = "";
        }
        if ((p11 & 32) != 0) {
            p8 = "";
        }
        if ((p11 & 64) != 0) {
            p9 = "";
        }
        String v11_2;
        if ((p11 & 128) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = "";
        }
        this(p2, p3, p4, p5, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e j(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e p0, String p1, String p2, String p3, long p4, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p6 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p7 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p8 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p9 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p6, p7, p8, p9);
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

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) p8).h)) {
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

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final String h()
    {
        return this.h;
    }

    public int hashCode()
    {
        return ((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
    }

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e i(String p12, String p13, String p14, long p15, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "thirdFriendNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdUserNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "originalWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "originalTalker");
        return new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e(p12, p13, p14, p15, p17, p18, p19, p20);
    }

    public final String k()
    {
        return this.c;
    }

    public final long l()
    {
        return this.d;
    }

    public final String m()
    {
        return this.h;
    }

    public final String n()
    {
        return this.g;
    }

    public final String o()
    {
        return this.b;
    }

    public final String p()
    {
        return this.e;
    }

    public final String q()
    {
        return this.f;
    }

    public final String r()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        long v3 = this.d;
        String v5 = this.e;
        String v6 = this.f;
        String v7 = this.g;
        String v8 = this.h;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("MessageForSubmission(wxid=");
        v9_1.append(v0_0);
        v9_1.append(", talker=");
        v9_1.append(v1);
        v9_1.append(", content=");
        v9_1.append(v2);
        v9_1.append(", createTime=");
        v9_1.append(v3);
        v9_1.append(", thirdFriendNickNames=");
        v9_1.append(v5);
        v9_1.append(", thirdUserNickNames=");
        v9_1.append(v6);
        v9_1.append(", originalWxid=");
        v9_1.append(v7);
        v9_1.append(", originalTalker=");
        v9_1.append(v8);
        v9_1.append(")");
        return v9_1.toString();
    }
}
