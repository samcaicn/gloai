package com.yunke.helper.ui.newMain.model;
public final class HomeHeaderUiState {
    public static final int h;
    private final java.util.List a;
    private final int b;
    private final int c;
    private final java.util.List d;
    private final java.util.List e;
    private final boolean f;
    private final com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter g;

    static HomeHeaderUiState()
    {
        return;
    }

    public HomeHeaderUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public HomeHeaderUiState(java.util.List p2, int p3, int p4, java.util.List p5, java.util.List p6, boolean p7, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tools");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pendingNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "resultNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "recommendFilter");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic HomeHeaderUiState(java.util.List p3, int p4, int p5, java.util.List p6, java.util.List p7, boolean p8, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p10 & 2) != 0) {
            p4 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0)}));
        }
        if ((p10 & 16) != 0) {
            p7 = kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0)}));
        }
        if ((p10 & 32) != 0) {
            p8 = 0;
        }
        if ((p10 & 64) != 0) {
            p9 = com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.c;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.HomeHeaderUiState i(com.yunke.helper.ui.newMain.model.HomeHeaderUiState p0, java.util.List p1, int p2, int p3, java.util.List p4, java.util.List p5, boolean p6, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final java.util.List a()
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

    public final java.util.List d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.HomeHeaderUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).f) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) p5).g) {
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

    public final boolean f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.model.HomeHeaderUiState h(java.util.List p10, int p11, int p12, java.util.List p13, java.util.List p14, boolean p15, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tools");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "pendingNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "resultNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "recommendFilter");
        return new com.yunke.helper.ui.newMain.model.HomeHeaderUiState(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_6 = ((((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        return ((((v0_6 * 31) + v1_5) * 31) + this.g.hashCode());
    }

    public final int j()
    {
        return this.b;
    }

    public final java.util.List k()
    {
        return this.d;
    }

    public final boolean l()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter m()
    {
        return this.g;
    }

    public final java.util.List n()
    {
        return this.e;
    }

    public final int o()
    {
        return this.c;
    }

    public final java.util.List p()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        java.util.List v3 = this.d;
        java.util.List v4 = this.e;
        boolean v5 = this.f;
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("HomeHeaderUiState(tools=");
        v7_1.append(v0_0);
        v7_1.append(", noticeDeadlineCount=");
        v7_1.append(v1);
        v7_1.append(", segmentIndex=");
        v7_1.append(v2);
        v7_1.append(", pendingNumbers=");
        v7_1.append(v3);
        v7_1.append(", resultNumbers=");
        v7_1.append(v4);
        v7_1.append(", permissionBannerVisible=");
        v7_1.append(v5);
        v7_1.append(", recommendFilter=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
