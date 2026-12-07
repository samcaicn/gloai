package com.yunke.repository.model;
public final class ChatMessageItemModel {
    private String content;
    private String role;
    private String type;

    public ChatMessageItemModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChatMessageItemModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.role = p2;
        this.type = p3;
        this.content = p4;
        return;
    }

    public synthetic ChatMessageItemModel(String p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "platform";
        }
        if ((p4 & 2) != 0) {
            p2 = "20001";
        }
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.ChatMessageItemModel copy$default(com.yunke.repository.model.ChatMessageItemModel p0, String p1, String p2, String p3, int p4, Object p5)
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

    public final String component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.content;
    }

    public final com.yunke.repository.model.ChatMessageItemModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        return new com.yunke.repository.model.ChatMessageItemModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChatMessageItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.repository.model.ChatMessageItemModel) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.ChatMessageItemModel) p5).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.ChatMessageItemModel) p5).content)) {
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

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((this.role.hashCode() * 31) + this.type.hashCode()) * 31) + this.content.hashCode());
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

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v1 = this.type;
        String v2 = this.content;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChatMessageItemModel(role=");
        v3_1.append(v0_0);
        v3_1.append(", type=");
        v3_1.append(v1);
        v3_1.append(", content=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
