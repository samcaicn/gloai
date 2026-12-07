package com.yunke.helper.accessibility.chatdetect;
public final class ChatDetectEvent$NewIncoming extends com.yunke.helper.accessibility.chatdetect.ChatDetectEvent {
    public static final int e = 8;
    private final java.util.List b;
    private final String c;
    private final boolean d;

    static ChatDetectEvent$NewIncoming()
    {
        return;
    }

    public ChatDetectEvent$NewIncoming(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationTitle");
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming e(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming p0, java.util.List p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.c;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.d;
        }
        return p0.d(p1, p2, p3);
    }

    public final java.util.List a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final boolean c()
    {
        return this.d;
    }

    public final com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming d(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationTitle");
        return new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p5).c)) {
                        if (this.d == ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p5).d) {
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

    public final String f()
    {
        return this.c;
    }

    public final java.util.List g()
    {
        return this.b;
    }

    public final boolean h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_4 = ((this.b.hashCode() * 31) + this.c.hashCode());
        int v1_0 = this.d;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((v0_4 * 31) + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        boolean v2 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("NewIncoming(messages=");
        v3_1.append(v0_0);
        v3_1.append(", conversationTitle=");
        v3_1.append(v1);
        v3_1.append(", isGroup=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
