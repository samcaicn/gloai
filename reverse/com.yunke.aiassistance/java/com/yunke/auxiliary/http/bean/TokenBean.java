package com.yunke.auxiliary.http.bean;
public final class TokenBean implements java.io.Serializable {
    private final Long expireTime;
    private final String token;

    public TokenBean(Long p1, String p2)
    {
        this.expireTime = p1;
        this.token = p2;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.TokenBean copy$default(com.yunke.auxiliary.http.bean.TokenBean p0, Long p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.expireTime;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.token;
        }
        return p0.copy(p1, p2);
    }

    public final Long component1()
    {
        return this.expireTime;
    }

    public final String component2()
    {
        return this.token;
    }

    public final com.yunke.auxiliary.http.bean.TokenBean copy(Long p2, String p3)
    {
        return new com.yunke.auxiliary.http.bean.TokenBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.TokenBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.auxiliary.http.bean.TokenBean) p5).expireTime)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.auxiliary.http.bean.TokenBean) p5).token)) {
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
        int v0_2;
        int v0_0 = this.expireTime;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.token;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return new StringBuilder("TokenBean(expireTime=").append(this.expireTime).append(", token=").append(this.token).append(")").toString();
    }
}
