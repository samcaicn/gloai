package com.yunke.repository.model;
public final class DocumentCreateModel implements java.io.Serializable {
    private String content_type;
    private java.util.List tags;
    private String title;
    private boolean to_vector;
    private String url;

    public DocumentCreateModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public DocumentCreateModel(String p2, String p3, java.util.List p4, String p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "content_type");
        this.url = p2;
        this.title = p3;
        this.tags = p4;
        this.content_type = p5;
        this.to_vector = p6;
        return;
    }

    public synthetic DocumentCreateModel(String p3, String p4, java.util.List p5, String p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = 0;
        }
        if ((p8 & 8) != 0) {
            p6 = "";
        }
        if ((p8 & 16) != 0) {
            p7 = 1;
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.DocumentCreateModel copy$default(com.yunke.repository.model.DocumentCreateModel p0, String p1, String p2, java.util.List p3, String p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.url;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.tags;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.content_type;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.to_vector;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.url;
    }

    public final String component2()
    {
        return this.title;
    }

    public final java.util.List component3()
    {
        return this.tags;
    }

    public final String component4()
    {
        return this.content_type;
    }

    public final boolean component5()
    {
        return this.to_vector;
    }

    public final com.yunke.repository.model.DocumentCreateModel copy(String p8, String p9, java.util.List p10, String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content_type");
        return new com.yunke.repository.model.DocumentCreateModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.DocumentCreateModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.DocumentCreateModel) p5).url)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.DocumentCreateModel) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tags, ((com.yunke.repository.model.DocumentCreateModel) p5).tags)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content_type, ((com.yunke.repository.model.DocumentCreateModel) p5).content_type)) {
                                if (this.to_vector == ((com.yunke.repository.model.DocumentCreateModel) p5).to_vector) {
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

    public final String getContent_type()
    {
        return this.content_type;
    }

    public final java.util.List getTags()
    {
        return this.tags;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final boolean getTo_vector()
    {
        return this.to_vector;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v1_5;
        int v0_9 = (this.url.hashCode() * 31);
        int v1_4 = this.title;
        int v2 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v0_2 = ((v0_9 + v1_5) * 31);
        int v1_0 = this.tags;
        if (v1_0 != 0) {
            v2 = v1_0.hashCode();
        }
        int v0_6 = (((v0_2 + v2) * 31) + this.content_type.hashCode());
        int v1_3 = this.to_vector;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        return ((v0_6 * 31) + v1_3);
    }

    public final void setContent_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content_type = p2;
        return;
    }

    public final void setTags(java.util.List p1)
    {
        this.tags = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public final void setTo_vector(boolean p1)
    {
        this.to_vector = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.url;
        String v1 = this.title;
        java.util.List v2 = this.tags;
        String v3 = this.content_type;
        boolean v4 = this.to_vector;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("DocumentCreateModel(url=");
        v5_1.append(v0_0);
        v5_1.append(", title=");
        v5_1.append(v1);
        v5_1.append(", tags=");
        v5_1.append(v2);
        v5_1.append(", content_type=");
        v5_1.append(v3);
        v5_1.append(", to_vector=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
