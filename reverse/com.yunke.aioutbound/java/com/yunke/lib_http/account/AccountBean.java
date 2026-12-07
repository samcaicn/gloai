package com.yunke.lib_http.account;
public final class AccountBean implements java.io.Serializable {
    private String company;
    private String companyName;
    private String headUrl;
    private String name;
    private final String phone;
    private final String token;
    private final String userId;

    public AccountBean(String p1, String p2, String p3, String p4)
    {
        ax3.A(p1, p2, p3, p4);
        this.userId = p1;
        this.token = p2;
        this.company = p3;
        this.phone = p4;
        this.name = "";
        this.companyName = "";
        this.headUrl = "";
        return;
    }

    public static synthetic com.yunke.lib_http.account.AccountBean copy$default(com.yunke.lib_http.account.AccountBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.token;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.company;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.phone;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.token;
    }

    public final String component3()
    {
        return this.company;
    }

    public final String component4()
    {
        return this.phone;
    }

    public final com.yunke.lib_http.account.AccountBean copy(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        this = new com.yunke.lib_http.account.AccountBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.account.AccountBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.lib_http.account.AccountBean) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.lib_http.account.AccountBean) p5).token)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.lib_http.account.AccountBean) p5).company)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.lib_http.account.AccountBean) p5).phone)) {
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

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return (this.phone.hashCode() + ax3.b(ax3.b((this.userId.hashCode() * 31), 31, this.token), 31, this.company));
    }

    public final void setCompany(String p1)
    {
        p1.getClass();
        this.company = p1;
        return;
    }

    public final void setCompanyName(String p1)
    {
        p1.getClass();
        this.companyName = p1;
        return;
    }

    public final void setHeadUrl(String p1)
    {
        p1.getClass();
        this.headUrl = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public String toString()
    {
        return s12.l(qq0.m("AccountBean(userId=", this.userId, ", token=", this.token, ", company="), this.company, ", phone=", this.phone, ")");
    }
}
