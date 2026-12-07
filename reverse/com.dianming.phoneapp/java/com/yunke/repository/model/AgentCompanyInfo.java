package com.yunke.repository.model;
public final class AgentCompanyInfo implements java.io.Serializable {
    private String company_code;
    private String id;
    private String name;

    public AgentCompanyInfo()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AgentCompanyInfo(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.id = p2;
        this.company_code = p3;
        this.name = p4;
        return;
    }

    public synthetic AgentCompanyInfo(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.AgentCompanyInfo copy$default(com.yunke.repository.model.AgentCompanyInfo p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.company_code;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.name;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final String component3()
    {
        return this.name;
    }

    public final com.yunke.repository.model.AgentCompanyInfo copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        return new com.yunke.repository.model.AgentCompanyInfo(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AgentCompanyInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AgentCompanyInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.AgentCompanyInfo) p5).company_code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.AgentCompanyInfo) p5).name)) {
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
            return 1;
        }
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((((this.id.hashCode() * 31) + this.company_code.hashCode()) * 31) + this.name.hashCode());
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.company_code;
        String v2 = this.name;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AgentCompanyInfo(id=");
        v3_1.append(v0_0);
        v3_1.append(", company_code=");
        v3_1.append(v1);
        v3_1.append(", name=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
