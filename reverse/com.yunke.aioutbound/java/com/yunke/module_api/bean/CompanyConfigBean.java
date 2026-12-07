package com.yunke.module_api.bean;
public final class CompanyConfigBean implements java.io.Serializable {
    private final String company;
    private final String companyCode;
    private final String domain;
    private final Integer dtsSource;
    private final String headUrl;
    private final String imei;
    private final String quarkusDomain;
    private final String userCenterDomain;
    private final String userId;
    private final int userType;
    private final String wxzNewDomain;
    private final String ykPhoneDomain;

    public CompanyConfigBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Integer p11, String p12)
    {
        p1.getClass();
        this.userId = p1;
        this.company = p2;
        this.companyCode = p3;
        this.domain = p4;
        this.wxzNewDomain = p5;
        this.userCenterDomain = p6;
        this.ykPhoneDomain = p7;
        this.quarkusDomain = p8;
        this.headUrl = p9;
        this.userType = p10;
        this.dtsSource = p11;
        this.imei = p12;
        return;
    }

    public synthetic CompanyConfigBean(String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, int p24, Integer p25, String p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        String v9;
        if ((p27 & 128) == 0) {
            v9 = p22;
        } else {
            v9 = 0;
        }
        this(p15, p16, p17, p18, p19, p20, p21, v9, p23, p24, p25, p26);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CompanyConfigBean copy$default(com.yunke.module_api.bean.CompanyConfigBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Integer p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.company;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.companyCode;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.domain;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.wxzNewDomain;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.userCenterDomain;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.ykPhoneDomain;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.quarkusDomain;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.headUrl;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.userType;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.dtsSource;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.imei;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final int component10()
    {
        return this.userType;
    }

    public final Integer component11()
    {
        return this.dtsSource;
    }

    public final String component12()
    {
        return this.imei;
    }

    public final String component2()
    {
        return this.company;
    }

    public final String component3()
    {
        return this.companyCode;
    }

    public final String component4()
    {
        return this.domain;
    }

    public final String component5()
    {
        return this.wxzNewDomain;
    }

    public final String component6()
    {
        return this.userCenterDomain;
    }

    public final String component7()
    {
        return this.ykPhoneDomain;
    }

    public final String component8()
    {
        return this.quarkusDomain;
    }

    public final String component9()
    {
        return this.headUrl;
    }

    public final com.yunke.module_api.bean.CompanyConfigBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Integer p11, String p12)
    {
        p1.getClass();
        return new com.yunke.module_api.bean.CompanyConfigBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CompanyConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.CompanyConfigBean) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.CompanyConfigBean) p5).company)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.CompanyConfigBean) p5).companyCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.domain, ((com.yunke.module_api.bean.CompanyConfigBean) p5).domain)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxzNewDomain, ((com.yunke.module_api.bean.CompanyConfigBean) p5).wxzNewDomain)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userCenterDomain, ((com.yunke.module_api.bean.CompanyConfigBean) p5).userCenterDomain)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.ykPhoneDomain, ((com.yunke.module_api.bean.CompanyConfigBean) p5).ykPhoneDomain)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.quarkusDomain, ((com.yunke.module_api.bean.CompanyConfigBean) p5).quarkusDomain)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.module_api.bean.CompanyConfigBean) p5).headUrl)) {
                                                    if (this.userType == ((com.yunke.module_api.bean.CompanyConfigBean) p5).userType) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dtsSource, ((com.yunke.module_api.bean.CompanyConfigBean) p5).dtsSource)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.imei, ((com.yunke.module_api.bean.CompanyConfigBean) p5).imei)) {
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

    public final String getDomain()
    {
        return this.domain;
    }

    public final Integer getDtsSource()
    {
        return this.dtsSource;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getImei()
    {
        return this.imei;
    }

    public final String getQuarkusDomain()
    {
        return this.quarkusDomain;
    }

    public final String getUserCenterDomain()
    {
        return this.userCenterDomain;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final int getUserType()
    {
        return this.userType;
    }

    public final String getWxzNewDomain()
    {
        return this.wxzNewDomain;
    }

    public final String getYkPhoneDomain()
    {
        return this.ykPhoneDomain;
    }

    public final String getYkPhoneHost()
    {
        String v4_5;
        String v4_1 = this.ykPhoneDomain;
        if (v4_1 == null) {
            v4_5 = 0;
        } else {
            v4_5 = kotlin.text.StringsKt.trim(v4_1).toString();
        }
        if (v4_5 == null) {
            v4_5 = "";
        }
        if (v4_5.length() != 0) {
            String v4_2 = android.net.Uri.parse(v4_5);
            String v1_1 = v4_2.getScheme();
            if (v1_1 != null) {
                String v2 = v4_2.getHost();
                if (v2 != null) {
                    String v4_3 = v4_2.getPort();
                    if (v4_3 == -1) {
                        return ec4.c(v1_1, "://", v2);
                    } else {
                        StringBuilder v0_3 = new StringBuilder();
                        v0_3.append(v1_1);
                        v0_3.append("://");
                        v0_3.append(v2);
                        v0_3.append(":");
                        v0_3.append(v4_3);
                        return v0_3.toString();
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
    }

    public int hashCode()
    {
        int v2_0;
        int v0_11 = (this.userId.hashCode() * 31);
        int v2_12 = this.company;
        int v3 = 0;
        if (v2_12 != 0) {
            v2_0 = v2_12.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.companyCode;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.domain;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_7 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.wxzNewDomain;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_9 = ((v0_7 + v2_6) * 31);
        int v2_7 = this.userCenterDomain;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_12 = ((v0_9 + v2_8) * 31);
        int v2_9 = this.ykPhoneDomain;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_13;
        int v0_14 = ((v0_12 + v2_10) * 31);
        int v2_11 = this.quarkusDomain;
        if (v2_11 != 0) {
            v2_13 = v2_11.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_16 = ((v0_14 + v2_13) * 31);
        int v2_14 = this.headUrl;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_18;
        int v0_19 = s12.c(this.userType, ((v0_16 + v2_15) * 31), 31);
        int v2_17 = this.dtsSource;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v0_21 = ((v0_19 + v2_18) * 31);
        String v4_1 = this.imei;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_21 + v3);
    }

    public final boolean isDisAllowLogin()
    {
        int v1_3;
        int v1_1 = this.imei;
        if ((v1_1 != 0) && (v1_1.length() != 0)) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        return (v1_3 ^ 1);
    }

    public String toString()
    {
        String v2_0 = this.companyCode;
        String v3 = this.domain;
        String v4 = this.wxzNewDomain;
        String v5 = this.userCenterDomain;
        String v6 = this.ykPhoneDomain;
        String v7 = this.quarkusDomain;
        String v8 = this.headUrl;
        int v9 = this.userType;
        Integer v10 = this.dtsSource;
        String v14_1 = this.imei;
        StringBuilder v0_1 = qq0.m("CompanyConfigBean(userId=", this.userId, ", company=", this.company, ", companyCode=");
        qq0.x(v0_1, v2_0, ", domain=", v3, ", wxzNewDomain=");
        qq0.x(v0_1, v4, ", userCenterDomain=", v5, ", ykPhoneDomain=");
        qq0.x(v0_1, v6, ", quarkusDomain=", v7, ", headUrl=");
        qq0.v(v0_1, v8, ", userType=", v9, ", dtsSource=");
        v0_1.append(v10);
        v0_1.append(", imei=");
        v0_1.append(v14_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
