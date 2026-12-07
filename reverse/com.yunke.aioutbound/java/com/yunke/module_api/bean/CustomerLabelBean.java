package com.yunke.module_api.bean;
public final class CustomerLabelBean implements java.io.Serializable {
    private final String labelGroupName;
    private final String labelId;
    private final String labelName;

    public CustomerLabelBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public CustomerLabelBean(String p1, String p2, String p3)
    {
        this.labelId = p1;
        this.labelName = p2;
        this.labelGroupName = p3;
        return;
    }

    public synthetic CustomerLabelBean(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CustomerLabelBean copy$default(com.yunke.module_api.bean.CustomerLabelBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.labelId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.labelName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.labelGroupName;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.labelId;
    }

    public final String component2()
    {
        return this.labelName;
    }

    public final String component3()
    {
        return this.labelGroupName;
    }

    public final com.yunke.module_api.bean.CustomerLabelBean copy(String p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.CustomerLabelBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CustomerLabelBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelId, ((com.yunke.module_api.bean.CustomerLabelBean) p5).labelId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelName, ((com.yunke.module_api.bean.CustomerLabelBean) p5).labelName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelGroupName, ((com.yunke.module_api.bean.CustomerLabelBean) p5).labelGroupName)) {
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

    public final String getLabelGroupName()
    {
        return this.labelGroupName;
    }

    public final String getLabelId()
    {
        return this.labelId;
    }

    public final String getLabelName()
    {
        return this.labelName;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.labelId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.labelName;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.labelGroupName;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ee.k(qq0.m("CustomerLabelBean(labelId=", this.labelId, ", labelName=", this.labelName, ", labelGroupName="), this.labelGroupName, ")");
    }
}
