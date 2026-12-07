package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingModelChooseUiState {
    public static final int d = 8;
    private final java.util.List a;
    private final String b;
    private final boolean c;

    static HostingModelChooseUiState()
    {
        return;
    }

    public HostingModelChooseUiState()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public HostingModelChooseUiState(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "models");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "selectedId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic HostingModelChooseUiState(java.util.List p1, String p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState p0, java.util.List p1, String p2, boolean p3, int p4, Object p5)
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

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState d(java.util.List p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "models");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "selectedId");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) p5).c) {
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

    public final boolean f()
    {
        return this.c;
    }

    public final java.util.List g()
    {
        return this.a;
    }

    public final String h()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v0_4 = ((this.a.hashCode() * 31) + this.b.hashCode());
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((v0_4 * 31) + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        boolean v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("HostingModelChooseUiState(models=");
        v3_1.append(v0_0);
        v3_1.append(", selectedId=");
        v3_1.append(v1);
        v3_1.append(", loading=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
