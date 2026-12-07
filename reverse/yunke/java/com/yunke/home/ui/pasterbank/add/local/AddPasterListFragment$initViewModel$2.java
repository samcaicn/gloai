package com.yunke.home.ui.pasterbank.add.local;
final class AddPasterListFragment$initViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment this$0;

    public AddPasterListFragment$initViewModel$2(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p7)
    {
        if (!(p7 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, com.android.lib.base.data.a.a)) {
                if (!(p7 instanceof p.a)) {
                    if ((p7 instanceof p.c)) {
                        com.lxj.xpopup.core.BasePopupView v6_2 = com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.I(this.this$0);
                        if (v6_2 != null) {
                            v6_2.p();
                        }
                    }
                } else {
                    int v7_3 = com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.I(this.this$0);
                    if (v7_3 != 0) {
                        v7_3.p();
                    }
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    return;
                }
            } else {
                if (com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.I(this.this$0) == null) {
                    int v7_7 = this.this$0;
                    android.content.Context v3_0 = Boolean.FALSE;
                    com.lxj.xpopup.core.BasePopupView v0_7 = new y1.a$a(v7_7.requireContext()).m(1).j(v3_0).n(0).l(v3_0);
                    android.content.Context v3_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                    com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.M(v7_7, v0_7.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v3_2, "正在保存")));
                }
                com.lxj.xpopup.core.BasePopupView v6_5 = com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.I(this.this$0);
                if (v6_5 != null) {
                    v6_5.J();
                    return;
                }
            }
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v0_11 = com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.I(this.this$0);
            if (v0_11 != null) {
                v0_11.p();
            }
            android.content.Context v3_4 = ((p.b) p7).a();
            android.content.Context v4_2 = ((p.b) p7).a().getMessage();
            boolean v5 = "文件保存失败";
            if (v4_2 == null) {
                v4_2 = "文件保存失败";
            }
            com.yunke.home.ui.dialog.PushLoadingDialog v2_3 = new Object[0];
            timber.log.Timber.a.t(v3_4, v4_2, v2_3);
            com.lxj.xpopup.core.BasePopupView v6_7 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "requireContext(...)");
            int v7_10 = ((p.b) p7).a().getMessage();
            if (v7_10 != 0) {
                v5 = v7_10;
            }
            com.android.lib.base.utils.l.a.b(v6_7, v5);
            return;
        }
    }
}
