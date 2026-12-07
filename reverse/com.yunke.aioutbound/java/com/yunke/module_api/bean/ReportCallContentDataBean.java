package com.yunke.module_api.bean;
public final class ReportCallContentDataBean implements java.io.Serializable {
    private final String content;
    private final String type;

    public ReportCallContentDataBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.type = p1;
        this.content = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ReportCallContentDataBean copy$default(com.yunke.module_api.bean.ReportCallContentDataBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.module_api.bean.ReportCallContentDataBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.ReportCallContentDataBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ReportCallContentDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.ReportCallContentDataBean) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.ReportCallContentDataBean) p5).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (this.content.hashCode() + (this.type.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("ReportCallContentDataBean(type=", this.type, ", content=", this.content, ")");
    }
}
