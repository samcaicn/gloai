package com.yunke.aioutbound.bean;
public final class DataSelectBean implements java.io.Serializable {
    private boolean isSelect;
    private final String name;

    public DataSelectBean(String p1, boolean p2)
    {
        p1.getClass();
        this.name = p1;
        this.isSelect = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.DataSelectBean copy$default(com.yunke.aioutbound.bean.DataSelectBean p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.isSelect;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final boolean component2()
    {
        return this.isSelect;
    }

    public final com.yunke.aioutbound.bean.DataSelectBean copy(String p1, boolean p2)
    {
        p1.getClass();
        this = new com.yunke.aioutbound.bean.DataSelectBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.DataSelectBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.aioutbound.bean.DataSelectBean) p5).name)) {
                    if (this.isSelect == ((com.yunke.aioutbound.bean.DataSelectBean) p5).isSelect) {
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

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isSelect) + (this.name.hashCode() * 31));
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v3_1 = this.isSelect;
        StringBuilder v1_1 = new StringBuilder("DataSelectBean(name=");
        v1_1.append(v0_0);
        v1_1.append(", isSelect=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
