package com.yunke.module_api.bean;
public final class PhoneCustomersBean implements java.io.Serializable {
    private final String additionalNotes;
    private final String cellphone;
    private final String customerCompany;
    private final String customerName;
    private final String otherInfo;
    private final String position;

    public PhoneCustomersBean(String p8, String p9, String p10)
    {
        this(p8, p9, 0, 0, p10, 0);
        return;
    }

    public PhoneCustomersBean(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.customerName = p1;
        this.cellphone = p2;
        this.customerCompany = p3;
        this.position = p4;
        this.otherInfo = p5;
        this.additionalNotes = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PhoneCustomersBean copy$default(com.yunke.module_api.bean.PhoneCustomersBean p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.customerName;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.cellphone;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.customerCompany;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.position;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.otherInfo;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.additionalNotes;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.customerName;
    }

    public final String component2()
    {
        return this.cellphone;
    }

    public final String component3()
    {
        return this.customerCompany;
    }

    public final String component4()
    {
        return this.position;
    }

    public final String component5()
    {
        return this.otherInfo;
    }

    public final String component6()
    {
        return this.additionalNotes;
    }

    public final com.yunke.module_api.bean.PhoneCustomersBean copy(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        return new com.yunke.module_api.bean.PhoneCustomersBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PhoneCustomersBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).customerName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).cellphone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCompany, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).customerCompany)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).position)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.otherInfo, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).otherInfo)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.additionalNotes, ((com.yunke.module_api.bean.PhoneCustomersBean) p5).additionalNotes)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAdditionalNotes()
    {
        return this.additionalNotes;
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final String getCustomerCompany()
    {
        return this.customerCompany;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getOtherInfo()
    {
        return this.otherInfo;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.customerName;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.cellphone;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.customerCompany;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.position;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.otherInfo;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v3_1 = this.additionalNotes;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v2_1 = this.customerCompany;
        String v3 = this.position;
        String v4 = this.otherInfo;
        String v8_2 = this.additionalNotes;
        StringBuilder v0_1 = qq0.m("PhoneCustomersBean(customerName=", this.customerName, ", cellphone=", this.cellphone, ", customerCompany=");
        qq0.x(v0_1, v2_1, ", position=", v3, ", otherInfo=");
        return s12.l(v0_1, v4, ", additionalNotes=", v8_2, ")");
    }
}
