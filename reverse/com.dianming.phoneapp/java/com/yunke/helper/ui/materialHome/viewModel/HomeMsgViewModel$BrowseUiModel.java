package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel$BrowseUiModel {
    public static final int c;
    private final java.util.List a;
    private final String b;

    static HomeMsgViewModel$BrowseUiModel()
    {
        return;
    }

    public HomeMsgViewModel$BrowseUiModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public HomeMsgViewModel$BrowseUiModel(java.util.List p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "people");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "count");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic HomeMsgViewModel$BrowseUiModel(java.util.List p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel d(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel c(java.util.List p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "people");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "count");
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel(p2, p3);
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel) p5).b)) {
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

    public final java.util.List f()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("BrowseUiModel(people=");
        v2_1.append(v0_0);
        v2_1.append(", count=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
