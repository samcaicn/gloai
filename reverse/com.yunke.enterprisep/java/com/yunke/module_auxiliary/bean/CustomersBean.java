package com.yunke.module_auxiliary.bean;
public final class CustomersBean implements java.io.Serializable {
    private int actState;
    private final String cellPhone;
    private final String company;
    private final String customerName;
    private final String id;
    private boolean isCheck;
    private final String planId;

    public CustomersBean(String p1, String p2, String p3, String p4, String p5)
    {
        this.id = p1;
        this.planId = p2;
        this.customerName = p3;
        this.cellPhone = p4;
        this.company = p5;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.CustomersBean copy$default(com.yunke.module_auxiliary.bean.CustomersBean p3, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p4 = p3.id;
        }
        if ((p9 & 2) != 0) {
            p5 = p3.planId;
        }
        if ((p9 & 4) != 0) {
            p6 = p3.customerName;
        }
        if ((p9 & 8) != 0) {
            p7 = p3.cellPhone;
        }
        if ((p9 & 16) != 0) {
            p8 = p3.company;
        }
        return p3.copy(p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.planId;
    }

    public final String component3()
    {
        return this.customerName;
    }

    public final String component4()
    {
        return this.cellPhone;
    }

    public final String component5()
    {
        return this.company;
    }

    public final com.yunke.module_auxiliary.bean.CustomersBean copy(String p8, String p9, String p10, String p11, String p12)
    {
        com.yunke.module_auxiliary.bean.CustomersBean v6 = new com.yunke.module_auxiliary.bean.CustomersBean;
        v6(p8, p9, p10, p11, p12);
        return v6;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.CustomersBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_auxiliary.bean.CustomersBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.planId, ((com.yunke.module_auxiliary.bean.CustomersBean) p5).planId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_auxiliary.bean.CustomersBean) p5).customerName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_auxiliary.bean.CustomersBean) p5).cellPhone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_auxiliary.bean.CustomersBean) p5).company)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getActState()
    {
        return this.actState;
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getPlanId()
    {
        return this.planId;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        String v2_0;
        int v0_9 = (v0_8 * 31);
        String v2_6 = this.planId;
        if (v2_6 != null) {
            v2_0 = v2_6.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        String v2_1 = this.customerName;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.cellPhone;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.company;
        if (v2_5 != null) {
            v1 = v2_5.hashCode();
        }
        return (v0_6 + v1);
    }

    public final boolean isCheck()
    {
        return this.isCheck;
    }

    public final void setActState(int p1)
    {
        this.actState = p1;
        return;
    }

    public final void setCheck(boolean p1)
    {
        this.isCheck = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.customerName;
        String v3 = this.cellPhone;
        String v4 = this.company;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("CustomersBean(id=", this.id, ", planId=", this.planId, ", customerName=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_2, v2, ", cellPhone=", v3, ", company=");
        return g.q(v0_2, v4, ")");
    }
}
