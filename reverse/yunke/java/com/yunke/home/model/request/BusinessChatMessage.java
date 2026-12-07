package com.yunke.home.model.request;
public final class BusinessChatMessage {
    private final String content;
    private final String role;

    public BusinessChatMessage(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "role");
        this.content = p2;
        this.role = p3;
        return;
    }

    public static synthetic com.yunke.home.model.request.BusinessChatMessage copy$default(com.yunke.home.model.request.BusinessChatMessage p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.role;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.role;
    }

    public final com.yunke.home.model.request.BusinessChatMessage copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        com.yunke.home.model.request.BusinessChatMessage v0_2 = new com.yunke.home.model.request.BusinessChatMessage;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.BusinessChatMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.request.BusinessChatMessage) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.home.model.request.BusinessChatMessage) p5).role)) {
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
        return ((this.content.hashCode() * 31) + this.role.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v3_1 = this.role;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("BusinessChatMessage(content=");
        v1_1.append(v0_0);
        v1_1.append(", role=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
