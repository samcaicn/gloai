package com.yunke.base.model.account;
public final class SelectCompanyRequest {
    private final String companyCode;
    private final String ticket;

    public SelectCompanyRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ticket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "companyCode");
        this.ticket = p2;
        this.companyCode = p3;
        return;
    }

    public static synthetic com.yunke.base.model.account.SelectCompanyRequest copy$default(com.yunke.base.model.account.SelectCompanyRequest p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.ticket;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.companyCode;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.ticket;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final com.yunke.base.model.account.SelectCompanyRequest copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "ticket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "companyCode");
        com.yunke.base.model.account.SelectCompanyRequest v0_2 = new com.yunke.base.model.account.SelectCompanyRequest;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.SelectCompanyRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ticket, ((com.yunke.base.model.account.SelectCompanyRequest) p5).ticket)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.base.model.account.SelectCompanyRequest) p5).companyCode)) {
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

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getTicket()
    {
        return this.ticket;
    }

    public int hashCode()
    {
        return ((this.ticket.hashCode() * 31) + this.companyCode.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.ticket;
        String v3_1 = this.companyCode;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("SelectCompanyRequest(ticket=");
        v1_1.append(v0_0);
        v1_1.append(", companyCode=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
