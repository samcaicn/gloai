package com.yunke.home.model.vo;
public final class GetEnterpriseListBody {
    private String company_code;
    private String user_id;

    public GetEnterpriseListBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GetEnterpriseListBody(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "user_id");
        this.company_code = p2;
        this.user_id = p3;
        return;
    }

    public synthetic GetEnterpriseListBody(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.vo.GetEnterpriseListBody copy$default(com.yunke.home.model.vo.GetEnterpriseListBody p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.company_code;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.user_id;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final String component2()
    {
        return this.user_id;
    }

    public final com.yunke.home.model.vo.GetEnterpriseListBody copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "user_id");
        com.yunke.home.model.vo.GetEnterpriseListBody v0_2 = new com.yunke.home.model.vo.GetEnterpriseListBody;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetEnterpriseListBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.home.model.vo.GetEnterpriseListBody) p5).company_code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.home.model.vo.GetEnterpriseListBody) p5).user_id)) {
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
            return 1;
        }
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        return ((this.company_code.hashCode() * 31) + this.user_id.hashCode());
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
        return;
    }

    public final void setUser_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.user_id = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        String v3_1 = this.user_id;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetEnterpriseListBody(company_code=");
        v1_1.append(v0_0);
        v1_1.append(", user_id=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
