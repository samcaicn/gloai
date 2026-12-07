package com.yunke.module_api.bean;
public final class OtherCallInfoBean implements java.io.Serializable {
    private final String initiateRemark;
    private final String receiveRemark;

    public OtherCallInfoBean(String p1, String p2)
    {
        this.initiateRemark = p1;
        this.receiveRemark = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.OtherCallInfoBean copy$default(com.yunke.module_api.bean.OtherCallInfoBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.initiateRemark;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.receiveRemark;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.initiateRemark;
    }

    public final String component2()
    {
        return this.receiveRemark;
    }

    public final com.yunke.module_api.bean.OtherCallInfoBean copy(String p1, String p2)
    {
        this = new com.yunke.module_api.bean.OtherCallInfoBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OtherCallInfoBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.initiateRemark, ((com.yunke.module_api.bean.OtherCallInfoBean) p5).initiateRemark)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiveRemark, ((com.yunke.module_api.bean.OtherCallInfoBean) p5).receiveRemark)) {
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

    public final String getInitiateRemark()
    {
        return this.initiateRemark;
    }

    public final String getReceiveRemark()
    {
        return this.receiveRemark;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.initiateRemark;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.receiveRemark;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return s12.k("OtherCallInfoBean(initiateRemark=", this.initiateRemark, ", receiveRemark=", this.receiveRemark, ")");
    }
}
