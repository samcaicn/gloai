package com.yunke.home.model.response;
public final class BusinessChatMessageResponse {
    private final String content;
    private final String reasoning_content;
    private final String role;

    public BusinessChatMessageResponse(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        this.reasoning_content = p4;
        return;
    }

    public synthetic BusinessChatMessageResponse(String p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.response.BusinessChatMessageResponse copy$default(com.yunke.home.model.response.BusinessChatMessageResponse p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.reasoning_content;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.role;
    }

    public final String component2()
    {
        return this.content;
    }

    public final String component3()
    {
        return this.reasoning_content;
    }

    public final com.yunke.home.model.response.BusinessChatMessageResponse copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.home.model.response.BusinessChatMessageResponse v0_2 = new com.yunke.home.model.response.BusinessChatMessageResponse;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.BusinessChatMessageResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.home.model.response.BusinessChatMessageResponse) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.response.BusinessChatMessageResponse) p5).content)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.reasoning_content, ((com.yunke.home.model.response.BusinessChatMessageResponse) p5).reasoning_content)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getReasoning_content()
    {
        return this.reasoning_content;
    }

    public final String getRole()
    {
        return this.role;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((this.role.hashCode() * 31) + this.content.hashCode()) * 31);
        int v2_2 = this.reasoning_content;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v1 = this.content;
        String v4_3 = this.reasoning_content;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("BusinessChatMessageResponse(role=");
        v2_1.append(v0_0);
        v2_1.append(", content=");
        v2_1.append(v1);
        v2_1.append(", reasoning_content=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
