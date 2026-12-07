package com.yunke.module_api.bean;
public final class SuccessCountBean implements java.io.Serializable {
    private final java.util.List successCount;

    public SuccessCountBean(java.util.List p1)
    {
        p1.getClass();
        this.successCount = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SuccessCountBean copy$default(com.yunke.module_api.bean.SuccessCountBean p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.successCount;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.successCount;
    }

    public final com.yunke.module_api.bean.SuccessCountBean copy(java.util.List p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.SuccessCountBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.SuccessCountBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.successCount, ((com.yunke.module_api.bean.SuccessCountBean) p4).successCount)) {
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

    public final java.util.List getSuccessCount()
    {
        return this.successCount;
    }

    public int hashCode()
    {
        return this.successCount.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.successCount;
        StringBuilder v0_1 = new StringBuilder("SuccessCountBean(successCount=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
