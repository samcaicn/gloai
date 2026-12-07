package com.yunke.module_api.bean;
public final class TemplateBean implements java.io.Serializable {
    private final Integer channelType;
    private final String content;
    private final long id;
    private final String title;
    private final String variables;

    public TemplateBean(long p1, Integer p3, String p4, String p5, String p6)
    {
        this.id = p1;
        this.channelType = p3;
        this.title = p4;
        this.content = p5;
        this.variables = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TemplateBean copy$default(com.yunke.module_api.bean.TemplateBean p7, long p8, Integer p10, String p11, String p12, String p13, int p14, Object p15)
    {
        if ((p14 & 1) != 0) {
            p8 = p7.id;
        }
        if ((p14 & 2) != 0) {
            p10 = p7.channelType;
        }
        if ((p14 & 4) != 0) {
            p11 = p7.title;
        }
        if ((p14 & 8) != 0) {
            p12 = p7.content;
        }
        if ((p14 & 16) != 0) {
            p13 = p7.variables;
        }
        return p7.copy(p8, p10, p11, p12, p13);
    }

    public final long component1()
    {
        return this.id;
    }

    public final Integer component2()
    {
        return this.channelType;
    }

    public final String component3()
    {
        return this.title;
    }

    public final String component4()
    {
        return this.content;
    }

    public final String component5()
    {
        return this.variables;
    }

    public final com.yunke.module_api.bean.TemplateBean copy(long p1, Integer p3, String p4, String p5, String p6)
    {
        return new com.yunke.module_api.bean.TemplateBean(p1, p3, p4, p5, p6);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.TemplateBean)) {
                if (this.id == ((com.yunke.module_api.bean.TemplateBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.channelType, ((com.yunke.module_api.bean.TemplateBean) p8).channelType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.TemplateBean) p8).title)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.TemplateBean) p8).content)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.module_api.bean.TemplateBean) p8).variables)) {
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

    public final Integer getChannelType()
    {
        return this.channelType;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getVariables()
    {
        return this.variables;
    }

    public int hashCode()
    {
        int v1_5;
        int v0_8 = (Long.hashCode(this.id) * 31);
        int v1_4 = this.channelType;
        int v2 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_5) * 31);
        int v1_0 = this.title;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.content;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_7 = ((v0_4 + v1_3) * 31);
        String v3_1 = this.variables;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        Integer v2 = this.channelType;
        String v3 = this.title;
        String v4 = this.content;
        String v7_2 = this.variables;
        StringBuilder v5_1 = new StringBuilder("TemplateBean(id=");
        v5_1.append(v0_0);
        v5_1.append(", channelType=");
        v5_1.append(v2);
        qq0.x(v5_1, ", title=", v3, ", content=", v4);
        return ee.l(v5_1, ", variables=", v7_2, ")");
    }
}
