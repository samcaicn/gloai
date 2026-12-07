package com.yunke.helper.accessibility.chatdetect;
public final class ChatDetectEvent$ConversationChanged extends com.yunke.helper.accessibility.chatdetect.ChatDetectEvent {
    public static final int d;
    private final String b;
    private final boolean c;

    static ChatDetectEvent$ConversationChanged()
    {
        return;
    }

    public ChatDetectEvent$ConversationChanged(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged d(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.b;
    }

    public final boolean b()
    {
        return this.c;
    }

    public final com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged c(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        return new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged(p2, p3);
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged) p5).b)) {
                    if (this.c == ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged) p5).c) {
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

    public final boolean f()
    {
        return this.c;
    }

    public int hashCode()
    {
        int vtmp1 = this.b.hashCode();
        int v1 = this.c;
        if (v1 != 0) {
            v1 = 1;
        }
        return ((vtmp1 * 31) + v1);
    }

    public String toString()
    {
        String v0_0 = this.b;
        boolean v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ConversationChanged(title=");
        v2_1.append(v0_0);
        v2_1.append(", isGroup=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
