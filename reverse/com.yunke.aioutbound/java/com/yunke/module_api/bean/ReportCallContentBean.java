package com.yunke.module_api.bean;
public final class ReportCallContentBean implements java.io.Serializable {
    private final com.yunke.module_api.bean.ReportCallContentDataBean data;
    private final boolean success;

    public ReportCallContentBean(boolean p1, com.yunke.module_api.bean.ReportCallContentDataBean p2)
    {
        this.success = p1;
        this.data = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ReportCallContentBean copy$default(com.yunke.module_api.bean.ReportCallContentBean p0, boolean p1, com.yunke.module_api.bean.ReportCallContentDataBean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.success;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.data;
        }
        return p0.copy(p1, p2);
    }

    public final boolean component1()
    {
        return this.success;
    }

    public final com.yunke.module_api.bean.ReportCallContentDataBean component2()
    {
        return this.data;
    }

    public final com.yunke.module_api.bean.ReportCallContentBean copy(boolean p1, com.yunke.module_api.bean.ReportCallContentDataBean p2)
    {
        this = new com.yunke.module_api.bean.ReportCallContentBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ReportCallContentBean)) {
                if (this.success == ((com.yunke.module_api.bean.ReportCallContentBean) p5).success) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_api.bean.ReportCallContentBean) p5).data)) {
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

    public final com.yunke.module_api.bean.ReportCallContentDataBean getData()
    {
        return this.data;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (Boolean.hashCode(this.success) * 31);
        int v1_1 = this.data;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.success;
        String v3_1 = this.data;
        StringBuilder v1_1 = new StringBuilder("ReportCallContentBean(success=");
        v1_1.append(v0_0);
        v1_1.append(", data=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
