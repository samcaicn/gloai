package com.yunke.common.net.request.gptChatting;
public final class GptChatRecords implements com.yunke.common.net.request.Body {
    private String content;
    private String role;

    public GptChatRecords(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        return;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((!p5) || ((!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.common.net.request.gptChatting.GptChatRecords, p5.getClass())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.common.net.request.gptChatting.GptChatRecords) p5).role)) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.common.net.request.gptChatting.GptChatRecords) p5).content))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getRole()
    {
        return this.role;
    }

    public int hashCode()
    {
        return java.util.Objects.hash(new Object[] {this.role, this.content}));
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setRole(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.role = p2;
        return;
    }
}
