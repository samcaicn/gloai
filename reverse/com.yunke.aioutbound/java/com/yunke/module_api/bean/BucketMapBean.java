package com.yunke.module_api.bean;
public final class BucketMapBean implements java.io.Serializable {
    private final String phoneCallPrefix;

    public BucketMapBean(String p1)
    {
        this.phoneCallPrefix = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BucketMapBean copy$default(com.yunke.module_api.bean.BucketMapBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.phoneCallPrefix;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.phoneCallPrefix;
    }

    public final com.yunke.module_api.bean.BucketMapBean copy(String p1)
    {
        this = new com.yunke.module_api.bean.BucketMapBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.BucketMapBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneCallPrefix, ((com.yunke.module_api.bean.BucketMapBean) p4).phoneCallPrefix)) {
                    return 1;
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

    public final String getPhoneCallPrefix()
    {
        return this.phoneCallPrefix;
    }

    public int hashCode()
    {
        int v0_1 = this.phoneCallPrefix;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return ee.i("BucketMapBean(phoneCallPrefix=", this.phoneCallPrefix, ")");
    }
}
