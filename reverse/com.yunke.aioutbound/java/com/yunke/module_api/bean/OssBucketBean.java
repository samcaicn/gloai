package com.yunke.module_api.bean;
public final class OssBucketBean implements java.io.Serializable {
    private final String ossEndPoint;
    private final String phoneCall;

    public OssBucketBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.ossEndPoint = p1;
        this.phoneCall = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.OssBucketBean copy$default(com.yunke.module_api.bean.OssBucketBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.ossEndPoint;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.phoneCall;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.ossEndPoint;
    }

    public final String component2()
    {
        return this.phoneCall;
    }

    public final com.yunke.module_api.bean.OssBucketBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.OssBucketBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OssBucketBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ossEndPoint, ((com.yunke.module_api.bean.OssBucketBean) p5).ossEndPoint)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneCall, ((com.yunke.module_api.bean.OssBucketBean) p5).phoneCall)) {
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

    public final String getOssEndPoint()
    {
        return this.ossEndPoint;
    }

    public final String getPhoneCall()
    {
        return this.phoneCall;
    }

    public int hashCode()
    {
        return (this.phoneCall.hashCode() + (this.ossEndPoint.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("OssBucketBean(ossEndPoint=", this.ossEndPoint, ", phoneCall=", this.phoneCall, ")");
    }
}
