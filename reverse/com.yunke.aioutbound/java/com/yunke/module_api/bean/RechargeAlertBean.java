package com.yunke.module_api.bean;
public final class RechargeAlertBean implements java.io.Serializable {
    private final String message;
    private final Boolean needAlert;

    public RechargeAlertBean(Boolean p1, String p2)
    {
        this.needAlert = p1;
        this.message = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.RechargeAlertBean copy$default(com.yunke.module_api.bean.RechargeAlertBean p0, Boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.needAlert;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final Boolean component1()
    {
        return this.needAlert;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.RechargeAlertBean copy(Boolean p1, String p2)
    {
        this = new com.yunke.module_api.bean.RechargeAlertBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RechargeAlertBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.needAlert, ((com.yunke.module_api.bean.RechargeAlertBean) p5).needAlert)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.RechargeAlertBean) p5).message)) {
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

    public final String getMessage()
    {
        return this.message;
    }

    public final Boolean getNeedAlert()
    {
        return this.needAlert;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.needAlert;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.message;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.needAlert;
        String v3_1 = this.message;
        StringBuilder v1_1 = new StringBuilder("RechargeAlertBean(needAlert=");
        v1_1.append(v0_0);
        v1_1.append(", message=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
