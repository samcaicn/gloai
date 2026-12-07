package com.yunke.base.utils;
public final class UsageUtils$a {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final String e;

    public UsageUtils$a(String p2, String p3, int p4, long p5, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "eventTypeDescription");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        return;
    }

    public final String a()
    {
        return this.b;
    }

    public final int b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.e;
    }

    public final String d()
    {
        return com.yunke.base.utils.UsageUtils.Companion.formatTimestamp(this.d);
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.base.utils.UsageUtils$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.base.utils.UsageUtils$a) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.base.utils.UsageUtils$a) p8).b)) {
                        if (this.c == ((com.yunke.base.utils.UsageUtils$a) p8).c) {
                            if (this.d == ((com.yunke.base.utils.UsageUtils$a) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.base.utils.UsageUtils$a) p8).e)) {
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

    public final long f()
    {
        return this.d;
    }

    public int hashCode()
    {
        return ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + Long.hashCode(this.d)) * 31) + this.e.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.e;
        String v5_3 = this.d();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UsageEventInfo(package=");
        v3_1.append(v0_0);
        v3_1.append(", class=");
        v3_1.append(v1);
        v3_1.append(", type=");
        v3_1.append(v2);
        v3_1.append(", time=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
