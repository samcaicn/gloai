package com.yunke.base.model.account;
public final class CompanyOption {
    private final Boolean canLogin;
    private final String companyCode;
    private final String companyName;
    private final String statusMessage;
    private final String userId;

    public CompanyOption()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public CompanyOption(String p1, String p2, String p3, Boolean p4, String p5)
    {
        this.userId = p1;
        this.companyCode = p2;
        this.companyName = p3;
        this.canLogin = p4;
        this.statusMessage = p5;
        return;
    }

    public synthetic CompanyOption(String p2, String p3, String p4, Boolean p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.base.model.account.CompanyOption copy$default(com.yunke.base.model.account.CompanyOption p0, String p1, String p2, String p3, Boolean p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.companyCode;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.companyName;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.canLogin;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.statusMessage;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.companyName;
    }

    public final Boolean component4()
    {
        return this.canLogin;
    }

    public final String component5()
    {
        return this.statusMessage;
    }

    public final com.yunke.base.model.account.CompanyOption copy(String p1, String p2, String p3, Boolean p4, String p5)
    {
        return new com.yunke.base.model.account.CompanyOption(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.CompanyOption)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.base.model.account.CompanyOption) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.base.model.account.CompanyOption) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.base.model.account.CompanyOption) p5).companyName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.canLogin, ((com.yunke.base.model.account.CompanyOption) p5).canLogin)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusMessage, ((com.yunke.base.model.account.CompanyOption) p5).statusMessage)) {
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

    public final Boolean getCanLogin()
    {
        return this.canLogin;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getStatusMessage()
    {
        return this.statusMessage;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.userId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.companyCode;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.companyName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.canLogin;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.statusMessage;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.userId;
        String v1 = this.companyCode;
        String v2 = this.companyName;
        Boolean v3 = this.canLogin;
        String v6_3 = this.statusMessage;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("CompanyOption(userId=");
        v4_1.append(v0_0);
        v4_1.append(", companyCode=");
        v4_1.append(v1);
        v4_1.append(", companyName=");
        v4_1.append(v2);
        v4_1.append(", canLogin=");
        v4_1.append(v3);
        v4_1.append(", statusMessage=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
