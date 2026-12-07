package com.yunke.module_api.bean;
public final class AiocAuthBean implements java.io.Serializable {
    private final String expireTime;
    private final Boolean expired;
    private final String version;

    public AiocAuthBean(String p1, Boolean p2, String p3)
    {
        this.version = p1;
        this.expired = p2;
        this.expireTime = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AiocAuthBean copy$default(com.yunke.module_api.bean.AiocAuthBean p0, String p1, Boolean p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.version;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.expired;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.expireTime;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.version;
    }

    public final Boolean component2()
    {
        return this.expired;
    }

    public final String component3()
    {
        return this.expireTime;
    }

    public final com.yunke.module_api.bean.AiocAuthBean copy(String p1, Boolean p2, String p3)
    {
        this = new com.yunke.module_api.bean.AiocAuthBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.AiocAuthBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.module_api.bean.AiocAuthBean) p5).version)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expired, ((com.yunke.module_api.bean.AiocAuthBean) p5).expired)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.module_api.bean.AiocAuthBean) p5).expireTime)) {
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

    public final String getExpireTime()
    {
        return this.expireTime;
    }

    public final Boolean getExpired()
    {
        return this.expired;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.version;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.expired;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.expireTime;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.version;
        Boolean v1 = this.expired;
        String v4_2 = this.expireTime;
        StringBuilder v2_1 = new StringBuilder("AiocAuthBean(version=");
        v2_1.append(v0_0);
        v2_1.append(", expired=");
        v2_1.append(v1);
        v2_1.append(", expireTime=");
        return ee.k(v2_1, v4_2, ")");
    }
}
