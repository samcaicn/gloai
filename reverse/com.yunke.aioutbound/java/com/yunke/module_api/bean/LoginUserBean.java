package com.yunke.module_api.bean;
public final class LoginUserBean implements java.io.Serializable {
    private final String bindState;
    private final String company;
    private final String companyCode;
    private final String name;
    private final String phone;
    private final String token;
    private final String userCompanyId;
    private final String userId;
    private final String userType;

    public LoginUserBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        s12.t(p1, p2, p3);
        this.phone = p1;
        this.userId = p2;
        this.token = p3;
        this.userCompanyId = p4;
        this.companyCode = p5;
        this.name = p6;
        this.bindState = p7;
        this.company = p8;
        this.userType = p9;
        return;
    }

    public static synthetic com.yunke.module_api.bean.LoginUserBean copy$default(com.yunke.module_api.bean.LoginUserBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.token;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.userCompanyId;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.companyCode;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.name;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.bindState;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.company;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.userType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.token;
    }

    public final String component4()
    {
        return this.userCompanyId;
    }

    public final String component5()
    {
        return this.companyCode;
    }

    public final String component6()
    {
        return this.name;
    }

    public final String component7()
    {
        return this.bindState;
    }

    public final String component8()
    {
        return this.company;
    }

    public final String component9()
    {
        return this.userType;
    }

    public final com.yunke.module_api.bean.LoginUserBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.LoginUserBean(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.LoginUserBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.LoginUserBean) p5).phone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.LoginUserBean) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.LoginUserBean) p5).token)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userCompanyId, ((com.yunke.module_api.bean.LoginUserBean) p5).userCompanyId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.LoginUserBean) p5).companyCode)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.LoginUserBean) p5).name)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindState, ((com.yunke.module_api.bean.LoginUserBean) p5).bindState)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.LoginUserBean) p5).company)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userType, ((com.yunke.module_api.bean.LoginUserBean) p5).userType)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getBindState()
    {
        return this.bindState;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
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

    public final String getUserCompanyId()
    {
        return this.userCompanyId;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserType()
    {
        return this.userType;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(ax3.b((this.phone.hashCode() * 31), 31, this.userId), 31, this.token);
        int v2_0 = this.userCompanyId;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.companyCode;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.name;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.bindState;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        int v2_8 = this.company;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v0_13 = ((v0_10 + v2_9) * 31);
        String v4_1 = this.userType;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_13 + v3);
    }

    public String toString()
    {
        String v2_1 = this.token;
        String v3 = this.userCompanyId;
        String v4 = this.companyCode;
        String v5 = this.name;
        String v6 = this.bindState;
        String v7 = this.company;
        String v11_2 = this.userType;
        StringBuilder v0_1 = qq0.m("LoginUserBean(phone=", this.phone, ", userId=", this.userId, ", token=");
        qq0.x(v0_1, v2_1, ", userCompanyId=", v3, ", companyCode=");
        qq0.x(v0_1, v4, ", name=", v5, ", bindState=");
        qq0.x(v0_1, v6, ", company=", v7, ", userType=");
        return ee.k(v0_1, v11_2, ")");
    }
}
