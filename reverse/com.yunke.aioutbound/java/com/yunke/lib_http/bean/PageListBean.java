package com.yunke.lib_http.bean;
public final class PageListBean implements java.io.Serializable {
    private final java.util.List list;
    private final java.util.List systemDocuments;
    private final Integer total;

    public PageListBean(Integer p1, java.util.List p2, java.util.List p3)
    {
        p2.getClass();
        this.total = p1;
        this.list = p2;
        this.systemDocuments = p3;
        return;
    }

    public static synthetic com.yunke.lib_http.bean.PageListBean copy$default(com.yunke.lib_http.bean.PageListBean p0, Integer p1, java.util.List p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.total;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.list;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.systemDocuments;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.total;
    }

    public final java.util.List component2()
    {
        return this.list;
    }

    public final java.util.List component3()
    {
        return this.systemDocuments;
    }

    public final com.yunke.lib_http.bean.PageListBean copy(Integer p1, java.util.List p2, java.util.List p3)
    {
        p2.getClass();
        this = new com.yunke.lib_http.bean.PageListBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.bean.PageListBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.total, ((com.yunke.lib_http.bean.PageListBean) p5).total)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.lib_http.bean.PageListBean) p5).list)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.systemDocuments, ((com.yunke.lib_http.bean.PageListBean) p5).systemDocuments)) {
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

    public final java.util.List getSystemDocuments()
    {
        return this.systemDocuments;
    }

    public final Integer getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.total;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_1 = ax3.d(this.list, (v0_3 * 31), 31);
        java.util.List v4_1 = this.systemDocuments;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_1 + v1);
    }

    public String toString()
    {
        String v0_0 = this.total;
        java.util.List v1 = this.list;
        String v4_2 = this.systemDocuments;
        StringBuilder v2_1 = new StringBuilder("PageListBean(total=");
        v2_1.append(v0_0);
        v2_1.append(", list=");
        v2_1.append(v1);
        v2_1.append(", systemDocuments=");
        return ax3.r(v2_1, v4_2, ")");
    }
}
