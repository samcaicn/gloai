package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingTaskChooseUiState {
    public static final int b = 8;
    private final java.util.List a;

    static HostingTaskChooseUiState()
    {
        return;
    }

    public HostingTaskChooseUiState()
    {
        this(0, 1, 0);
        return;
    }

    public HostingTaskChooseUiState(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tasks");
        this.a = p2;
        return;
    }

    public synthetic HostingTaskChooseUiState(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState b(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tasks");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState(p2);
    }

    public final java.util.List d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState) p4).a)) {
                    return 1;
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

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("HostingTaskChooseUiState(tasks=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
