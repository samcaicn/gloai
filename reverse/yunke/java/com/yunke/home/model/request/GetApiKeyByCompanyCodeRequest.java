package com.yunke.home.model.request;
public final class GetApiKeyByCompanyCodeRequest {
    private final String captcha;
    private final String company_code;
    private final int source;
    private final String user_id;

    public GetApiKeyByCompanyCodeRequest(String p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "captcha");
        this.company_code = p2;
        this.source = p3;
        this.captcha = p4;
        this.user_id = p5;
        return;
    }

    public synthetic GetApiKeyByCompanyCodeRequest(String p1, int p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 3;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest copy$default(com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest p0, String p1, int p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.company_code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.source;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.captcha;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.user_id;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final int component2()
    {
        return this.source;
    }

    public final String component3()
    {
        return this.captcha;
    }

    public final String component4()
    {
        return this.user_id;
    }

    public final com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest copy(String p1, int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "captcha");
        com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest v0_2 = new com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest) p5).company_code)) {
                    if (this.source == ((com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest) p5).source) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.captcha, ((com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest) p5).captcha)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.home.model.request.GetApiKeyByCompanyCodeRequest) p5).user_id)) {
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

    public final String getCaptcha()
    {
        return this.captcha;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final int getSource()
    {
        return this.source;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = (((((this.company_code.hashCode() * 31) + Integer.hashCode(this.source)) * 31) + this.captcha.hashCode()) * 31);
        int v2_1 = this.user_id;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_2 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        int v1 = this.source;
        String v2 = this.captcha;
        String v5_3 = this.user_id;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetApiKeyByCompanyCodeRequest(company_code=");
        v3_1.append(v0_0);
        v3_1.append(", source=");
        v3_1.append(v1);
        v3_1.append(", captcha=");
        v3_1.append(v2);
        v3_1.append(", user_id=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
