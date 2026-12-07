package com.yunke.helper.ui.newMain.viewModel;
public final class TaskHomeUiState {
    public static final int k;
    private final int a;
    private final int b;
    private final int c;
    private final java.util.List d;
    private final java.util.List e;
    private final java.time.LocalDate f;
    private final java.time.YearMonth g;
    private final java.time.LocalDate h;
    private final boolean i;
    private final java.util.Set j;

    static TaskHomeUiState()
    {
        return;
    }

    public TaskHomeUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public TaskHomeUiState(int p2, int p3, int p4, java.util.List p5, java.util.List p6, java.time.LocalDate p7, java.time.YearMonth p8, java.time.LocalDate p9, boolean p10, java.util.Set p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pendingCards");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "todoCards");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "selectedDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "currentYearMonth");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "today");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "datesWithTasks");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        return;
    }

    public synthetic TaskHomeUiState(int p3, int p4, int p5, java.util.List p6, java.util.List p7, java.time.LocalDate p8, java.time.YearMonth p9, java.time.LocalDate p10, boolean p11, java.util.Set p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = 0;
        }
        if ((p13 & 2) != 0) {
            p4 = 0;
        }
        if ((p13 & 4) != 0) {
            p5 = 0;
        }
        if ((p13 & 8) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p13 & 16) != 0) {
            p7 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p13 & 32) != 0) {
            p8 = java.time.LocalDate.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p8, "now()");
        }
        if ((p13 & 64) != 0) {
            p9 = java.time.YearMonth.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p9, "now()");
        }
        if ((p13 & 128) != 0) {
            p10 = java.time.LocalDate.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "now()");
        }
        if ((p13 & 256) != 0) {
            p11 = 0;
        }
        if ((p13 & 512) != 0) {
            p12 = kotlin.collections.SetsKt.emptySet();
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState l(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p0, int p1, int p2, int p3, java.util.List p4, java.util.List p5, java.time.LocalDate p6, java.time.YearMonth p7, java.time.LocalDate p8, boolean p9, java.util.Set p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.j;
        }
        return p0.k(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final int a()
    {
        return this.a;
    }

    public final java.util.Set b()
    {
        return this.j;
    }

    public final int c()
    {
        return this.b;
    }

    public final int d()
    {
        return this.c;
    }

    public final java.util.List e()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).h)) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).i) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) p5).j)) {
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

    public final java.util.List f()
    {
        return this.e;
    }

    public final java.time.LocalDate g()
    {
        return this.f;
    }

    public final java.time.YearMonth h()
    {
        return this.g;
    }

    public int hashCode()
    {
        int v0_13 = ((((((((((((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
        int v1_11 = this.i;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        return ((((v0_13 * 31) + v1_11) * 31) + this.j.hashCode());
    }

    public final java.time.LocalDate i()
    {
        return this.h;
    }

    public final boolean j()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState k(int p13, int p14, int p15, java.util.List p16, java.util.List p17, java.time.LocalDate p18, java.time.YearMonth p19, java.time.LocalDate p20, boolean p21, java.util.Set p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "pendingCards");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "todoCards");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "selectedDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "currentYearMonth");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "today");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "datesWithTasks");
        return new com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public final boolean m()
    {
        return this.i;
    }

    public final java.time.YearMonth n()
    {
        return this.g;
    }

    public final java.util.Set o()
    {
        return this.j;
    }

    public final int p()
    {
        return this.c;
    }

    public final java.util.List q()
    {
        return this.d;
    }

    public final int r()
    {
        return this.a;
    }

    public final java.time.LocalDate s()
    {
        return this.f;
    }

    public final java.time.LocalDate t()
    {
        return this.h;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        java.util.List v3 = this.d;
        java.util.List v4 = this.e;
        java.time.LocalDate v5 = this.f;
        java.time.YearMonth v6 = this.g;
        java.time.LocalDate v7 = this.h;
        boolean v8 = this.i;
        java.util.Set v9 = this.j;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("TaskHomeUiState(pendingCount=");
        v10_1.append(v0_0);
        v10_1.append(", todoCount=");
        v10_1.append(v1);
        v10_1.append(", doneCount=");
        v10_1.append(v2);
        v10_1.append(", pendingCards=");
        v10_1.append(v3);
        v10_1.append(", todoCards=");
        v10_1.append(v4);
        v10_1.append(", selectedDate=");
        v10_1.append(v5);
        v10_1.append(", currentYearMonth=");
        v10_1.append(v6);
        v10_1.append(", today=");
        v10_1.append(v7);
        v10_1.append(", calendarExpanded=");
        v10_1.append(v8);
        v10_1.append(", datesWithTasks=");
        v10_1.append(v9);
        v10_1.append(")");
        return v10_1.toString();
    }

    public final java.util.List u()
    {
        return this.e;
    }

    public final int v()
    {
        return this.b;
    }
}
