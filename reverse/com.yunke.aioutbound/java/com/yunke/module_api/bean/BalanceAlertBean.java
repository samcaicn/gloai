package com.yunke.module_api.bean;
public final class BalanceAlertBean implements java.io.Serializable {
    private final Boolean canUse;
    private final String message;

    public BalanceAlertBean(Boolean p1, String p2)
    {
        this.canUse = p1;
        this.message = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BalanceAlertBean copy$default(com.yunke.module_api.bean.BalanceAlertBean p0, Boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.canUse;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final Boolean component1()
    {
        return this.canUse;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.BalanceAlertBean copy(Boolean p1, String p2)
    {
        this = new com.yunke.module_api.bean.BalanceAlertBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BalanceAlertBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.canUse, ((com.yunke.module_api.bean.BalanceAlertBean) p5).canUse)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.BalanceAlertBean) p5).message)) {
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

    public final Boolean getCanUse()
    {
        return this.canUse;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.canUse;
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
        String v0_0 = this.canUse;
        String v3_1 = this.message;
        StringBuilder v1_1 = new StringBuilder("BalanceAlertBean(canUse=");
        v1_1.append(v0_0);
        v1_1.append(", message=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
