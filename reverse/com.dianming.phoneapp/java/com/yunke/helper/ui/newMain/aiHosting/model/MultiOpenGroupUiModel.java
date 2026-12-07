package com.yunke.helper.ui.newMain.aiHosting.model;
public final class MultiOpenGroupUiModel {
    public static final int e;
    private final String a;
    private final int b;
    private final int c;
    private final java.util.List d;

    static MultiOpenGroupUiModel()
    {
        return;
    }

    public MultiOpenGroupUiModel(String p2, int p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "category");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "accounts");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel f(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel p0, String p1, int p2, int p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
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

    public final com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel e(String p2, int p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "category");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "accounts");
        return new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel) p5).d)) {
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

    public final java.util.List g()
    {
        return this.d;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode());
    }

    public final int i()
    {
        return this.b;
    }

    public final int j()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        java.util.List v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("MultiOpenGroupUiModel(category=");
        v4_1.append(v0_0);
        v4_1.append(", iconRes=");
        v4_1.append(v1);
        v4_1.append(", selectedCount=");
        v4_1.append(v2);
        v4_1.append(", accounts=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
