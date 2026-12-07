package com.yunke.module_api.bean;
public final class SkbCompanyPageBean implements java.io.Serializable {
    private java.util.List list;
    private int pages;
    private int total;
    private int totalClueCount;

    public SkbCompanyPageBean()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public SkbCompanyPageBean(int p1, int p2, int p3, java.util.List p4)
    {
        this.total = p1;
        this.pages = p2;
        this.totalClueCount = p3;
        this.list = p4;
        return;
    }

    public synthetic SkbCompanyPageBean(int p2, int p3, int p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SkbCompanyPageBean copy$default(com.yunke.module_api.bean.SkbCompanyPageBean p0, int p1, int p2, int p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.total;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pages;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.totalClueCount;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.list;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.total;
    }

    public final int component2()
    {
        return this.pages;
    }

    public final int component3()
    {
        return this.totalClueCount;
    }

    public final java.util.List component4()
    {
        return this.list;
    }

    public final com.yunke.module_api.bean.SkbCompanyPageBean copy(int p1, int p2, int p3, java.util.List p4)
    {
        this = new com.yunke.module_api.bean.SkbCompanyPageBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SkbCompanyPageBean)) {
                if (this.total == ((com.yunke.module_api.bean.SkbCompanyPageBean) p5).total) {
                    if (this.pages == ((com.yunke.module_api.bean.SkbCompanyPageBean) p5).pages) {
                        if (this.totalClueCount == ((com.yunke.module_api.bean.SkbCompanyPageBean) p5).totalClueCount) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.module_api.bean.SkbCompanyPageBean) p5).list)) {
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

    public final int getTotalClueCount()
    {
        return this.totalClueCount;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_1 = s12.c(this.totalClueCount, s12.c(this.pages, (Integer.hashCode(this.total) * 31), 31), 31);
        int v3_1 = this.list;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_1 + v3_2);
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

    public final void setTotalClueCount(int p1)
    {
        this.totalClueCount = p1;
        return;
    }

    public String toString()
    {
        int v2 = this.totalClueCount;
        String v6_3 = this.list;
        StringBuilder v0_1 = ee.o("SkbCompanyPageBean(total=", this.total, this.pages, ", pages=", ", totalClueCount=");
        v0_1.append(v2);
        v0_1.append(", list=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
