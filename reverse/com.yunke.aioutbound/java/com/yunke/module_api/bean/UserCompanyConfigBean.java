package com.yunke.module_api.bean;
public final class UserCompanyConfigBean implements java.io.Serializable {
    private final String callbackUrl;
    private final int duration;

    public UserCompanyConfigBean(int p1, String p2)
    {
        p2.getClass();
        this.duration = p1;
        this.callbackUrl = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.UserCompanyConfigBean copy$default(com.yunke.module_api.bean.UserCompanyConfigBean p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.duration;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.callbackUrl;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.duration;
    }

    public final String component2()
    {
        return this.callbackUrl;
    }

    public final com.yunke.module_api.bean.UserCompanyConfigBean copy(int p1, String p2)
    {
        p2.getClass();
        this = new com.yunke.module_api.bean.UserCompanyConfigBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.UserCompanyConfigBean)) {
                if (this.duration == ((com.yunke.module_api.bean.UserCompanyConfigBean) p5).duration) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callbackUrl, ((com.yunke.module_api.bean.UserCompanyConfigBean) p5).callbackUrl)) {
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

    public final String getCallbackUrl()
    {
        return this.callbackUrl;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public int hashCode()
    {
        return (this.callbackUrl.hashCode() + (Integer.hashCode(this.duration) * 31));
    }

    public String toString()
    {
        String v0_0 = this.duration;
        String v3_1 = this.callbackUrl;
        StringBuilder v1_1 = new StringBuilder("UserCompanyConfigBean(duration=");
        v1_1.append(v0_0);
        v1_1.append(", callbackUrl=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
