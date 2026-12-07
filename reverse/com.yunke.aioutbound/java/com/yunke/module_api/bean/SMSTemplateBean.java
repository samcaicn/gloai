package com.yunke.module_api.bean;
public final class SMSTemplateBean implements java.io.Serializable {
    private final String id;
    private final String modelContent;
    private final String title;

    public SMSTemplateBean(String p1, String p2, String p3)
    {
        this.id = p1;
        this.title = p2;
        this.modelContent = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SMSTemplateBean copy$default(com.yunke.module_api.bean.SMSTemplateBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.modelContent;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.modelContent;
    }

    public final com.yunke.module_api.bean.SMSTemplateBean copy(String p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.SMSTemplateBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SMSTemplateBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SMSTemplateBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.SMSTemplateBean) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.modelContent, ((com.yunke.module_api.bean.SMSTemplateBean) p5).modelContent)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getModelContent()
    {
        return this.modelContent;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.title;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.modelContent;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ee.k(qq0.m("SMSTemplateBean(id=", this.id, ", title=", this.title, ", modelContent="), this.modelContent, ")");
    }
}
