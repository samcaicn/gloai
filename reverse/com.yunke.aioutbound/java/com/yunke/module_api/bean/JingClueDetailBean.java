package com.yunke.module_api.bean;
public final class JingClueDetailBean implements java.io.Serializable {
    private java.util.List clueList;
    private java.util.List list;
    private int pageIndex;
    private int total;

    public JingClueDetailBean()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public JingClueDetailBean(int p1, int p2, java.util.List p3, java.util.List p4)
    {
        this.total = p1;
        this.pageIndex = p2;
        this.clueList = p3;
        this.list = p4;
        return;
    }

    public synthetic JingClueDetailBean(int p2, int p3, java.util.List p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic com.yunke.module_api.bean.JingClueDetailBean copy$default(com.yunke.module_api.bean.JingClueDetailBean p0, int p1, int p2, java.util.List p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.total;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageIndex;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.clueList;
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
        return this.pageIndex;
    }

    public final java.util.List component3()
    {
        return this.clueList;
    }

    public final java.util.List component4()
    {
        return this.list;
    }

    public final com.yunke.module_api.bean.JingClueDetailBean copy(int p1, int p2, java.util.List p3, java.util.List p4)
    {
        this = new com.yunke.module_api.bean.JingClueDetailBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.JingClueDetailBean)) {
                if (this.total == ((com.yunke.module_api.bean.JingClueDetailBean) p5).total) {
                    if (this.pageIndex == ((com.yunke.module_api.bean.JingClueDetailBean) p5).pageIndex) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.clueList, ((com.yunke.module_api.bean.JingClueDetailBean) p5).clueList)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.module_api.bean.JingClueDetailBean) p5).list)) {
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

    public final java.util.List getClueList()
    {
        return this.clueList;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getPageIndex()
    {
        return this.pageIndex;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_6 = s12.c(this.pageIndex, (Integer.hashCode(this.total) * 31), 31);
        int v2_2 = this.clueList;
        int v3 = 0;
        if (v2_2 != 0) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_6 + v2_0) * 31);
        java.util.List v4_1 = this.list;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_2 + v3);
    }

    public final void setClueList(java.util.List p1)
    {
        this.clueList = p1;
        return;
    }

    public final void setList(java.util.List p1)
    {
        this.list = p1;
        return;
    }

    public final void setPageIndex(int p1)
    {
        this.pageIndex = p1;
        return;
    }

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public String toString()
    {
        java.util.List v2 = this.clueList;
        String v6_3 = this.list;
        StringBuilder v0_1 = ee.o("JingClueDetailBean(total=", this.total, this.pageIndex, ", pageIndex=", ", clueList=");
        v0_1.append(v2);
        v0_1.append(", list=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
