package com.yunke.home.ui.newai.agents.chat;
public final class a$a extends com.yunke.home.ui.newai.agents.chat.a {
    public final String a;
    public final long b;

    public a$a(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        super(0);
        super.a = p2;
        super.b = p3;
        return;
    }

    public long a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.a;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.home.ui.newai.agents.chat.a$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.newai.agents.chat.a$a) p6).a)) {
                    if (this.b == ((com.yunke.home.ui.newai.agents.chat.a$a) p6).b) {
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
        v4_2.append("Assistant(content=");
        v4_2.append(v0_0);
        v4_2.append(", id=");
        v4_2.append(v1);
        v4_2.append(")");
        return v4_2.toString();
    }
}
