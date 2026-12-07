package com.yunke.repository.model;
public final class AppADSettingItemModel {
    private String content;
    private String id;
    private String imageUrl;
    private String name;
    private String type;

    public AppADSettingItemModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AppADSettingItemModel(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "type");
        this.content = p2;
        this.imageUrl = p3;
        this.id = p4;
        this.name = p5;
        this.type = p6;
        return;
    }

    public synthetic AppADSettingItemModel(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        String v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = "";
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.yunke.repository.model.AppADSettingItemModel copy$default(com.yunke.repository.model.AppADSettingItemModel p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.imageUrl;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.id;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.type;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.imageUrl;
    }

    public final String component3()
    {
        return this.id;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.type;
    }

    public final com.yunke.repository.model.AppADSettingItemModel copy(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "type");
        return new com.yunke.repository.model.AppADSettingItemModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AppADSettingItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.AppADSettingItemModel) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageUrl, ((com.yunke.repository.model.AppADSettingItemModel) p5).imageUrl)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AppADSettingItemModel) p5).id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.AppADSettingItemModel) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.AppADSettingItemModel) p5).type)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getImageUrl()
    {
        return this.imageUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((this.content.hashCode() * 31) + this.imageUrl.hashCode()) * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.type.hashCode());
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setImageUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.imageUrl = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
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
        String v0_0 = this.content;
        String v1 = this.imageUrl;
        String v2 = this.id;
        String v3 = this.name;
        String v4 = this.type;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AppADSettingItemModel(content=");
        v5_1.append(v0_0);
        v5_1.append(", imageUrl=");
        v5_1.append(v1);
        v5_1.append(", id=");
        v5_1.append(v2);
        v5_1.append(", name=");
        v5_1.append(v3);
        v5_1.append(", type=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
