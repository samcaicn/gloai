package com.yunke.home.data;
public final class b$c extends com.yunke.home.data.b {
    public final String a;

    public b$c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fullContent");
        super(0);
        super.a = p2;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.data.b$c)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.data.b$c) p4).a)) {
                    return 1;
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
        return this.a.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("Finished(fullContent=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
