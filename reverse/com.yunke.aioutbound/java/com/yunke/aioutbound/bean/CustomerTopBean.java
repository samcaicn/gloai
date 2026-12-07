package com.yunke.aioutbound.bean;
public final class CustomerTopBean implements java.io.Serializable {
    private final String content;
    private final int icon;

    public CustomerTopBean(String p1, int p2)
    {
        p1.getClass();
        this.content = p1;
        this.icon = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.CustomerTopBean copy$default(com.yunke.aioutbound.bean.CustomerTopBean p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.icon;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.content;
    }

    public final int component2()
    {
        return this.icon;
    }

    public final com.yunke.aioutbound.bean.CustomerTopBean copy(String p1, int p2)
    {
        p1.getClass();
        this = new com.yunke.aioutbound.bean.CustomerTopBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.CustomerTopBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.aioutbound.bean.CustomerTopBean) p5).content)) {
                    if (this.icon == ((com.yunke.aioutbound.bean.CustomerTopBean) p5).icon) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final int getIcon()
    {
        return this.icon;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.icon) + (this.content.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v3_1 = this.icon;
        StringBuilder v1_1 = new StringBuilder("CustomerTopBean(content=");
        v1_1.append(v0_0);
        v1_1.append(", icon=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
