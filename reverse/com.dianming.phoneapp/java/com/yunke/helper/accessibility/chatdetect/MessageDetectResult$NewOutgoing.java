package com.yunke.helper.accessibility.chatdetect;
public final class MessageDetectResult$NewOutgoing implements com.yunke.helper.accessibility.chatdetect.MessageDetectResult {
    public static final int b = 8;
    private final java.util.List a;

    static MessageDetectResult$NewOutgoing()
    {
        return;
    }

    public MessageDetectResult$NewOutgoing(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        this.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing c(com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing b(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing(p2);
    }

    public final java.util.List d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing) p4).a)) {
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
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("NewOutgoing(messages=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
