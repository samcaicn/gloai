package com.yunke.helper.accessibility.chatdetect;
public final class ChatDetectEvent$NewOutgoing extends com.yunke.helper.accessibility.chatdetect.ChatDetectEvent {
    public static final int e = 8;
    private final java.util.List b;
    private final String c;
    private final boolean d;

    static ChatDetectEvent$NewOutgoing()
    {
        return;
    }

    public ChatDetectEvent$NewOutgoing(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationTitle");
        super(0);
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public final String a()
    {
        return this.c;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.d;
    }
}
