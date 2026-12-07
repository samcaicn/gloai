package com.yunke.base.model.account;
public final class LoginStatusResponse {
    private final String companyCode;
    private final String companyName;
    private final String name;
    private final String phone;
    private final String userId;
    private final Integer userStatus;

    public LoginStatusResponse()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public LoginStatusResponse(String p1, String p2, String p3, String p4, String p5, Integer p6)
    {
        this.userId = p1;
        this.name = p2;
        this.phone = p3;
        this.companyCode = p4;
        this.companyName = p5;
        this.userStatus = p6;
        return;
    }

    public synthetic LoginStatusResponse(String p2, String p3, String p4, String p5, String p6, Integer p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.base.model.account.LoginStatusResponse copy$default(com.yunke.base.model.account.LoginStatusResponse p0, String p1, String p2, String p3, String p4, String p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.phone;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.companyCode;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.companyName;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.userStatus;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.phone;
    }

    public final String component4()
    {
        return this.companyCode;
    }

    public final String component5()
    {
        return this.companyName;
    }

    public final Integer component6()
    {
        return this.userStatus;
    }

    public final com.yunke.base.model.account.LoginStatusResponse copy(String p1, String p2, String p3, String p4, String p5, Integer p6)
    {
        return new com.yunke.base.model.account.LoginStatusResponse(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.LoginStatusResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.base.model.account.LoginStatusResponse) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.base.model.account.LoginStatusResponse) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.base.model.account.LoginStatusResponse) p5).phone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.base.model.account.LoginStatusResponse) p5).companyCode)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.base.model.account.LoginStatusResponse) p5).companyName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userStatus, ((com.yunke.base.model.account.LoginStatusResponse) p5).userStatus)) {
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

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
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
        int v0_10;
        int v0_0 = this.userId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.name;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.phone;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.companyCode;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.companyName;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v3_1 = this.userStatus;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v0_0 = this.userId;
        String v1 = this.name;
        String v2 = this.phone;
        String v3 = this.companyCode;
        String v4 = this.companyName;
        String v7_3 = this.userStatus;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("LoginStatusResponse(userId=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", phone=");
        v5_1.append(v2);
        v5_1.append(", companyCode=");
        v5_1.append(v3);
        v5_1.append(", companyName=");
        v5_1.append(v4);
        v5_1.append(", userStatus=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
