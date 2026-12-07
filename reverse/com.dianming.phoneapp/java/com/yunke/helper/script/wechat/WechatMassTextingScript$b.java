package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$b {
    private final String a;
    private final int b;
    private final String c;

    public WechatMassTextingScript$b(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "countRaw");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.script.wechat.WechatMassTextingScript$b e(com.yunke.helper.script.wechat.WechatMassTextingScript$b p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final com.yunke.helper.script.wechat.WechatMassTextingScript$b d(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "countRaw");
        return new com.yunke.helper.script.wechat.WechatMassTextingScript$b(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) p5).a)) {
                    if (this.b == ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) p5).c)) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.b;
    }

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TagItemInfo(name=");
        v3_1.append(v0_0);
        v3_1.append(", count=");
        v3_1.append(v1);
        v3_1.append(", countRaw=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
