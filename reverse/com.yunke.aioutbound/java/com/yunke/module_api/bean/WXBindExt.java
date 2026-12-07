package com.yunke.module_api.bean;
public final class WXBindExt implements java.io.Serializable {
    private final String city;
    private final String country;
    private final String headimgurl;
    private final String nickname;
    private final String openId;
    private final String province;
    private final String sex;
    private final String unionId;

    public WXBindExt(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.openId = p1;
        this.unionId = p2;
        this.nickname = p3;
        this.headimgurl = p4;
        this.sex = p5;
        this.city = p6;
        this.province = p7;
        this.country = p8;
        return;
    }

    public static synthetic com.yunke.module_api.bean.WXBindExt copy$default(com.yunke.module_api.bean.WXBindExt p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.openId;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.unionId;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.nickname;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.headimgurl;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.sex;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.city;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.province;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.country;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.openId;
    }

    public final String component2()
    {
        return this.unionId;
    }

    public final String component3()
    {
        return this.nickname;
    }

    public final String component4()
    {
        return this.headimgurl;
    }

    public final String component5()
    {
        return this.sex;
    }

    public final String component6()
    {
        return this.city;
    }

    public final String component7()
    {
        return this.province;
    }

    public final String component8()
    {
        return this.country;
    }

    public final com.yunke.module_api.bean.WXBindExt copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        return new com.yunke.module_api.bean.WXBindExt(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.WXBindExt)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.openId, ((com.yunke.module_api.bean.WXBindExt) p5).openId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.unionId, ((com.yunke.module_api.bean.WXBindExt) p5).unionId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.module_api.bean.WXBindExt) p5).nickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.headimgurl, ((com.yunke.module_api.bean.WXBindExt) p5).headimgurl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sex, ((com.yunke.module_api.bean.WXBindExt) p5).sex)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.city, ((com.yunke.module_api.bean.WXBindExt) p5).city)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.province, ((com.yunke.module_api.bean.WXBindExt) p5).province)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.country, ((com.yunke.module_api.bean.WXBindExt) p5).country)) {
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
            return 1;
        }
    }

    public final String getCity()
    {
        return this.city;
    }

    public final String getCountry()
    {
        return this.country;
    }

    public final String getHeadimgurl()
    {
        return this.headimgurl;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getOpenId()
    {
        return this.openId;
    }

    public final String getProvince()
    {
        return this.province;
    }

    public final String getSex()
    {
        return this.sex;
    }

    public final String getUnionId()
    {
        return this.unionId;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.openId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_15 = (v0_9 * 31);
        int v2_11 = this.unionId;
        if (v2_11 != 0) {
            v2_0 = v2_11.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_15 + v2_0) * 31);
        int v2_1 = this.nickname;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.headimgurl;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.sex;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.city;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.province;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v0_13 = ((v0_11 + v2_10) * 31);
        String v3_1 = this.country;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_13 + v1);
    }

    public String toString()
    {
        String v2_1 = this.nickname;
        String v3 = this.headimgurl;
        String v4 = this.sex;
        String v5 = this.city;
        String v6 = this.province;
        String v10_2 = this.country;
        StringBuilder v0_1 = qq0.m("WXBindExt(openId=", this.openId, ", unionId=", this.unionId, ", nickname=");
        qq0.x(v0_1, v2_1, ", headimgurl=", v3, ", sex=");
        qq0.x(v0_1, v4, ", city=", v5, ", province=");
        return s12.l(v0_1, v6, ", country=", v10_2, ")");
    }
}
