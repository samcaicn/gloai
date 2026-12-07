package com.yunke.module_api.bean;
public final class TagTemplateBean implements java.io.Serializable {
    private final Long id;
    private boolean isSelect;
    private final String name;
    private final java.util.List tags;
    private final Integer type;

    public TagTemplateBean(Long p1, String p2, Integer p3, java.util.List p4)
    {
        this.id = p1;
        this.name = p2;
        this.type = p3;
        this.tags = p4;
        return;
    }

    public synthetic TagTemplateBean(Long p1, String p2, Integer p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TagTemplateBean copy$default(com.yunke.module_api.bean.TagTemplateBean p0, Long p1, String p2, Integer p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.tags;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final Integer component3()
    {
        return this.type;
    }

    public final java.util.List component4()
    {
        return this.tags;
    }

    public final com.yunke.module_api.bean.TagTemplateBean copy(Long p1, String p2, Integer p3, java.util.List p4)
    {
        this = new com.yunke.module_api.bean.TagTemplateBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TagTemplateBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.TagTemplateBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.TagTemplateBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.TagTemplateBean) p5).type)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.tags, ((com.yunke.module_api.bean.TagTemplateBean) p5).tags)) {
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

    public final Long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getTags()
    {
        return this.tags;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.name;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.type;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v3_1 = this.tags;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        Integer v2 = this.type;
        String v5_3 = this.tags;
        StringBuilder v3_1 = new StringBuilder("TagTemplateBean(id=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", type=");
        v3_1.append(v2);
        v3_1.append(", tags=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
