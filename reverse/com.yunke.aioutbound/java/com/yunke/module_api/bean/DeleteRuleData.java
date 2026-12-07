package com.yunke.module_api.bean;
public final class DeleteRuleData implements java.io.Serializable {
    private final com.yunke.module_api.bean.DeleteRuleObj ruleObj;
    private final java.util.List seaAuth;

    public DeleteRuleData()
    {
        this(0, 0, 3, 0);
        return;
    }

    public DeleteRuleData(com.yunke.module_api.bean.DeleteRuleObj p1, java.util.List p2)
    {
        this.ruleObj = p1;
        this.seaAuth = p2;
        return;
    }

    public synthetic DeleteRuleData(com.yunke.module_api.bean.DeleteRuleObj p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.DeleteRuleData copy$default(com.yunke.module_api.bean.DeleteRuleData p0, com.yunke.module_api.bean.DeleteRuleObj p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.ruleObj;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.seaAuth;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.module_api.bean.DeleteRuleObj component1()
    {
        return this.ruleObj;
    }

    public final java.util.List component2()
    {
        return this.seaAuth;
    }

    public final com.yunke.module_api.bean.DeleteRuleData copy(com.yunke.module_api.bean.DeleteRuleObj p1, java.util.List p2)
    {
        this = new com.yunke.module_api.bean.DeleteRuleData;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DeleteRuleData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ruleObj, ((com.yunke.module_api.bean.DeleteRuleData) p5).ruleObj)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.seaAuth, ((com.yunke.module_api.bean.DeleteRuleData) p5).seaAuth)) {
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

    public final com.yunke.module_api.bean.DeleteRuleObj getRuleObj()
    {
        return this.ruleObj;
    }

    public final java.util.List getSeaAuth()
    {
        return this.seaAuth;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.ruleObj;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.seaAuth;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.ruleObj;
        String v3_1 = this.seaAuth;
        StringBuilder v1_1 = new StringBuilder("DeleteRuleData(ruleObj=");
        v1_1.append(v0_0);
        v1_1.append(", seaAuth=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
