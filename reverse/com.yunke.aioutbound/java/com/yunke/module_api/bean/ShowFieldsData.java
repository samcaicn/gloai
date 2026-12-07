package com.yunke.module_api.bean;
public final class ShowFieldsData implements java.io.Serializable {
    private final java.util.List companyResult;
    private final java.util.List customerResult;

    public ShowFieldsData()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ShowFieldsData(java.util.List p1, java.util.List p2)
    {
        this.customerResult = p1;
        this.companyResult = p2;
        return;
    }

    public synthetic ShowFieldsData(java.util.List p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic com.yunke.module_api.bean.ShowFieldsData copy$default(com.yunke.module_api.bean.ShowFieldsData p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.customerResult;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.companyResult;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.customerResult;
    }

    public final java.util.List component2()
    {
        return this.companyResult;
    }

    public final com.yunke.module_api.bean.ShowFieldsData copy(java.util.List p1, java.util.List p2)
    {
        this = new com.yunke.module_api.bean.ShowFieldsData;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ShowFieldsData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerResult, ((com.yunke.module_api.bean.ShowFieldsData) p5).customerResult)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyResult, ((com.yunke.module_api.bean.ShowFieldsData) p5).companyResult)) {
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

    public final java.util.List getCompanyResult()
    {
        return this.companyResult;
    }

    public final java.util.List getCustomerResult()
    {
        return this.customerResult;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.customerResult;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.companyResult;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.customerResult;
        String v3_1 = this.companyResult;
        StringBuilder v1_1 = new StringBuilder("ShowFieldsData(customerResult=");
        v1_1.append(v0_0);
        v1_1.append(", companyResult=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
