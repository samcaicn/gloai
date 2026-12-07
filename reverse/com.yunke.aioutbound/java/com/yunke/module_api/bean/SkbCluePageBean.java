package com.yunke.module_api.bean;
public final class SkbCluePageBean implements java.io.Serializable {
    private java.util.List list;
    private int pages;
    private int total;

    public SkbCluePageBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public SkbCluePageBean(int p1, int p2, java.util.List p3)
    {
        this.total = p1;
        this.pages = p2;
        this.list = p3;
        return;
    }

    public synthetic SkbCluePageBean(int p2, int p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SkbCluePageBean copy$default(com.yunke.module_api.bean.SkbCluePageBean p0, int p1, int p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.total;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pages;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.list;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.total;
    }

    public final int component2()
    {
        return this.pages;
    }

    public final java.util.List component3()
    {
        return this.list;
    }

    public final com.yunke.module_api.bean.SkbCluePageBean copy(int p1, int p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.SkbCluePageBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbCluePageBean)) {
                if (this.total == ((com.yunke.module_api.bean.SkbCluePageBean) p5).total) {
                    if (this.pages == ((com.yunke.module_api.bean.SkbCluePageBean) p5).pages) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.module_api.bean.SkbCluePageBean) p5).list)) {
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

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getPages()
    {
        return this.pages;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        int v3_1;
        int v0_4 = s12.c(this.pages, (Integer.hashCode(this.total) * 31), 31);
        int v3_2 = this.list;
        if (v3_2 != 0) {
            v3_1 = v3_2.hashCode();
        } else {
            v3_1 = 0;
        }
        return (v0_4 + v3_1);
    }

    public final void setList(java.util.List p1)
    {
        this.list = p1;
        return;
    }

    public final void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public String toString()
    {
        return ax3.r(ee.o("SkbCluePageBean(total=", this.total, this.pages, ", pages=", ", list="), this.list, ")");
    }
}
