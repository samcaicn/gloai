package com.yunke.helper.ui.newMain.viewModel;
public final class CusUiListState {
    public static final int e;
    private final com.yunke.helper.ui.newMain.model.NoReplyType a;
    private final java.util.List b;
    private final boolean c;
    private final String d;

    static CusUiListState()
    {
        return;
    }

    public CusUiListState()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CusUiListState(com.yunke.helper.ui.newMain.model.NoReplyType p2, java.util.List p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selectedTabType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAccounts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "selectedWxId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic CusUiListState(com.yunke.helper.ui.newMain.model.NoReplyType p1, java.util.List p2, boolean p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = com.yunke.helper.ui.newMain.model.NoReplyType.c;
        }
        if ((p5 & 2) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = "";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.viewModel.CusUiListState f(com.yunke.helper.ui.newMain.viewModel.CusUiListState p0, com.yunke.helper.ui.newMain.model.NoReplyType p1, java.util.List p2, boolean p3, String p4, int p5, Object p6)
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

    public final com.yunke.helper.ui.newMain.model.NoReplyType a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.newMain.viewModel.CusUiListState e(com.yunke.helper.ui.newMain.model.NoReplyType p2, java.util.List p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selectedTabType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAccounts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "selectedWxId");
        return new com.yunke.helper.ui.newMain.viewModel.CusUiListState(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.viewModel.CusUiListState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) p5).d)) {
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

    public final boolean g()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.model.NoReplyType h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v0_6 = ((this.a.hashCode() * 31) + this.b.hashCode());
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((((v0_6 * 31) + v1_0) * 31) + this.d.hashCode());
    }

    public final String i()
    {
        return this.d;
    }

    public final java.util.List j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        boolean v2 = this.c;
        String v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("CusUiListState(selectedTabType=");
        v4_1.append(v0_0);
        v4_1.append(", wxAccounts=");
        v4_1.append(v1);
        v4_1.append(", accountsLoaded=");
        v4_1.append(v2);
        v4_1.append(", selectedWxId=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
