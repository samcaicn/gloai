package com.yunke.module_api.bean;
public final class SwitchUserBean implements java.io.Serializable {
    private final String company;
    private final String companyCode;
    private final String id;
    private final String name;
    private final String phone;
    private final String token;
    private final String userStatus;

    public SwitchUserBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        s12.t(p1, p2, p3);
        this.phone = p1;
        this.id = p2;
        this.token = p3;
        this.companyCode = p4;
        this.name = p5;
        this.userStatus = p6;
        this.company = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SwitchUserBean copy$default(com.yunke.module_api.bean.SwitchUserBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.token;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.companyCode;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.name;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.userStatus;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.company;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final String component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.token;
    }

    public final String component4()
    {
        return this.companyCode;
    }

    public final String component5()
    {
        return this.name;
    }

    public final String component6()
    {
        return this.userStatus;
    }

    public final String component7()
    {
        return this.company;
    }

    public final com.yunke.module_api.bean.SwitchUserBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.SwitchUserBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SwitchUserBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.SwitchUserBean) p5).phone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SwitchUserBean) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.SwitchUserBean) p5).token)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.SwitchUserBean) p5).companyCode)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.SwitchUserBean) p5).name)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userStatus, ((com.yunke.module_api.bean.SwitchUserBean) p5).userStatus)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.SwitchUserBean) p5).company)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getUserStatus()
    {
        return this.userStatus;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(ax3.b((this.phone.hashCode() * 31), 31, this.id), 31, this.token);
        int v2_0 = this.companyCode;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.name;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.userStatus;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v0_8 = ((v0_6 + v2_5) * 31);
        String v4_1 = this.company;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_8 + v3);
    }

    public String toString()
    {
        String v2_1 = this.token;
        String v3 = this.companyCode;
        String v4 = this.name;
        String v5 = this.userStatus;
        String v9_2 = this.company;
        StringBuilder v0_1 = qq0.m("SwitchUserBean(phone=", this.phone, ", id=", this.id, ", token=");
        qq0.x(v0_1, v2_1, ", companyCode=", v3, ", name=");
        qq0.x(v0_1, v4, ", userStatus=", v5, ", company=");
        return ee.k(v0_1, v9_2, ")");
    }
}
