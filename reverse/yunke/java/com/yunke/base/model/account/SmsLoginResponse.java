package com.yunke.base.model.account;
public final class SmsLoginResponse {
    private final java.util.List companies;
    private final String companyCode;
    private final String companyName;
    private final String message;
    private final String name;
    private final boolean needSelectCompany;
    private final String phone;
    private final String sessionId;
    private final String ticket;
    private final String token;
    private final String userId;
    private final Integer userStatus;

    public SmsLoginResponse()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public SmsLoginResponse(String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, boolean p9, String p10, java.util.List p11, String p12)
    {
        this.token = p1;
        this.sessionId = p2;
        this.userId = p3;
        this.name = p4;
        this.phone = p5;
        this.companyCode = p6;
        this.companyName = p7;
        this.userStatus = p8;
        this.needSelectCompany = p9;
        this.ticket = p10;
        this.companies = p11;
        this.message = p12;
        return;
    }

    public synthetic SmsLoginResponse(String p2, String p3, String p4, String p5, String p6, String p7, String p8, Integer p9, boolean p10, String p11, java.util.List p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = 0;
        }
        if ((p14 & 2) != 0) {
            p3 = 0;
        }
        if ((p14 & 4) != 0) {
            p4 = 0;
        }
        if ((p14 & 8) != 0) {
            p5 = 0;
        }
        if ((p14 & 16) != 0) {
            p6 = 0;
        }
        if ((p14 & 32) != 0) {
            p7 = 0;
        }
        if ((p14 & 64) != 0) {
            p8 = 0;
        }
        if ((p14 & 128) != 0) {
            p9 = 0;
        }
        if ((p14 & 256) != 0) {
            p10 = 0;
        }
        if ((p14 & 512) != 0) {
            p11 = 0;
        }
        if ((p14 & 1024) != 0) {
            p12 = 0;
        }
        if ((p14 & 2048) != 0) {
            p13 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.base.model.account.SmsLoginResponse copy$default(com.yunke.base.model.account.SmsLoginResponse p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, boolean p9, String p10, java.util.List p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.token;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.sessionId;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.userId;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.phone;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.companyCode;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.companyName;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.userStatus;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.needSelectCompany;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.ticket;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.companies;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.token;
    }

    public final String component10()
    {
        return this.ticket;
    }

    public final java.util.List component11()
    {
        return this.companies;
    }

    public final String component12()
    {
        return this.message;
    }

    public final String component2()
    {
        return this.sessionId;
    }

    public final String component3()
    {
        return this.userId;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.phone;
    }

    public final String component6()
    {
        return this.companyCode;
    }

    public final String component7()
    {
        return this.companyName;
    }

    public final Integer component8()
    {
        return this.userStatus;
    }

    public final boolean component9()
    {
        return this.needSelectCompany;
    }

    public final com.yunke.base.model.account.SmsLoginResponse copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, boolean p9, String p10, java.util.List p11, String p12)
    {
        return new com.yunke.base.model.account.SmsLoginResponse(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.SmsLoginResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.base.model.account.SmsLoginResponse) p5).token)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sessionId, ((com.yunke.base.model.account.SmsLoginResponse) p5).sessionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.base.model.account.SmsLoginResponse) p5).userId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.base.model.account.SmsLoginResponse) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.base.model.account.SmsLoginResponse) p5).phone)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.base.model.account.SmsLoginResponse) p5).companyCode)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.base.model.account.SmsLoginResponse) p5).companyName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userStatus, ((com.yunke.base.model.account.SmsLoginResponse) p5).userStatus)) {
                                                if (this.needSelectCompany == ((com.yunke.base.model.account.SmsLoginResponse) p5).needSelectCompany) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.ticket, ((com.yunke.base.model.account.SmsLoginResponse) p5).ticket)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companies, ((com.yunke.base.model.account.SmsLoginResponse) p5).companies)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.base.model.account.SmsLoginResponse) p5).message)) {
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

    public final java.util.List getCompanies()
    {
        return this.companies;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getNeedSelectCompany()
    {
        return this.needSelectCompany;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getSessionId()
    {
        return this.sessionId;
    }

    public final String getTicket()
    {
        return this.ticket;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final Integer getUserStatus()
    {
        return this.userStatus;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.token;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_17 = (v0_9 * 31);
        int v2_18 = this.sessionId;
        if (v2_18 != 0) {
            v2_0 = v2_18.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_17 + v2_0) * 31);
        int v2_1 = this.userId;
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
        int v2_5 = this.phone;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.companyCode;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.companyName;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.userStatus;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_16;
        int v0_18 = ((((v0_13 + v2_12) * 31) + Boolean.hashCode(this.needSelectCompany)) * 31);
        int v2_15 = this.ticket;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_17 = this.companies;
        if (v2_17 != 0) {
            v2_19 = v2_17.hashCode();
        } else {
            v2_19 = 0;
        }
        int v0_22 = ((v0_20 + v2_19) * 31);
        String v3_1 = this.message;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_22 + v1);
    }

    public String toString()
    {
        String v0_0 = this.token;
        String v1 = this.sessionId;
        String v2 = this.userId;
        String v3 = this.name;
        String v4 = this.phone;
        String v5 = this.companyCode;
        String v6 = this.companyName;
        Integer v7 = this.userStatus;
        boolean v8 = this.needSelectCompany;
        String v9 = this.ticket;
        java.util.List v10 = this.companies;
        String v13_1 = this.message;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("SmsLoginResponse(token=");
        v11_1.append(v0_0);
        v11_1.append(", sessionId=");
        v11_1.append(v1);
        v11_1.append(", userId=");
        v11_1.append(v2);
        v11_1.append(", name=");
        v11_1.append(v3);
        v11_1.append(", phone=");
        v11_1.append(v4);
        v11_1.append(", companyCode=");
        v11_1.append(v5);
        v11_1.append(", companyName=");
        v11_1.append(v6);
        v11_1.append(", userStatus=");
        v11_1.append(v7);
        v11_1.append(", needSelectCompany=");
        v11_1.append(v8);
        v11_1.append(", ticket=");
        v11_1.append(v9);
        v11_1.append(", companies=");
        v11_1.append(v10);
        v11_1.append(", message=");
        v11_1.append(v13_1);
        v11_1.append(")");
        return v11_1.toString();
    }
}
