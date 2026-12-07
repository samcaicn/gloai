package com.yunke.repository.model;
public final class AiVisionResponseMessageModel {
    private final String content;
    private final String role;

    public AiVisionResponseMessageModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public AiVisionResponseMessageModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        return;
    }

    public synthetic AiVisionResponseMessageModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionResponseMessageModel copy$default(com.yunke.repository.model.AiVisionResponseMessageModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.role;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.repository.model.AiVisionResponseMessageModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        return new com.yunke.repository.model.AiVisionResponseMessageModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiVisionResponseMessageModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.repository.model.AiVisionResponseMessageModel) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.AiVisionResponseMessageModel) p5).content)) {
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
        return ((this.role.hashCode() * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v1 = this.content;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AiVisionResponseMessageModel(role=");
        v2_1.append(v0_0);
        v2_1.append(", content=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
