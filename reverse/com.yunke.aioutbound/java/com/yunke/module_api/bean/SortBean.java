package com.yunke.module_api.bean;
public final class SortBean implements java.io.Serializable {
    private final String field;
    private final String order;

    public SortBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.field = p1;
        this.order = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SortBean copy$default(com.yunke.module_api.bean.SortBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.field;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.order;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.field;
    }

    public final String component2()
    {
        return this.order;
    }

    public final com.yunke.module_api.bean.SortBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.SortBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SortBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.field, ((com.yunke.module_api.bean.SortBean) p5).field)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.order, ((com.yunke.module_api.bean.SortBean) p5).order)) {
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

    public final String getField()
    {
        return this.field;
    }

    public final String getOrder()
    {
        return this.order;
    }

    public int hashCode()
    {
        return (this.order.hashCode() + (this.field.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("SortBean(field=", this.field, ", order=", this.order, ")");
    }
}
