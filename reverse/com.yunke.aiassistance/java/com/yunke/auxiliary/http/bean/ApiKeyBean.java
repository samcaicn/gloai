package com.yunke.auxiliary.http.bean;
public final class ApiKeyBean implements java.io.Serializable {
    private final String expires_at;
    private final String key;

    public ApiKeyBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ApiKeyBean(String p1, String p2)
    {
        this.key = p1;
        this.expires_at = p2;
        return;
    }

    public synthetic ApiKeyBean(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.ApiKeyBean copy$default(com.yunke.auxiliary.http.bean.ApiKeyBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.expires_at;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.expires_at;
    }

    public final com.yunke.auxiliary.http.bean.ApiKeyBean copy(String p2, String p3)
    {
        return new com.yunke.auxiliary.http.bean.ApiKeyBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.ApiKeyBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.auxiliary.http.bean.ApiKeyBean) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expires_at, ((com.yunke.auxiliary.http.bean.ApiKeyBean) p5).expires_at)) {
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

    public final String getExpires_at()
    {
        return this.expires_at;
    }

    public final String getKey()
    {
        return this.key;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.key;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2 = this.expires_at;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return new StringBuilder("ApiKeyBean(key=").append(this.key).append(", expires_at=").append(this.expires_at).append(")").toString();
    }
}
