package com.yunke.repository.model;
public final class AiVisionContentModel {
    private final com.yunke.repository.model.AiVisionImageUrlModel image_url;
    private final String text;
    private final String type;

    public AiVisionContentModel(String p2, String p3, com.yunke.repository.model.AiVisionImageUrlModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        this.type = p2;
        this.text = p3;
        this.image_url = p4;
        return;
    }

    public synthetic AiVisionContentModel(String p2, String p3, com.yunke.repository.model.AiVisionImageUrlModel p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionContentModel copy$default(com.yunke.repository.model.AiVisionContentModel p0, String p1, String p2, com.yunke.repository.model.AiVisionImageUrlModel p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.text;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.image_url;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.text;
    }

    public final com.yunke.repository.model.AiVisionImageUrlModel component3()
    {
        return this.image_url;
    }

    public final com.yunke.repository.model.AiVisionContentModel copy(String p2, String p3, com.yunke.repository.model.AiVisionImageUrlModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        return new com.yunke.repository.model.AiVisionContentModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiVisionContentModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.AiVisionContentModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.repository.model.AiVisionContentModel) p5).text)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.image_url, ((com.yunke.repository.model.AiVisionContentModel) p5).image_url)) {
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

    public final com.yunke.repository.model.AiVisionImageUrlModel getImage_url()
    {
        return this.image_url;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        com.yunke.repository.model.AiVisionImageUrlModel v1_2;
        int v0_5 = (this.type.hashCode() * 31);
        com.yunke.repository.model.AiVisionImageUrlModel v1_1 = this.text;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        com.yunke.repository.model.AiVisionImageUrlModel v1_0 = this.image_url;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.text;
        com.yunke.repository.model.AiVisionImageUrlModel v2 = this.image_url;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiVisionContentModel(type=");
        v3_1.append(v0_0);
        v3_1.append(", text=");
        v3_1.append(v1);
        v3_1.append(", image_url=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
