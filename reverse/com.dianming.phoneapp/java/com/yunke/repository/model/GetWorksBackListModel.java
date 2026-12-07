package com.yunke.repository.model;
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

    public static synthetic com.yunke.repository.model.GetWorksBackListModel copy$default(com.yunke.repository.model.GetWorksBackListModel p0, java.util.List p1, Integer p2, Integer p3, int p4, Object p5)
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

    public final com.yunke.repository.model.GetWorksBackListModel copy(java.util.List p2, Integer p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        return new com.yunke.repository.model.GetWorksBackListModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetWorksBackListModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.repository.model.GetWorksBackListModel) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pages, ((com.yunke.repository.model.GetWorksBackListModel) p5).pages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.count, ((com.yunke.repository.model.GetWorksBackListModel) p5).count)) {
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
        Integer v1_2;
        int v0_5 = (this.list.hashCode() * 31);
        Integer v1_1 = this.pages;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_5 + v1_2) * 31);
        Integer v1_0 = this.count;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.list;
        Integer v1 = this.pages;
        Integer v2 = this.count;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetWorksBackListModel(list=");
        v3_1.append(v0_0);
        v3_1.append(", pages=");
        v3_1.append(v1);
        v3_1.append(", count=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
