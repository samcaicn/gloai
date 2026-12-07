package com.yunke.base.probe;
public final class i$a {
    public final String a;
    public final long b;

    public i$a(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.base.probe.i$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.base.probe.i$a) p6).a)) {
                    if (this.b == ((com.yunke.base.probe.i$a) p6).b) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + Long.hashCode(this.b));
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        String v4_2 = new StringBuilder;
        v4_2();
        v4_2.append("Pending(id=");
        v4_2.append(v0_0);
        v4_2.append(", createdMs=");
        v4_2.append(v1);
        v4_2.append(")");
        return v4_2.toString();
    }
}
