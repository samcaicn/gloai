package com.yunke.home.model.response;
public final class HBOpenGoodsListData {
    private final Integer count;
    private final java.util.List list;

    public HBOpenGoodsListData()
    {
        this(0, 0, 3, 0);
        return;
    }

    public HBOpenGoodsListData(java.util.List p1, Integer p2)
    {
        this.list = p1;
        this.count = p2;
        return;
    }

    public synthetic HBOpenGoodsListData(java.util.List p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.response.HBOpenGoodsListData copy$default(com.yunke.home.model.response.HBOpenGoodsListData p0, java.util.List p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.count;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final Integer component2()
    {
        return this.count;
    }

    public final com.yunke.home.model.response.HBOpenGoodsListData copy(java.util.List p1, Integer p2)
    {
        this = new com.yunke.home.model.response.HBOpenGoodsListData;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.HBOpenGoodsListData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.response.HBOpenGoodsListData) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.count, ((com.yunke.home.model.response.HBOpenGoodsListData) p5).count)) {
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

    public final Integer getCount()
    {
        return this.count;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.list;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        Integer v2_1 = this.count;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public final java.util.List items()
    {
        java.util.Iterator v3_1 = this.list;
        if (v3_1 == null) {
            v3_1 = kotlin.collections.o.j();
        }
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v3_2 = v3_1.iterator();
        while (v3_2.hasNext()) {
            int v2_4;
            Object v1_0 = v3_2.next();
            int v2_2 = ((com.yunke.home.model.response.HBOpenGoodsItem) v1_0).resolvedId();
            if ((v2_2 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v2_2))) {
                v2_4 = 0;
            } else {
                v2_4 = 1;
            }
            if (v2_4 == 0) {
                v0_1.add(v1_0);
            }
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.list;
        String v3_1 = this.count;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("HBOpenGoodsListData(list=");
        v1_1.append(v0_0);
        v1_1.append(", count=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
