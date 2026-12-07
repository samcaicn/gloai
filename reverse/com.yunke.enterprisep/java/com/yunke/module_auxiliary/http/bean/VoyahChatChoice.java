package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatChoice implements java.io.Serializable {
    private final com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage message;

    public VoyahChatChoice()
    {
        this(0, 1, 0);
        return;
    }

    public VoyahChatChoice(com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage p1)
    {
        this.message = p1;
        return;
    }

    public synthetic VoyahChatChoice(com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatChoice copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatChoice p0, com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.message;
        }
        return p0.copy(p1);
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage component1()
    {
        return this.message;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatChoice copy(com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage p2)
    {
        return new com.yunke.module_auxiliary.http.bean.VoyahChatChoice(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatChoice)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_auxiliary.http.bean.VoyahChatChoice) p4).message)) {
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

    public final com.yunke.module_auxiliary.http.bean.VoyahChatAssistantMessage getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.message;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.message;
        StringBuilder v1_1 = new StringBuilder("VoyahChatChoice(message=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
