package com.yunke.lib_http.bean;
public final class PageBean implements java.io.Serializable {
    private final com.yunke.lib_http.bean.PageListBean page;

    public PageBean(com.yunke.lib_http.bean.PageListBean p1)
    {
        p1.getClass();
        this.page = p1;
        return;
    }

    public static synthetic com.yunke.lib_http.bean.PageBean copy$default(com.yunke.lib_http.bean.PageBean p0, com.yunke.lib_http.bean.PageListBean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.page;
        }
        return p0.copy(p1);
    }

    public final com.yunke.lib_http.bean.PageListBean component1()
    {
        return this.page;
    }

    public final com.yunke.lib_http.bean.PageBean copy(com.yunke.lib_http.bean.PageListBean p1)
    {
        p1.getClass();
        this = new com.yunke.lib_http.bean.PageBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_http.bean.PageBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.page, ((com.yunke.lib_http.bean.PageBean) p4).page)) {
                    return 1;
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

    public final com.yunke.lib_http.bean.PageListBean getPage()
    {
        return this.page;
    }

    public int hashCode()
    {
        return this.page.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.page;
        StringBuilder v0_1 = new StringBuilder("PageBean(page=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
