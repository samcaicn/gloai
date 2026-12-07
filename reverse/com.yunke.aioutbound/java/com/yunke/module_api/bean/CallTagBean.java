package com.yunke.module_api.bean;
public final class CallTagBean implements java.io.Serializable {
    private final java.util.List callTips;
    private boolean isSelected;
    private final Integer orderFlag;
    private final String tipSuperName;

    public CallTagBean(String p1, Integer p2, java.util.List p3)
    {
        p3.getClass();
        this.tipSuperName = p1;
        this.orderFlag = p2;
        this.callTips = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallTagBean copy$default(com.yunke.module_api.bean.CallTagBean p0, String p1, Integer p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.tipSuperName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.orderFlag;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.callTips;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.tipSuperName;
    }

    public final Integer component2()
    {
        return this.orderFlag;
    }

    public final java.util.List component3()
    {
        return this.callTips;
    }

    public final com.yunke.module_api.bean.CallTagBean copy(String p1, Integer p2, java.util.List p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.CallTagBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallTagBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipSuperName, ((com.yunke.module_api.bean.CallTagBean) p5).tipSuperName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderFlag, ((com.yunke.module_api.bean.CallTagBean) p5).orderFlag)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callTips, ((com.yunke.module_api.bean.CallTagBean) p5).callTips)) {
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

    public final java.util.List getCallTips()
    {
        return this.callTips;
    }

    public final Integer getOrderFlag()
    {
        return this.orderFlag;
    }

    public final String getTipSuperName()
    {
        return this.tipSuperName;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.tipSuperName;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        Integer v2 = this.orderFlag;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (this.callTips.hashCode() + ((v0_4 + v1) * 31));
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
        String v0_0 = this.tipSuperName;
        Integer v1 = this.orderFlag;
        String v4_2 = this.callTips;
        StringBuilder v2_1 = new StringBuilder("CallTagBean(tipSuperName=");
        v2_1.append(v0_0);
        v2_1.append(", orderFlag=");
        v2_1.append(v1);
        v2_1.append(", callTips=");
        return ax3.r(v2_1, v4_2, ")");
    }
}
