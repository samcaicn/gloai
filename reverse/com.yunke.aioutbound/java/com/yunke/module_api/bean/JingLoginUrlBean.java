package com.yunke.module_api.bean;
public final class JingLoginUrlBean implements java.io.Serializable {
    private String type;
    private String url;

    public JingLoginUrlBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public JingLoginUrlBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.type = p1;
        this.url = p2;
        return;
    }

    public synthetic JingLoginUrlBean(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.JingLoginUrlBean copy$default(com.yunke.module_api.bean.JingLoginUrlBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.url;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.url;
    }

    public final com.yunke.module_api.bean.JingLoginUrlBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.JingLoginUrlBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.JingLoginUrlBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.JingLoginUrlBean) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.JingLoginUrlBean) p5).url)) {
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

    public final String getType()
    {
        return this.type;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return (this.url.hashCode() + (this.type.hashCode() * 31));
    }

    public final void setType(String p1)
    {
        p1.getClass();
        this.type = p1;
        return;
    }

    public final void setUrl(String p1)
    {
        p1.getClass();
        this.url = p1;
        return;
    }

    public String toString()
    {
        return s12.k("JingLoginUrlBean(type=", this.type, ", url=", this.url, ")");
    }
}
