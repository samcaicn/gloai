package com.yunke.helper.ui.materialHome.entity;
public final class ChattingAnalysisEntity {
    public static final int d = 8;
    private boolean a;
    private int b;
    private int c;

    static ChattingAnalysisEntity()
    {
        return;
    }

    public ChattingAnalysisEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChattingAnalysisEntity(boolean p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic ChattingAnalysisEntity(boolean p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = 30;
        }
        if ((p4 & 4) != 0) {
            p3 = 100;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity e(com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity p0, boolean p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity d(boolean p2, int p3, int p4)
    {
        return new com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity)) {
                if (this.a == ((com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity) p5).c) {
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

    public final int f()
    {
        return this.c;
    }

    public final int g()
    {
        return this.b;
    }

    public final boolean h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((v0_0 * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c));
    }

    public final void i(int p1)
    {
        this.c = p1;
        return;
    }

    public final void j(int p1)
    {
        this.b = p1;
        return;
    }

    public final void k(boolean p1)
    {
        this.a = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChattingAnalysisEntity(repeat=");
        v3_1.append(v0_0);
        v3_1.append(", minCount=");
        v3_1.append(v1);
        v3_1.append(", maxCount=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
