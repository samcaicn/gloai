package com.yunke.module_api.bean;
public final class UserInfoBean implements java.io.Serializable {
    private final String account;
    private final String address;
    private final String company;
    private final String companyCode;
    private final Integer customerCount;
    private final String department;
    private final String departmentId;
    private final String email;
    private final Boolean haveSetPassword;
    private final String headUrl;
    private final String id;
    private final String imei;
    private final String loginId;
    private final String name;
    private final String phone;
    private final Boolean power;
    private final Boolean queryQywxStatus;
    private final java.util.List route;
    private final String telephone;
    private final Integer userStatus;
    private final Integer userType;

    public UserInfoBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Integer p10, String p11, String p12, String p13, String p14, Integer p15, Boolean p16, Boolean p17, Integer p18, Boolean p19, java.util.List p20, String p21)
    {
        p1.getClass();
        this.id = p1;
        this.company = p2;
        this.companyCode = p3;
        this.imei = p4;
        this.departmentId = p5;
        this.department = p6;
        this.name = p7;
        this.phone = p8;
        this.account = p9;
        this.userType = p10;
        this.telephone = p11;
        this.address = p12;
        this.email = p13;
        this.loginId = p14;
        this.userStatus = p15;
        this.queryQywxStatus = p16;
        this.power = p17;
        this.customerCount = p18;
        this.haveSetPassword = p19;
        this.route = p20;
        this.headUrl = p21;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UserInfoBean copy$default(com.yunke.module_api.bean.UserInfoBean p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, Integer p27, String p28, String p29, String p30, String p31, Integer p32, Boolean p33, Boolean p34, Integer p35, Boolean p36, java.util.List p37, String p38, int p39, Object p40)
    {
        Integer v2_1;
        if ((p39 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p39 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.company;
        }
        String v4_1;
        if ((p39 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.companyCode;
        }
        String v5_1;
        if ((p39 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.imei;
        }
        String v6_1;
        if ((p39 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.departmentId;
        }
        String v7_1;
        if ((p39 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.department;
        }
        String v8_1;
        if ((p39 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.name;
        }
        String v9_1;
        if ((p39 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.phone;
        }
        String v10_1;
        if ((p39 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.account;
        }
        Integer v11_1;
        if ((p39 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.userType;
        }
        String v12_1;
        if ((p39 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.telephone;
        }
        String v13_1;
        if ((p39 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.address;
        }
        String v14_1;
        if ((p39 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.email;
        }
        String v15_1;
        if ((p39 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.loginId;
        }
        Integer v2_3;
        if ((p39 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.userStatus;
        }
        String v1_1;
        if ((p39 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.queryQywxStatus;
        }
        String v1_2;
        if ((p39 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.power;
        }
        String v1_3;
        if ((p39 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.customerCount;
        }
        String v1_4;
        if ((p39 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.haveSetPassword;
        }
        String v1_5;
        if ((p39 & 524288) == 0) {
            v1_5 = p37;
        } else {
            v1_5 = p17.route;
        }
        java.util.List v39_1;
        String v38_1;
        if ((p39 & 1048576) == 0) {
            v39_1 = p38;
            v38_1 = v1_5;
        } else {
            v38_1 = v1_5;
            v39_1 = p17.headUrl;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v1_4, v38_1, v39_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.userType;
    }

    public final String component11()
    {
        return this.telephone;
    }

    public final String component12()
    {
        return this.address;
    }

    public final String component13()
    {
        return this.email;
    }

    public final String component14()
    {
        return this.loginId;
    }

    public final Integer component15()
    {
        return this.userStatus;
    }

    public final Boolean component16()
    {
        return this.queryQywxStatus;
    }

    public final Boolean component17()
    {
        return this.power;
    }

    public final Integer component18()
    {
        return this.customerCount;
    }

    public final Boolean component19()
    {
        return this.haveSetPassword;
    }

    public final String component2()
    {
        return this.company;
    }

    public final java.util.List component20()
    {
        return this.route;
    }

    public final String component21()
    {
        return this.headUrl;
    }

    public final String component3()
    {
        return this.companyCode;
    }

    public final String component4()
    {
        return this.imei;
    }

    public final String component5()
    {
        return this.departmentId;
    }

    public final String component6()
    {
        return this.department;
    }

    public final String component7()
    {
        return this.name;
    }

    public final String component8()
    {
        return this.phone;
    }

    public final String component9()
    {
        return this.account;
    }

    public final com.yunke.module_api.bean.UserInfoBean copy(String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, Integer p32, String p33, String p34, String p35, String p36, Integer p37, Boolean p38, Boolean p39, Integer p40, Boolean p41, java.util.List p42, String p43)
    {
        p23.getClass();
        return new com.yunke.module_api.bean.UserInfoBean(p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UserInfoBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.UserInfoBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.UserInfoBean) p5).company)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.UserInfoBean) p5).companyCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.imei, ((com.yunke.module_api.bean.UserInfoBean) p5).imei)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.departmentId, ((com.yunke.module_api.bean.UserInfoBean) p5).departmentId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.department, ((com.yunke.module_api.bean.UserInfoBean) p5).department)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.UserInfoBean) p5).name)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.UserInfoBean) p5).phone)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.account, ((com.yunke.module_api.bean.UserInfoBean) p5).account)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userType, ((com.yunke.module_api.bean.UserInfoBean) p5).userType)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.telephone, ((com.yunke.module_api.bean.UserInfoBean) p5).telephone)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.address, ((com.yunke.module_api.bean.UserInfoBean) p5).address)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.email, ((com.yunke.module_api.bean.UserInfoBean) p5).email)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.loginId, ((com.yunke.module_api.bean.UserInfoBean) p5).loginId)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userStatus, ((com.yunke.module_api.bean.UserInfoBean) p5).userStatus)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.queryQywxStatus, ((com.yunke.module_api.bean.UserInfoBean) p5).queryQywxStatus)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.power, ((com.yunke.module_api.bean.UserInfoBean) p5).power)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCount, ((com.yunke.module_api.bean.UserInfoBean) p5).customerCount)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.haveSetPassword, ((com.yunke.module_api.bean.UserInfoBean) p5).haveSetPassword)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.route, ((com.yunke.module_api.bean.UserInfoBean) p5).route)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.module_api.bean.UserInfoBean) p5).headUrl)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAccount()
    {
        return this.account;
    }

    public final String getAddress()
    {
        return this.address;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Integer getCustomerCount()
    {
        return this.customerCount;
    }

    public final String getDepartment()
    {
        return this.department;
    }

    public final String getDepartmentId()
    {
        return this.departmentId;
    }

    public final String getEmail()
    {
        return this.email;
    }

    public final Boolean getHaveSetPassword()
    {
        return this.haveSetPassword;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getImei()
    {
        return this.imei;
    }

    public final String getLoginId()
    {
        return this.loginId;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final Boolean getPower()
    {
        return this.power;
    }

    public final Boolean getQueryQywxStatus()
    {
        return this.queryQywxStatus;
    }

    public final java.util.List getRoute()
    {
        return this.route;
    }

    public final String getTelephone()
    {
        return this.telephone;
    }

    public final Integer getUserStatus()
    {
        return this.userStatus;
    }

    public final Integer getUserType()
    {
        return this.userType;
    }

    public int hashCode()
    {
        int v1_32;
        int v0_21 = (this.id.hashCode() * 31);
        int v1_19 = this.company;
        int v2 = 0;
        if (v1_19 != 0) {
            v1_32 = v1_19.hashCode();
        } else {
            v1_32 = 0;
        }
        int v1_12;
        int v0_6 = ((v0_21 + v1_32) * 31);
        int v1_6 = this.companyCode;
        if (v1_6 != 0) {
            v1_12 = v1_6.hashCode();
        } else {
            v1_12 = 0;
        }
        int v1_14;
        int v0_17 = ((v0_6 + v1_12) * 31);
        int v1_13 = this.imei;
        if (v1_13 != 0) {
            v1_14 = v1_13.hashCode();
        } else {
            v1_14 = 0;
        }
        int v1_16;
        int v0_20 = ((v0_17 + v1_14) * 31);
        int v1_15 = this.departmentId;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        int v1_18;
        int v0_23 = ((v0_20 + v1_16) * 31);
        int v1_17 = this.department;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_21;
        int v0_25 = ((v0_23 + v1_18) * 31);
        int v1_20 = this.name;
        if (v1_20 != 0) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v1_23;
        int v0_27 = ((v0_25 + v1_21) * 31);
        int v1_22 = this.phone;
        if (v1_22 != 0) {
            v1_23 = v1_22.hashCode();
        } else {
            v1_23 = 0;
        }
        int v1_25;
        int v0_29 = ((v0_27 + v1_23) * 31);
        int v1_24 = this.account;
        if (v1_24 != 0) {
            v1_25 = v1_24.hashCode();
        } else {
            v1_25 = 0;
        }
        int v1_27;
        int v0_31 = ((v0_29 + v1_25) * 31);
        int v1_26 = this.userType;
        if (v1_26 != 0) {
            v1_27 = v1_26.hashCode();
        } else {
            v1_27 = 0;
        }
        int v1_29;
        int v0_33 = ((v0_31 + v1_27) * 31);
        int v1_28 = this.telephone;
        if (v1_28 != 0) {
            v1_29 = v1_28.hashCode();
        } else {
            v1_29 = 0;
        }
        int v1_31;
        int v0_35 = ((v0_33 + v1_29) * 31);
        int v1_30 = this.address;
        if (v1_30 != 0) {
            v1_31 = v1_30.hashCode();
        } else {
            v1_31 = 0;
        }
        int v1_34;
        int v0_37 = ((v0_35 + v1_31) * 31);
        int v1_33 = this.email;
        if (v1_33 != 0) {
            v1_34 = v1_33.hashCode();
        } else {
            v1_34 = 0;
        }
        int v1_36;
        int v0_39 = ((v0_37 + v1_34) * 31);
        int v1_35 = this.loginId;
        if (v1_35 != 0) {
            v1_36 = v1_35.hashCode();
        } else {
            v1_36 = 0;
        }
        int v1_0;
        int v0_41 = ((v0_39 + v1_36) * 31);
        int v1_37 = this.userStatus;
        if (v1_37 != 0) {
            v1_0 = v1_37.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_3 = ((v0_41 + v1_0) * 31);
        int v1_1 = this.queryQywxStatus;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_3 + v1_2) * 31);
        int v1_3 = this.power;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_7;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.customerCount;
        if (v1_5 != 0) {
            v1_7 = v1_5.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_9;
        int v0_10 = ((v0_8 + v1_7) * 31);
        int v1_8 = this.haveSetPassword;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_9) * 31);
        int v1_10 = this.route;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v0_14 = ((v0_12 + v1_11) * 31);
        String v3_1 = this.headUrl;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_14 + v2);
    }

    public String toString()
    {
        String v3_0 = this.companyCode;
        String v4 = this.imei;
        String v5 = this.departmentId;
        String v6 = this.department;
        String v7 = this.name;
        String v8 = this.phone;
        String v9 = this.account;
        Integer v10 = this.userType;
        String v11 = this.telephone;
        String v12 = this.address;
        String v14 = this.loginId;
        Integer v16 = this.userStatus;
        Boolean v17 = this.queryQywxStatus;
        Boolean v18 = this.power;
        Integer v19 = this.customerCount;
        Boolean v20 = this.haveSetPassword;
        String v23_1 = this.headUrl;
        java.util.List v21 = this.route;
        String v22 = this.email;
        String v0_3 = qq0.m("UserInfoBean(id=", this.id, ", company=", this.company, ", companyCode=");
        qq0.x(v0_3, v3_0, ", imei=", v4, ", departmentId=");
        qq0.x(v0_3, v5, ", department=", v6, ", name=");
        qq0.x(v0_3, v7, ", phone=", v8, ", account=");
        qq0.w(v0_3, v9, ", userType=", v10, ", telephone=");
        qq0.x(v0_3, v11, ", address=", v12, ", email=");
        qq0.x(v0_3, v22, ", loginId=", v14, ", userStatus=");
        v0_3.append(v16);
        v0_3.append(", queryQywxStatus=");
        v0_3.append(v17);
        v0_3.append(", power=");
        v0_3.append(v18);
        v0_3.append(", customerCount=");
        v0_3.append(v19);
        v0_3.append(", haveSetPassword=");
        v0_3.append(v20);
        v0_3.append(", route=");
        v0_3.append(v21);
        v0_3.append(", headUrl=");
        return ee.k(v0_3, v23_1, ")");
    }
}
