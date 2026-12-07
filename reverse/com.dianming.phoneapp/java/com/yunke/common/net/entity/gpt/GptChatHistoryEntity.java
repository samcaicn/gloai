package com.yunke.common.net.entity.gpt;
public final class GptChatHistoryEntity implements x2.b {
    private String content;
    private final String role;
    private int type;

    public GptChatHistoryEntity(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.role = p2;
        this.type = p3;
        this.content = p4;
        return;
    }

    public synthetic GptChatHistoryEntity(String p1, int p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.entity.gpt.GptChatHistoryEntity copy$default(com.yunke.common.net.entity.gpt.GptChatHistoryEntity p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.content;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.role;
    }

    public final int component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.content;
    }

    public final com.yunke.common.net.entity.gpt.GptChatHistoryEntity copy(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        return new com.yunke.common.net.entity.gpt.GptChatHistoryEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.gpt.GptChatHistoryEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.common.net.entity.gpt.GptChatHistoryEntity) p5).role)) {
                    if (this.type == ((com.yunke.common.net.entity.gpt.GptChatHistoryEntity) p5).type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.common.net.entity.gpt.GptChatHistoryEntity) p5).content)) {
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

    public final String getRole()
    {
        return this.role;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((this.role.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.content.hashCode());
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GptChatHistoryEntity(role=");
        v0_1.append(this.role);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", content=");
        v0_1.append(this.content);
        v0_1.append(41);
        return v0_1.toString();
    }
}
