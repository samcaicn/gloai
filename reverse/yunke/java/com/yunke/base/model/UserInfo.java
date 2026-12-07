package com.yunke.base.model;
public final class UserInfo {
    private final String company;
    private final String companyName;
    private final long expires;
    private final String headUrl;
    private final String loginSource;
    private final String phone;
    private final String token;
    private final String userId;
    private final String userName;

    public UserInfo(String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        this.token = p2;
        this.userId = p3;
        this.headUrl = p4;
        this.phone = p5;
        this.company = p6;
        this.companyName = p7;
        this.userName = p8;
        this.expires = p9;
        this.loginSource = p11;
        return;
    }

    public synthetic UserInfo(String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p4 = 0;
        }
        if ((p12 & 8) != 0) {
            p5 = 0;
        }
        if ((p12 & 16) != 0) {
            p6 = 0;
        }
        if ((p12 & 32) != 0) {
            p7 = 0;
        }
        if ((p12 & 64) != 0) {
            p8 = 0;
        }
        if ((p12 & 256) != 0) {
            p11 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p11);
        return;
    }

    public static synthetic com.yunke.base.model.UserInfo copy$default(com.yunke.base.model.UserInfo p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.token;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.headUrl;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.phone;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.company;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.companyName;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.userName;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.expires;
        }
        if ((p11 & 256) != 0) {
            p10 = p0.loginSource;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p10);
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
        return this.headUrl;
    }

    public final String component4()
    {
        return this.phone;
    }

    public final String component5()
    {
        return this.company;
    }

    public final String component6()
    {
        return this.companyName;
    }

    public final String component7()
    {
        return this.userName;
    }

    public final long component8()
    {
        return this.expires;
    }

    public final String component9()
    {
        return this.loginSource;
    }

    public final com.yunke.base.model.UserInfo copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, long p19, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "userId");
        return new com.yunke.base.model.UserInfo(p12, p13, p14, p15, p16, p17, p18, p19, p21);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.base.model.UserInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.base.model.UserInfo) p8).token)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.base.model.UserInfo) p8).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.base.model.UserInfo) p8).headUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.base.model.UserInfo) p8).phone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.base.model.UserInfo) p8).company)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.base.model.UserInfo) p8).companyName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.base.model.UserInfo) p8).userName)) {
                                            if (this.expires == ((com.yunke.base.model.UserInfo) p8).expires) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.loginSource, ((com.yunke.base.model.UserInfo) p8).loginSource)) {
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

    public final long getExpires()
    {
        return this.expires;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getLoginSource()
    {
        return this.loginSource;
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

    public final String getUserName()
    {
        return this.userName;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_17 = (((this.token.hashCode() * 31) + this.userId.hashCode()) * 31);
        int v1_12 = this.headUrl;
        int v2 = 0;
        if (v1_12 != 0) {
            v1_0 = v1_12.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_17 + v1_0) * 31);
        int v1_1 = this.phone;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.company;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.companyName;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_9;
        int v0_10 = ((v0_8 + v1_6) * 31);
        int v1_7 = this.userName;
        if (v1_7 != 0) {
            v1_9 = v1_7.hashCode();
        } else {
            v1_9 = 0;
        }
        int v0_14 = ((((v0_10 + v1_9) * 31) + Long.hashCode(this.expires)) * 31);
        String v5_1 = this.loginSource;
        if (v5_1 != null) {
            v2 = v5_1.hashCode();
        }
        return (v0_14 + v2);
    }

    public final boolean isExpires()
    {
        if (System.currentTimeMillis() <= this.expires) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.token;
        String v1 = this.userId;
        String v2 = this.headUrl;
        String v3 = this.phone;
        String v4 = this.company;
        String v5 = this.companyName;
        String v6 = this.userName;
        long v7 = this.expires;
        String v11_3 = this.loginSource;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("UserInfo(token=");
        v9_0.append(v0_0);
        v9_0.append(", userId=");
        v9_0.append(v1);
        v9_0.append(", headUrl=");
        v9_0.append(v2);
        v9_0.append(", phone=");
        v9_0.append(v3);
        v9_0.append(", company=");
        v9_0.append(v4);
        v9_0.append(", companyName=");
        v9_0.append(v5);
        v9_0.append(", userName=");
        v9_0.append(v6);
        v9_0.append(", expires=");
        v9_0.append(v7);
        v9_0.append(", loginSource=");
        v9_0.append(v11_3);
        v9_0.append(")");
        return v9_0.toString();
    }
}
