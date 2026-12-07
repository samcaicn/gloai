package com.yunke.helper.accessibility.chatdetect;
public final class MessageSnapshot {
    public static final int c = 8;
    private final java.util.List a;
    private final long b;

    static MessageSnapshot()
    {
        return;
    }

    public MessageSnapshot(java.util.List p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic MessageSnapshot(java.util.List p1, long p2, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = System.currentTimeMillis();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.MessageSnapshot d(com.yunke.helper.accessibility.chatdetect.MessageSnapshot p0, java.util.List p1, long p2, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final long b()
    {
        return this.b;
    }

    public final com.yunke.helper.accessibility.chatdetect.MessageSnapshot c(java.util.List p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        return new com.yunke.helper.accessibility.chatdetect.MessageSnapshot(p2, p3);
    }

    public final java.util.Set e()
    {
        java.util.Set v0_0 = this.a;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Set v0_2 = v0_0.iterator();
        while (v0_2.hasNext()) {
            v1_1.add(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_2.next()).k());
        }
        return kotlin.collections.CollectionsKt.toSet(v1_1);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.accessibility.chatdetect.MessageSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.accessibility.chatdetect.MessageSnapshot) p8).a)) {
                    if (this.b == ((com.yunke.helper.accessibility.chatdetect.MessageSnapshot) p8).b) {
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

    public final java.util.List f()
    {
        return this.a;
    }

    public final long g()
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
        v3_1.append("MessageSnapshot(messages=");
        v3_1.append(v0_0);
        v3_1.append(", timestamp=");
        v3_1.append(v1);
        v3_1.append(")");
        return v3_1.toString();
    }
}
