package com.yunke.module_api.bean;
public final class CustomersBean implements java.io.Serializable {
    private int actState;
    private final String cellPhone;
    private final String company;
    private final String customerName;
    private final String id;
    private boolean isCheck;
    private final String planId;
    private String remark;

    public CustomersBean(String p1, String p2, String p3, String p4, String p5)
    {
        this.id = p1;
        this.planId = p2;
        this.customerName = p3;
        this.cellPhone = p4;
        this.company = p5;
        this.remark = "";
        return;
    }

    public static synthetic com.yunke.module_api.bean.CustomersBean copy$default(com.yunke.module_api.bean.CustomersBean p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.planId;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.customerName;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.cellPhone;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.company;
        }
        return p0.copy(p1, p2, p3, p4, p5);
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

    public final com.yunke.module_api.bean.CustomersBean copy(String p1, String p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.CustomersBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CustomersBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.CustomersBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.planId, ((com.yunke.module_api.bean.CustomersBean) p5).planId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.CustomersBean) p5).customerName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.CustomersBean) p5).cellPhone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.CustomersBean) p5).company)) {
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

    public final String getRemark()
    {
        return this.remark;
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
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.planId;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.customerName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.cellPhone;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.company;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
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

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.customerName;
        String v3 = this.cellPhone;
        String v7_2 = this.company;
        StringBuilder v0_1 = qq0.m("CustomersBean(id=", this.id, ", planId=", this.planId, ", customerName=");
        qq0.x(v0_1, v2, ", cellPhone=", v3, ", company=");
        return ee.k(v0_1, v7_2, ")");
    }
}
