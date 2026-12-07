package com.yunke.home.model.response;
public final class CompanyConfig {
    private final int authUserNumber;
    private final String companyCode;
    private final Integer digitalHumanNum;
    private final int tiktokPhoneNumber;

    public CompanyConfig(String p1, int p2, int p3, Integer p4)
    {
        this.companyCode = p1;
        this.tiktokPhoneNumber = p2;
        this.authUserNumber = p3;
        this.digitalHumanNum = p4;
        return;
    }

    public synthetic CompanyConfig(String p1, int p2, int p3, Integer p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Integer.valueOf(0);
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.response.CompanyConfig copy$default(com.yunke.home.model.response.CompanyConfig p0, String p1, int p2, int p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.companyCode;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.tiktokPhoneNumber;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.authUserNumber;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.digitalHumanNum;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.companyCode;
    }

    public final int component2()
    {
        return this.tiktokPhoneNumber;
    }

    public final int component3()
    {
        return this.authUserNumber;
    }

    public final Integer component4()
    {
        return this.digitalHumanNum;
    }

    public final com.yunke.home.model.response.CompanyConfig copy(String p1, int p2, int p3, Integer p4)
    {
        this = new com.yunke.home.model.response.CompanyConfig;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.CompanyConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.home.model.response.CompanyConfig) p5).companyCode)) {
                    if (this.tiktokPhoneNumber == ((com.yunke.home.model.response.CompanyConfig) p5).tiktokPhoneNumber) {
                        if (this.authUserNumber == ((com.yunke.home.model.response.CompanyConfig) p5).authUserNumber) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.digitalHumanNum, ((com.yunke.home.model.response.CompanyConfig) p5).digitalHumanNum)) {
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
            return 1;
        }
    }

    public final int getAuthUserNumber()
    {
        return this.authUserNumber;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Integer getDigitalHumanNum()
    {
        return this.digitalHumanNum;
    }

    public final int getTiktokPhoneNumber()
    {
        return this.tiktokPhoneNumber;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.companyCode;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v0_4 = (((((v0_6 * 31) + Integer.hashCode(this.tiktokPhoneNumber)) * 31) + Integer.hashCode(this.authUserNumber)) * 31);
        Integer v3_1 = this.digitalHumanNum;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final boolean isDigitalHumanOpen()
    {
        int v0_1 = this.digitalHumanNum;
        if ((v0_1 == 0) || (v0_1.intValue() <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.companyCode;
        int v1 = this.tiktokPhoneNumber;
        int v2 = this.authUserNumber;
        String v5_3 = this.digitalHumanNum;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("CompanyConfig(companyCode=");
        v3_1.append(v0_0);
        v3_1.append(", tiktokPhoneNumber=");
        v3_1.append(v1);
        v3_1.append(", authUserNumber=");
        v3_1.append(v2);
        v3_1.append(", digitalHumanNum=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
