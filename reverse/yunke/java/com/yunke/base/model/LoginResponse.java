package com.yunke.base.model;
public final class LoginResponse {
    private final String company;
    private final String token;
    private final String userId;

    public LoginResponse(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        this.token = p2;
        this.userId = p3;
        this.company = p4;
        return;
    }

    public static synthetic com.yunke.base.model.LoginResponse copy$default(com.yunke.base.model.LoginResponse p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.token;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.company;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.token;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.company;
    }

    public final com.yunke.base.model.LoginResponse copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        com.yunke.base.model.LoginResponse v0_2 = new com.yunke.base.model.LoginResponse;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.LoginResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.base.model.LoginResponse) p5).token)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.base.model.LoginResponse) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.base.model.LoginResponse) p5).company)) {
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

    public final String getCompany()
    {
        return this.company;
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
        int v2_1;
        int v0_5 = (((this.token.hashCode() * 31) + this.userId.hashCode()) * 31);
        int v2_2 = this.company;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.token;
        String v1 = this.userId;
        String v4_3 = this.company;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("LoginResponse(token=");
        v2_1.append(v0_0);
        v2_1.append(", userId=");
        v2_1.append(v1);
        v2_1.append(", company=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
