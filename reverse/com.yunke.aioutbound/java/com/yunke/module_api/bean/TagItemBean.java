package com.yunke.module_api.bean;
public final class TagItemBean implements java.io.Serializable {
    private final Long id;
    private final Integer sortOrder;
    private final String tagCode;
    private final String tagDescription;
    private final String tagName;
    private final Integer tagType;

    public TagItemBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public TagItemBean(Long p1, String p2, String p3, String p4, Integer p5, Integer p6)
    {
        this.id = p1;
        this.tagCode = p2;
        this.tagName = p3;
        this.tagDescription = p4;
        this.sortOrder = p5;
        this.tagType = p6;
        return;
    }

    public synthetic TagItemBean(Long p2, String p3, String p4, String p5, Integer p6, Integer p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TagItemBean copy$default(com.yunke.module_api.bean.TagItemBean p0, Long p1, String p2, String p3, String p4, Integer p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.tagCode;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.tagName;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.tagDescription;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.sortOrder;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.tagType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.tagCode;
    }

    public final String component3()
    {
        return this.tagName;
    }

    public final String component4()
    {
        return this.tagDescription;
    }

    public final Integer component5()
    {
        return this.sortOrder;
    }

    public final Integer component6()
    {
        return this.tagType;
    }

    public final com.yunke.module_api.bean.TagItemBean copy(Long p1, String p2, String p3, String p4, Integer p5, Integer p6)
    {
        return new com.yunke.module_api.bean.TagItemBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TagItemBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.TagItemBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagCode, ((com.yunke.module_api.bean.TagItemBean) p5).tagCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagName, ((com.yunke.module_api.bean.TagItemBean) p5).tagName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagDescription, ((com.yunke.module_api.bean.TagItemBean) p5).tagDescription)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sortOrder, ((com.yunke.module_api.bean.TagItemBean) p5).sortOrder)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagType, ((com.yunke.module_api.bean.TagItemBean) p5).tagType)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final Long getId()
    {
        return this.id;
    }

    public final Integer getSortOrder()
    {
        return this.sortOrder;
    }

    public final String getTagCode()
    {
        return this.tagCode;
    }

    public final String getTagDescription()
    {
        return this.tagDescription;
    }

    public final String getTagName()
    {
        return this.tagName;
    }

    public final Integer getTagType()
    {
        return this.tagType;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.tagCode;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.tagName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.tagDescription;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.sortOrder;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v3_1 = this.tagType;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1_0 = this.tagCode;
        String v2 = this.tagName;
        String v3 = this.tagDescription;
        Integer v4 = this.sortOrder;
        String v7_3 = this.tagType;
        StringBuilder v5_1 = new StringBuilder("TagItemBean(id=");
        v5_1.append(v0_0);
        v5_1.append(", tagCode=");
        v5_1.append(v1_0);
        v5_1.append(", tagName=");
        qq0.x(v5_1, v2, ", tagDescription=", v3, ", sortOrder=");
        v5_1.append(v4);
        v5_1.append(", tagType=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
