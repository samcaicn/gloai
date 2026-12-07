package com.yunke.module_api.bean;
public final class AuthBindResultBean implements java.io.Serializable {
    private final String bindState;
    private final String companyCode;
    private final com.yunke.module_api.bean.WXBindExt dataExt;
    private final String name;
    private final String openId;
    private final String openToken;
    private final String phone;
    private final String token;
    private final String unionId;
    private final String userId;
    private final String userType;

    public AuthBindResultBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, com.yunke.module_api.bean.WXBindExt p11)
    {
        this.bindState = p1;
        this.phone = p2;
        this.companyCode = p3;
        this.name = p4;
        this.userType = p5;
        this.userId = p6;
        this.token = p7;
        this.openId = p8;
        this.unionId = p9;
        this.openToken = p10;
        this.dataExt = p11;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AuthBindResultBean copy$default(com.yunke.module_api.bean.AuthBindResultBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, com.yunke.module_api.bean.WXBindExt p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.bindState;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.phone;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.companyCode;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.userType;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.userId;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.token;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.openId;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.unionId;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.openToken;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.dataExt;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.bindState;
    }

    public final String component10()
    {
        return this.openToken;
    }

    public final com.yunke.module_api.bean.WXBindExt component11()
    {
        return this.dataExt;
    }

    public final String component2()
    {
        return this.phone;
    }

    public final String component3()
    {
        return this.companyCode;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.userType;
    }

    public final String component6()
    {
        return this.userId;
    }

    public final String component7()
    {
        return this.token;
    }

    public final String component8()
    {
        return this.openId;
    }

    public final String component9()
    {
        return this.unionId;
    }

    public final com.yunke.module_api.bean.AuthBindResultBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, com.yunke.module_api.bean.WXBindExt p11)
    {
        return new com.yunke.module_api.bean.AuthBindResultBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AuthBindResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindState, ((com.yunke.module_api.bean.AuthBindResultBean) p5).bindState)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.AuthBindResultBean) p5).phone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.AuthBindResultBean) p5).companyCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.AuthBindResultBean) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userType, ((com.yunke.module_api.bean.AuthBindResultBean) p5).userType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.AuthBindResultBean) p5).userId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.AuthBindResultBean) p5).token)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.openId, ((com.yunke.module_api.bean.AuthBindResultBean) p5).openId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.unionId, ((com.yunke.module_api.bean.AuthBindResultBean) p5).unionId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.openToken, ((com.yunke.module_api.bean.AuthBindResultBean) p5).openToken)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataExt, ((com.yunke.module_api.bean.AuthBindResultBean) p5).dataExt)) {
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
            return 1;
        }
    }

    public final String getBindState()
    {
        return this.bindState;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final com.yunke.module_api.bean.WXBindExt getDataExt()
    {
        return this.dataExt;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getOpenId()
    {
        return this.openId;
    }

    public final String getOpenToken()
    {
        return this.openToken;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getUnionId()
    {
        return this.unionId;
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
        int v0_9;
        int v0_0 = this.bindState;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.phone;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.companyCode;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.name;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.userType;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.userId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.token;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.openId;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.unionId;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.openToken;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v0_20 = ((v0_18 + v2_16) * 31);
        com.yunke.module_api.bean.WXBindExt v3_1 = this.dataExt;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_20 + v1);
    }

    public String toString()
    {
        String v2_0 = this.companyCode;
        String v3 = this.name;
        String v4 = this.userType;
        String v5 = this.userId;
        String v6 = this.token;
        String v7 = this.openId;
        String v8 = this.unionId;
        String v9 = this.openToken;
        String v13_1 = this.dataExt;
        StringBuilder v0_1 = qq0.m("AuthBindResultBean(bindState=", this.bindState, ", phone=", this.phone, ", companyCode=");
        qq0.x(v0_1, v2_0, ", name=", v3, ", userType=");
        qq0.x(v0_1, v4, ", userId=", v5, ", token=");
        qq0.x(v0_1, v6, ", openId=", v7, ", unionId=");
        qq0.x(v0_1, v8, ", openToken=", v9, ", dataExt=");
        v0_1.append(v13_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
