package com.yunke.module_api.bean;
public final class SmsTemplateListBean implements java.io.Serializable {
    private final Integer count;
    private final java.util.List pageList;
    private final Integer pages;

    public SmsTemplateListBean(Integer p1, Integer p2, java.util.List p3)
    {
        this.count = p1;
        this.pages = p2;
        this.pageList = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SmsTemplateListBean copy$default(com.yunke.module_api.bean.SmsTemplateListBean p0, Integer p1, Integer p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.count;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pages;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.pageList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.count;
    }

    public final Integer component2()
    {
        return this.pages;
    }

    public final java.util.List component3()
    {
        return this.pageList;
    }

    public final com.yunke.module_api.bean.SmsTemplateListBean copy(Integer p1, Integer p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.SmsTemplateListBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SmsTemplateListBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.count, ((com.yunke.module_api.bean.SmsTemplateListBean) p5).count)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pages, ((com.yunke.module_api.bean.SmsTemplateListBean) p5).pages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pageList, ((com.yunke.module_api.bean.SmsTemplateListBean) p5).pageList)) {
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

    public final Integer getCount()
    {
        return this.count;
    }

    public final java.util.List getPageList()
    {
        return this.pageList;
    }

    public final Integer getPages()
    {
        return this.pages;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.count;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.pages;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.pageList;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.count;
        Integer v1 = this.pages;
        String v4_2 = this.pageList;
        StringBuilder v2_1 = new StringBuilder("SmsTemplateListBean(count=");
        v2_1.append(v0_0);
        v2_1.append(", pages=");
        v2_1.append(v1);
        v2_1.append(", pageList=");
        return ax3.r(v2_1, v4_2, ")");
    }
}
