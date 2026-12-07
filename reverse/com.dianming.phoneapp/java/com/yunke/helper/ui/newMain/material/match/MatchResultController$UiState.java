package com.yunke.helper.ui.newMain.material.match;
public final class MatchResultController$UiState {
    public static final int d;
    private final java.util.List a;
    private final String b;
    private final boolean c;

    static MatchResultController$UiState()
    {
        return;
    }

    public MatchResultController$UiState()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public MatchResultController$UiState(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rows");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic MatchResultController$UiState(java.util.List p1, String p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState e(com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState p0, java.util.List p1, String p2, boolean p3, int p4, Object p5)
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

    public final java.util.List a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState d(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rows");
        return new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) p5).c) {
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

    public final String f()
    {
        return this.b;
    }

    public final boolean g()
    {
        return this.c;
    }

    public final java.util.List h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_4 = (this.a.hashCode() * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return (((v0_4 + v1_2) * 31) + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        boolean v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UiState(rows=");
        v3_1.append(v0_0);
        v3_1.append(", expandedId=");
        v3_1.append(v1);
        v3_1.append(", loaded=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
