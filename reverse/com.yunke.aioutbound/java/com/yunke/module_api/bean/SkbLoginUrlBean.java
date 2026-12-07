package com.yunke.module_api.bean;
public final class SkbLoginUrlBean implements java.io.Serializable {
    private int type;
    private String url;

    public SkbLoginUrlBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SkbLoginUrlBean(int p1, String p2)
    {
        p2.getClass();
        this.type = p1;
        this.url = p2;
        return;
    }

    public synthetic SkbLoginUrlBean(int p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SkbLoginUrlBean copy$default(com.yunke.module_api.bean.SkbLoginUrlBean p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.url;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.url;
    }

    public final com.yunke.module_api.bean.SkbLoginUrlBean copy(int p1, String p2)
    {
        p2.getClass();
        this = new com.yunke.module_api.bean.SkbLoginUrlBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbLoginUrlBean)) {
                if (this.type == ((com.yunke.module_api.bean.SkbLoginUrlBean) p5).type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.SkbLoginUrlBean) p5).url)) {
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

    public final int getType()
    {
        return this.type;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return (this.url.hashCode() + (Integer.hashCode(this.type) * 31));
    }

    public final void setType(int p1)
    {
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
        String v0_0 = this.type;
        String v3_1 = this.url;
        StringBuilder v1_1 = new StringBuilder("SkbLoginUrlBean(type=");
        v1_1.append(v0_0);
        v1_1.append(", url=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
