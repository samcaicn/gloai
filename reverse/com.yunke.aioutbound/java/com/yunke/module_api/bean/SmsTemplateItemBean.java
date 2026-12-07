package com.yunke.module_api.bean;
public final class SmsTemplateItemBean implements java.io.Serializable {
    private final int channelType;
    private final String content;
    private final long id;
    private final String signature;
    private final String title;
    private final String variables;

    public SmsTemplateItemBean(long p1, int p3, String p4, String p5, String p6, String p7)
    {
        p4.getClass();
        this.id = p1;
        this.channelType = p3;
        this.title = p4;
        this.signature = p5;
        this.content = p6;
        this.variables = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SmsTemplateItemBean copy$default(com.yunke.module_api.bean.SmsTemplateItemBean p8, long p9, int p11, String p12, String p13, String p14, String p15, int p16, Object p17)
    {
        if ((p16 & 1) != 0) {
            p9 = p8.id;
        }
        if ((p16 & 2) != 0) {
            p11 = p8.channelType;
        }
        if ((p16 & 4) != 0) {
            p12 = p8.title;
        }
        if ((p16 & 8) != 0) {
            p13 = p8.signature;
        }
        if ((p16 & 16) != 0) {
            p14 = p8.content;
        }
        if ((p16 & 32) != 0) {
            p15 = p8.variables;
        }
        return p8.copy(p9, p11, p12, p13, p14, p15);
    }

    public final long component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.channelType;
    }

    public final String component3()
    {
        return this.title;
    }

    public final String component4()
    {
        return this.signature;
    }

    public final String component5()
    {
        return this.content;
    }

    public final String component6()
    {
        return this.variables;
    }

    public final com.yunke.module_api.bean.SmsTemplateItemBean copy(long p1, int p3, String p4, String p5, String p6, String p7)
    {
        p4.getClass();
        return new com.yunke.module_api.bean.SmsTemplateItemBean(p1, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.SmsTemplateItemBean)) {
                if (this.id == ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).id) {
                    if (this.channelType == ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).channelType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).title)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.signature, ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).signature)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).content)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.module_api.bean.SmsTemplateItemBean) p8).variables)) {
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

    public final int getChannelType()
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

    public final String getSignature()
    {
        return this.signature;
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
        int v2_1;
        int v0_1 = ax3.b(s12.c(this.channelType, (Long.hashCode(this.id) * 31), 31), 31, this.title);
        int v2_0 = this.signature;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.content;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v0_6 = ((v0_3 + v2_3) * 31);
        String v4_1 = this.variables;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_6 + v3);
    }

    public String toString()
    {
        String v3 = this.title;
        String v4 = this.signature;
        String v5 = this.content;
        String v8_3 = this.variables;
        StringBuilder v0_1 = ec4.e(this.channelType, this.id, "SmsTemplateItemBean(id=", ", channelType=");
        qq0.x(v0_1, ", title=", v3, ", signature=", v4);
        qq0.x(v0_1, ", content=", v5, ", variables=", v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
