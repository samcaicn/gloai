package com.yunke.home.ui.timbre;
final class MySpeakListFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.MySpeakListFragment this$0;

    public MySpeakListFragment$subscribe$2(com.yunke.home.ui.timbre.MySpeakListFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof p.a)) {
            if ((p4 instanceof p.b)) {
                android.content.Context v2_1 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                String v4_3 = ((p.b) p4).a().getMessage();
                if (v4_3 == null) {
                    v4_3 = this.this$0.getString(com.yunke.home.R$string.change_name_fail);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getString(...)");
                }
                com.android.lib.base.utils.l.a.d(v2_1, v4_3);
            }
            return;
        } else {
            com.android.lib.base.utils.l v0_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.c(v0_2, com.yunke.home.R$string.change_name_success);
            com.yunke.home.ui.timbre.MySpeakListFragment.B(this.this$0).f();
            return;
        }
    }
}
