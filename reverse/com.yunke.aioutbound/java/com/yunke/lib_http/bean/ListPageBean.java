package com.yunke.lib_http.bean;
public final class ListPageBean implements java.io.Serializable {
    private int count;
    private final java.util.List data;
    private final java.util.List list;
    private int page;
    private int pageCount;
    private int pageIndex;
    private int pageSize;
    private int total;
    private int totalCount;
    private final java.util.List userList;

    public ListPageBean(java.util.List p1, java.util.List p2, java.util.List p3)
    {
        this.list = p1;
        this.data = p2;
        this.userList = p3;
        return;
    }

    public static synthetic com.yunke.lib_http.bean.ListPageBean copy$default(com.yunke.lib_http.bean.ListPageBean p0, java.util.List p1, java.util.List p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.data;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.userList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final java.util.List component2()
    {
        return this.data;
    }

    public final java.util.List component3()
    {
        return this.userList;
    }

    public final com.yunke.lib_http.bean.ListPageBean copy(java.util.List p1, java.util.List p2, java.util.List p3)
    {
        this = new com.yunke.lib_http.bean.ListPageBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.bean.ListPageBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.lib_http.bean.ListPageBean) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.lib_http.bean.ListPageBean) p5).data)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userList, ((com.yunke.lib_http.bean.ListPageBean) p5).userList)) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final java.util.List getData()
    {
        return this.data;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final int getPageCount()
    {
        return this.pageCount;
    }

    public final int getPageIndex()
    {
        return this.pageIndex;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public final int getTotalCount()
    {
        return this.totalCount;
    }

    public final java.util.List getUserList()
    {
        return this.userList;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.list;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.data;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.userList;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public final void setPage(int p1)
    {
        this.page = p1;
        return;
    }

    public final void setPageCount(int p1)
    {
        this.pageCount = p1;
        return;
    }

    public final void setPageIndex(int p1)
    {
        this.pageIndex = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public final void setTotalCount(int p1)
    {
        this.totalCount = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.list;
        java.util.List v1 = this.data;
        String v4_2 = this.userList;
        StringBuilder v2_1 = new StringBuilder("ListPageBean(list=");
        v2_1.append(v0_0);
        v2_1.append(", data=");
        v2_1.append(v1);
        v2_1.append(", userList=");
        return ax3.r(v2_1, v4_2, ")");
    }
}
