package com.yunke.module_api.bean;
public final class RechargeConfigBean implements java.io.Serializable {
    private final int showStatus;

    public RechargeConfigBean(int p1)
    {
        this.showStatus = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.RechargeConfigBean copy$default(com.yunke.module_api.bean.RechargeConfigBean p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.showStatus;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.showStatus;
    }

    public final com.yunke.module_api.bean.RechargeConfigBean copy(int p1)
    {
        this = new com.yunke.module_api.bean.RechargeConfigBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.RechargeConfigBean)) {
                if (this.showStatus == ((com.yunke.module_api.bean.RechargeConfigBean) p4).showStatus) {
                    return 1;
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

    public final int getShowStatus()
    {
        return this.showStatus;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.showStatus);
    }

    public String toString()
    {
        return qq0.f(this.showStatus, "RechargeConfigBean(showStatus=", ")");
    }
}
