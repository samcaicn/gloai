package com.yunke.repository.model;
public final class ContentModel {
    private String content;
    private String desc;
    private int sort;
    private String type;

    public ContentModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public ContentModel(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "desc");
        this.type = p2;
        this.content = p3;
        this.desc = p4;
        this.sort = p5;
        return;
    }

    public synthetic ContentModel(String p2, String p3, String p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "1";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = -1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.ContentModel copy$default(com.yunke.repository.model.ContentModel p0, String p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.desc;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.sort;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.content;
    }

    public final String component3()
    {
        return this.desc;
    }

    public final int component4()
    {
        return this.sort;
    }

    public final com.yunke.repository.model.ContentModel copy(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "desc");
        return new com.yunke.repository.model.ContentModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ContentModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.ContentModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.ContentModel) p5).content)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.desc, ((com.yunke.repository.model.ContentModel) p5).desc)) {
                            if (this.sort == ((com.yunke.repository.model.ContentModel) p5).sort) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getDesc()
    {
        return this.desc;
    }

    public final int getSort()
    {
        return this.sort;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((this.type.hashCode() * 31) + this.content.hashCode()) * 31) + this.desc.hashCode()) * 31) + Integer.hashCode(this.sort));
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setDesc(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.desc = p2;
        return;
    }

    public final void setSort(int p1)
    {
        this.sort = p1;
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
        String v0_0 = this.type;
        String v1 = this.content;
        String v2 = this.desc;
        int v3 = this.sort;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ContentModel(type=");
        v4_1.append(v0_0);
        v4_1.append(", content=");
        v4_1.append(v1);
        v4_1.append(", desc=");
        v4_1.append(v2);
        v4_1.append(", sort=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
