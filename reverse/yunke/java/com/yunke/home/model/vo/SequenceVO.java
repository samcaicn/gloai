package com.yunke.home.model.vo;
public final class SequenceVO {
    private final String id;
    private final java.util.List list;
    private final int order;

    public SequenceVO(String p2, int p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        this.id = p2;
        this.order = p3;
        this.list = p4;
        return;
    }

    public static synthetic com.yunke.home.model.vo.SequenceVO copy$default(com.yunke.home.model.vo.SequenceVO p0, String p1, int p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.order;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.list;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.order;
    }

    public final java.util.List component3()
    {
        return this.list;
    }

    public final com.yunke.home.model.vo.SequenceVO copy(String p1, int p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        com.yunke.home.model.vo.SequenceVO v0_2 = new com.yunke.home.model.vo.SequenceVO;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.SequenceVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.vo.SequenceVO) p5).id)) {
                    if (this.order == ((com.yunke.home.model.vo.SequenceVO) p5).order) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.vo.SequenceVO) p5).list)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public int hashCode()
    {
        return ((((this.id.hashCode() * 31) + Integer.hashCode(this.order)) * 31) + this.list.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.order;
        String v4_3 = this.list;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("SequenceVO(id=");
        v2_1.append(v0_0);
        v2_1.append(", order=");
        v2_1.append(v1);
        v2_1.append(", list=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
