package com.yunke.module_api.bean;
public final class SkbClueChannelBean implements java.io.Serializable {
    private int clueType;
    private String name;

    public SkbClueChannelBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SkbClueChannelBean(int p1, String p2)
    {
        p2.getClass();
        this.clueType = p1;
        this.name = p2;
        return;
    }

    public synthetic SkbClueChannelBean(int p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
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

    public static synthetic com.yunke.module_api.bean.SkbClueChannelBean copy$default(com.yunke.module_api.bean.SkbClueChannelBean p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.clueType;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.name;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.clueType;
    }

    public final String component2()
    {
        return this.name;
    }

    public final com.yunke.module_api.bean.SkbClueChannelBean copy(int p1, String p2)
    {
        p2.getClass();
        this = new com.yunke.module_api.bean.SkbClueChannelBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbClueChannelBean)) {
                if (this.clueType == ((com.yunke.module_api.bean.SkbClueChannelBean) p5).clueType) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.SkbClueChannelBean) p5).name)) {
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

    public final int getClueType()
    {
        return this.clueType;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (this.name.hashCode() + (Integer.hashCode(this.clueType) * 31));
    }

    public final void setClueType(int p1)
    {
        this.clueType = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.clueType;
        String v3_1 = this.name;
        StringBuilder v1_1 = new StringBuilder("SkbClueChannelBean(clueType=");
        v1_1.append(v0_0);
        v1_1.append(", name=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
