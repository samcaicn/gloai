package com.yunke.helper.script.sendprivatemsg;
final class SendPrivateMsgUtil$a {
    private final com.yunke.repository.model.WechatInfoReceiverItemModel a;
    private final long b;

    public SendPrivateMsgUtil$a(com.yunke.repository.model.WechatInfoReceiverItemModel p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a d(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a p0, com.yunke.repository.model.WechatInfoReceiverItemModel p1, long p2, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel a()
    {
        return this.a;
    }

    public final long b()
    {
        return this.b;
    }

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a c(com.yunke.repository.model.WechatInfoReceiverItemModel p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        return new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a(p2, p3);
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel e()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a) p8).a)) {
                    if (this.b == ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a) p8).b) {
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

    public final long f()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + Long.hashCode(this.b));
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("CacheEntry(item=");
        v3_1.append(v0_0);
        v3_1.append(", timestamp=");
        v3_1.append(v1);
        v3_1.append(")");
        return v3_1.toString();
    }
}
