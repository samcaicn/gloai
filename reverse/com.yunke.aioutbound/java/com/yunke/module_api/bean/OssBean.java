package com.yunke.module_api.bean;
public final class OssBean implements java.io.Serializable {
    private final String accessKeyId;
    private final String accessKeySecret;
    private final String expiration;
    private final String token;

    public OssBean(String p1, String p2, String p3, String p4)
    {
        ax3.A(p1, p2, p3, p4);
        this.accessKeyId = p1;
        this.accessKeySecret = p2;
        this.expiration = p3;
        this.token = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.OssBean copy$default(com.yunke.module_api.bean.OssBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.accessKeyId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.accessKeySecret;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.expiration;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.token;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.accessKeyId;
    }

    public final String component2()
    {
        return this.accessKeySecret;
    }

    public final String component3()
    {
        return this.expiration;
    }

    public final String component4()
    {
        return this.token;
    }

    public final com.yunke.module_api.bean.OssBean copy(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        this = new com.yunke.module_api.bean.OssBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OssBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.accessKeyId, ((com.yunke.module_api.bean.OssBean) p5).accessKeyId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.accessKeySecret, ((com.yunke.module_api.bean.OssBean) p5).accessKeySecret)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.expiration, ((com.yunke.module_api.bean.OssBean) p5).expiration)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.module_api.bean.OssBean) p5).token)) {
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

    public final String getAccessKeyId()
    {
        return this.accessKeyId;
    }

    public final String getAccessKeySecret()
    {
        return this.accessKeySecret;
    }

    public final String getExpiration()
    {
        return this.expiration;
    }

    public final String getToken()
    {
        return this.token;
    }

    public int hashCode()
    {
        return (this.token.hashCode() + ax3.b(ax3.b((this.accessKeyId.hashCode() * 31), 31, this.accessKeySecret), 31, this.expiration));
    }

    public String toString()
    {
        return s12.l(qq0.m("OssBean(accessKeyId=", this.accessKeyId, ", accessKeySecret=", this.accessKeySecret, ", expiration="), this.expiration, ", token=", this.token, ")");
    }
}
