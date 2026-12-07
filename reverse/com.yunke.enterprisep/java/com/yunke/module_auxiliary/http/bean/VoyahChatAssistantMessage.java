package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatAssistantMessage implements java.io.Serializable {
    private final String content;

    public VoyahChatAssistantMessage()
    {
        this(0, 1, 0);
        return;
    }

    public VoyahChatAssistantMessage(String p1)
    {
        this.content = p1;
        return;
    }

    public synthetic VoyahChatAssistantMessage(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.content;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.content;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage copy(String p2)
    {
        return new com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage) p4).content)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.content;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        return g.k("VoyahChatAssistantMessage(content=", this.content, ")");
    }
}
