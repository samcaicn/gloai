package com.yunke.guitask.api;
public final class d extends com.yunke.guitask.api.BaseMessage {
    private final String a;
    private final String b;

    public d(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.guitask.api.d) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.guitask.api.d) p5).b)) {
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

    public final String getRole()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.a.hashCode() * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Message(role=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
