package com.yunke.lib_http.bean;
public final class HttpRequestBean implements java.io.Serializable {
    private final String data;
    private final boolean success;

    public HttpRequestBean(boolean p1, String p2)
    {
        p2.getClass();
        this.success = p1;
        this.data = p2;
        return;
    }

    public static synthetic com.yunke.lib_http.bean.HttpRequestBean copy$default(com.yunke.lib_http.bean.HttpRequestBean p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.success;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.data;
        }
        return p0.copy(p1, p2);
    }

    public final boolean component1()
    {
        return this.success;
    }

    public final String component2()
    {
        return this.data;
    }

    public final com.yunke.lib_http.bean.HttpRequestBean copy(boolean p1, String p2)
    {
        p2.getClass();
        this = new com.yunke.lib_http.bean.HttpRequestBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.bean.HttpRequestBean)) {
                if (this.success == ((com.yunke.lib_http.bean.HttpRequestBean) p5).success) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.lib_http.bean.HttpRequestBean) p5).data)) {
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

    public final String getData()
    {
        return this.data;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        return (this.data.hashCode() + (Boolean.hashCode(this.success) * 31));
    }

    public String toString()
    {
        String v0_0 = this.success;
        String v3_1 = this.data;
        StringBuilder v1_1 = new StringBuilder("HttpRequestBean(success=");
        v1_1.append(v0_0);
        v1_1.append(", data=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
