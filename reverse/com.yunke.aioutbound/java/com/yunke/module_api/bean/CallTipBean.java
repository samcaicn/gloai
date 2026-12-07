package com.yunke.module_api.bean;
public final class CallTipBean implements java.io.Serializable {
    private boolean isSelected;
    private final String tipName;
    private final String tipSuperName;
    private final Integer tipType;

    public CallTipBean(Integer p1, String p2, String p3)
    {
        this.tipType = p1;
        this.tipSuperName = p2;
        this.tipName = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallTipBean copy$default(com.yunke.module_api.bean.CallTipBean p0, Integer p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.tipType;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.tipSuperName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.tipName;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.tipType;
    }

    public final String component2()
    {
        return this.tipSuperName;
    }

    public final String component3()
    {
        return this.tipName;
    }

    public final com.yunke.module_api.bean.CallTipBean copy(Integer p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.CallTipBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallTipBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipType, ((com.yunke.module_api.bean.CallTipBean) p5).tipType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipSuperName, ((com.yunke.module_api.bean.CallTipBean) p5).tipSuperName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipName, ((com.yunke.module_api.bean.CallTipBean) p5).tipName)) {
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

    public final String getTipName()
    {
        return this.tipName;
    }

    public final String getTipSuperName()
    {
        return this.tipSuperName;
    }

    public final Integer getTipType()
    {
        return this.tipType;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.tipType;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.tipSuperName;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.tipName;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.tipType;
        String v1 = this.tipSuperName;
        String v4_2 = this.tipName;
        StringBuilder v2_1 = new StringBuilder("CallTipBean(tipType=");
        v2_1.append(v0_0);
        v2_1.append(", tipSuperName=");
        v2_1.append(v1);
        v2_1.append(", tipName=");
        return ee.k(v2_1, v4_2, ")");
    }
}
