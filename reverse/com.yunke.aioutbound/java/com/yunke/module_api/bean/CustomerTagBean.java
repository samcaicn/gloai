package com.yunke.module_api.bean;
public final class CustomerTagBean implements java.io.Serializable {
    private final String actionLabels;
    private final String id;
    private final String labelId;
    private final String labelName;

    public CustomerTagBean()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CustomerTagBean(String p1, String p2, String p3, String p4)
    {
        this.id = p1;
        this.labelId = p2;
        this.labelName = p3;
        this.actionLabels = p4;
        return;
    }

    public synthetic CustomerTagBean(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CustomerTagBean copy$default(com.yunke.module_api.bean.CustomerTagBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.labelId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.labelName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.actionLabels;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.labelId;
    }

    public final String component3()
    {
        return this.labelName;
    }

    public final String component4()
    {
        return this.actionLabels;
    }

    public final com.yunke.module_api.bean.CustomerTagBean copy(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.module_api.bean.CustomerTagBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CustomerTagBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.CustomerTagBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelId, ((com.yunke.module_api.bean.CustomerTagBean) p5).labelId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelName, ((com.yunke.module_api.bean.CustomerTagBean) p5).labelName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionLabels, ((com.yunke.module_api.bean.CustomerTagBean) p5).actionLabels)) {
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

    public final String getActionLabels()
    {
        return this.actionLabels;
    }

    public final String getId()
    {
        return this.id;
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
        int v2_3 = this.labelId;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.labelName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.actionLabels;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        return s12.l(qq0.m("CustomerTagBean(id=", this.id, ", labelId=", this.labelId, ", labelName="), this.labelName, ", actionLabels=", this.actionLabels, ")");
    }
}
