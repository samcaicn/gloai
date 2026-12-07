package com.yunke.aioutbound.bean;
public final class PreciseClueTagBean implements java.io.Serializable {
    private final String id;
    private boolean isSelected;
    private final String name;

    public PreciseClueTagBean(String p1, String p2, boolean p3)
    {
        p1.getClass();
        p2.getClass();
        this.id = p1;
        this.name = p2;
        this.isSelected = p3;
        return;
    }

    public synthetic PreciseClueTagBean(String p1, String p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.PreciseClueTagBean copy$default(com.yunke.aioutbound.bean.PreciseClueTagBean p0, String p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.isSelected;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final boolean component3()
    {
        return this.isSelected;
    }

    public final com.yunke.aioutbound.bean.PreciseClueTagBean copy(String p1, String p2, boolean p3)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.aioutbound.bean.PreciseClueTagBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.PreciseClueTagBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.aioutbound.bean.PreciseClueTagBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.aioutbound.bean.PreciseClueTagBean) p5).name)) {
                        if (this.isSelected == ((com.yunke.aioutbound.bean.PreciseClueTagBean) p5).isSelected) {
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
            return 1;
        }
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isSelected) + ax3.b((this.id.hashCode() * 31), 31, this.name));
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public String toString()
    {
        return ee.m(qq0.m("PreciseClueTagBean(id=", this.id, ", name=", this.name, ", isSelected="), this.isSelected, ")");
    }
}
