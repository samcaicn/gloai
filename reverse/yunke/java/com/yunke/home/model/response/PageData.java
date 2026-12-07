package com.yunke.home.model.response;
public final class PageData {
    private final int count;
    private final java.util.List list;
    private final int pages;

    public PageData(int p1, int p2, java.util.List p3)
    {
        this.pages = p1;
        this.count = p2;
        this.list = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.PageData copy$default(com.yunke.home.model.response.PageData p0, int p1, int p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.pages;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.count;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.list;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.pages;
    }

    public final int component2()
    {
        return this.count;
    }

    public final java.util.List component3()
    {
        return this.list;
    }

    public final com.yunke.home.model.response.PageData copy(int p1, int p2, java.util.List p3)
    {
        this = new com.yunke.home.model.response.PageData;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.PageData)) {
                if (this.pages == ((com.yunke.home.model.response.PageData) p5).pages) {
                    if (this.count == ((com.yunke.home.model.response.PageData) p5).count) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.response.PageData) p5).list)) {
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

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getPages()
    {
        return this.pages;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((Integer.hashCode(this.pages) * 31) + Integer.hashCode(this.count)) * 31);
        int v2_2 = this.list;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.pages;
        int v1 = this.count;
        String v4_3 = this.list;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("PageData(pages=");
        v2_1.append(v0_0);
        v2_1.append(", count=");
        v2_1.append(v1);
        v2_1.append(", list=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
