package com.yunke.rpa.model;
public final class ChatMessage {
    private final java.util.List content;
    private final String role;

    public ChatMessage(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        return;
    }

    public synthetic ChatMessage(String p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "user";
        }
        this(p1, p2);
        return;
    }

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getRole()
    {
        return this.role;
    }
}
