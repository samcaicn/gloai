package com.yunke.rpa.business.scripts.aiimg.model;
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

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel p0, String p1, String p2, int p3, Object p4)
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

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel v0_2 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseMessageModel) p5).content)) {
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
        return (this.content.hashCode() + (this.role.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v3_1 = this.content;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AiVisionResponseMessageModel(role=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
