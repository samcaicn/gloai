package com.yunke.rpa.business.newinteraction.model;
public final class ChangeGoods {
    private final int byType;
    private final int index;
    private final String title;
    private final int type;

    public ChangeGoods(int p1, int p2, int p3, String p4)
    {
        this.type = p1;
        this.index = p2;
        this.byType = p3;
        this.title = p4;
        return;
    }

    public synthetic ChangeGoods(int p1, int p2, int p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.rpa.business.newinteraction.model.ChangeGoods copy$default(com.yunke.rpa.business.newinteraction.model.ChangeGoods p0, int p1, int p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.index;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.byType;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.title;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.index;
    }

    public final int component3()
    {
        return this.byType;
    }

    public final String component4()
    {
        return this.title;
    }

    public final com.yunke.rpa.business.newinteraction.model.ChangeGoods copy(int p1, int p2, int p3, String p4)
    {
        this = new com.yunke.rpa.business.newinteraction.model.ChangeGoods;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.newinteraction.model.ChangeGoods)) {
                if (this.type == ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) p5).type) {
                    if (this.index == ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) p5).index) {
                        if (this.byType == ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) p5).byType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) p5).title)) {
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

    public final int getByType()
    {
        return this.byType;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_1 = com.yunke.live.business.avsync.i.a(this.byType, com.yunke.live.business.avsync.i.a(this.index, (Integer.hashCode(this.type) * 31), 31), 31);
        int v3_1 = this.title;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_1 + v3_2);
    }

    public String toString()
    {
        String v0_0 = this.type;
        int v1 = this.index;
        int v2 = this.byType;
        String v5_3 = this.title;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChangeGoods(type=");
        v3_1.append(v0_0);
        v3_1.append(", index=");
        v3_1.append(v1);
        v3_1.append(", byType=");
        v3_1.append(v2);
        v3_1.append(", title=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
