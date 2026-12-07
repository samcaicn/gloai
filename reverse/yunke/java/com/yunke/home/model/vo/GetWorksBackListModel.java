package com.yunke.home.model.vo;
public final class GetWorksBackListModel {
    private final Integer count;
    private final java.util.List list;
    private final Integer pages;

    public GetWorksBackListModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GetWorksBackListModel(java.util.List p2, Integer p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.list = p2;
        this.pages = p3;
        this.count = p4;
        return;
    }

    public synthetic GetWorksBackListModel(java.util.List p2, Integer p3, Integer p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = new java.util.ArrayList();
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

    public static synthetic com.yunke.home.model.vo.GetWorksBackListModel copy$default(com.yunke.home.model.vo.GetWorksBackListModel p0, java.util.List p1, Integer p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.pages;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.count;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final Integer component2()
    {
        return this.pages;
    }

    public final Integer component3()
    {
        return this.count;
    }

    public final com.yunke.home.model.vo.GetWorksBackListModel copy(java.util.List p1, Integer p2, Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "list");
        com.yunke.home.model.vo.GetWorksBackListModel v0_1 = new com.yunke.home.model.vo.GetWorksBackListModel;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetWorksBackListModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.vo.GetWorksBackListModel) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pages, ((com.yunke.home.model.vo.GetWorksBackListModel) p5).pages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.count, ((com.yunke.home.model.vo.GetWorksBackListModel) p5).count)) {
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

    public final Integer getCount()
    {
        return this.count;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final Integer getPages()
    {
        return this.pages;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (this.list.hashCode() * 31);
        int v1_0 = this.pages;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        Integer v3_1 = this.count;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.list;
        Integer v1 = this.pages;
        String v4_3 = this.count;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetWorksBackListModel(list=");
        v2_1.append(v0_0);
        v2_1.append(", pages=");
        v2_1.append(v1);
        v2_1.append(", count=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
