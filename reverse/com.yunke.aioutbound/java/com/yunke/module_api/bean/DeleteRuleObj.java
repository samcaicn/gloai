package com.yunke.module_api.bean;
public final class DeleteRuleObj implements java.io.Serializable {
    private final java.util.List interWatersList;

    public DeleteRuleObj()
    {
        this(0, 1, 0);
        return;
    }

    public DeleteRuleObj(java.util.List p1)
    {
        this.interWatersList = p1;
        return;
    }

    public synthetic DeleteRuleObj(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.DeleteRuleObj copy$default(com.yunke.module_api.bean.DeleteRuleObj p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.interWatersList;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.interWatersList;
    }

    public final com.yunke.module_api.bean.DeleteRuleObj copy(java.util.List p1)
    {
        this = new com.yunke.module_api.bean.DeleteRuleObj;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.DeleteRuleObj)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.interWatersList, ((com.yunke.module_api.bean.DeleteRuleObj) p4).interWatersList)) {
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

    public final java.util.List getInterWatersList()
    {
        return this.interWatersList;
    }

    public int hashCode()
    {
        int v0_1 = this.interWatersList;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.interWatersList;
        StringBuilder v0_1 = new StringBuilder("DeleteRuleObj(interWatersList=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
