package com.yunke.helper.accessibility.chatdetect;
public final class ChatDetectEvent$ViewportChanged extends com.yunke.helper.accessibility.chatdetect.ChatDetectEvent {
    public static final int c;
    private final com.yunke.helper.accessibility.chatdetect.ViewportState b;

    static ChatDetectEvent$ViewportChanged()
    {
        return;
    }

    public ChatDetectEvent$ViewportChanged(com.yunke.helper.accessibility.chatdetect.ViewportState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        super(0);
        super.b = p2;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged c(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged p0, com.yunke.helper.accessibility.chatdetect.ViewportState p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.b;
        }
        return p0.b(p1);
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportState a()
    {
        return this.b;
    }

    public final com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged b(com.yunke.helper.accessibility.chatdetect.ViewportState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged(p2);
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportState d()
    {
        return this.b;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged) p4).b)) {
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
        return this.b.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ViewportChanged(state=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
