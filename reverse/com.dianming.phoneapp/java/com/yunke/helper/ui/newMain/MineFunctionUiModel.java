package com.yunke.helper.ui.newMain;
public final class MineFunctionUiModel {
    public static final int c;
    private final String a;
    private final int b;

    static MineFunctionUiModel()
    {
        return;
    }

    public MineFunctionUiModel(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "label");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.MineFunctionUiModel d(com.yunke.helper.ui.newMain.MineFunctionUiModel p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.MineFunctionUiModel c(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "label");
        return new com.yunke.helper.ui.newMain.MineFunctionUiModel(p2, p3);
    }

    public final int e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.MineFunctionUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.MineFunctionUiModel) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.MineFunctionUiModel) p5).b) {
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

    public final String f()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + Integer.hashCode(this.b));
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("MineFunctionUiModel(label=");
        v2_1.append(v0_0);
        v2_1.append(", iconRes=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
