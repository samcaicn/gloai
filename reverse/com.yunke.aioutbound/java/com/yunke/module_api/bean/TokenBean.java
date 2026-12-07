package com.yunke.module_api.bean;
public final class TokenBean implements java.io.Serializable {
    private final String appKey;
    private final Long expireTime;
    private final String token;

    public TokenBean(String p1, Long p2, String p3)
    {
        this.appKey = p1;
        this.expireTime = p2;
        this.token = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TokenBean copy$default(com.yunke.module_api.bean.TokenBean p0, String p1, Long p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.appKey;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.expireTime;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.token;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.appKey;
    }

    public final Long component2()
    {
        return this.expireTime;
    }

    public final String component3()
    {
        return this.token;
    }

    public final com.yunke.module_api.bean.TokenBean copy(String p1, Long p2, String p3)
    {
        this = new com.yunke.module_api.bean.TokenBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TokenBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.appKey, ((com.yunke.module_api.bean.TokenBean) p5).appKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.module_api.bean.TokenBean) p5).expireTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.TokenBean) p5).token)) {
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

    public final String getAppKey()
    {
        return this.appKey;
    }

    public final Long getExpireTime()
    {
        return this.expireTime;
    }

    public final String getToken()
    {
        return this.token;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.appKey;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.expireTime;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.token;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.appKey;
        Long v1 = this.expireTime;
        String v4_2 = this.token;
        StringBuilder v2_1 = new StringBuilder("TokenBean(appKey=");
        v2_1.append(v0_0);
        v2_1.append(", expireTime=");
        v2_1.append(v1);
        v2_1.append(", token=");
        return ee.k(v2_1, v4_2, ")");
    }
}
