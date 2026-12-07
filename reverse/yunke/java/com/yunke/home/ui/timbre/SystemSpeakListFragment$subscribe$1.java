package com.yunke.home.ui.timbre;
final class SystemSpeakListFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.SystemSpeakListFragment this$0;

    public SystemSpeakListFragment$subscribe$1(com.yunke.home.ui.timbre.SystemSpeakListFragment p1)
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
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.b)) {
                if (!(p4 instanceof p.a)) {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.timbre.SystemSpeakListFragment.F(this.this$0);
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.timbre.SystemSpeakListFragment v4_3 = ((java.util.List) ((p.a) p4).c());
                    com.yunke.home.ui.timbre.SystemSpeakListFragment.H(this.this$0);
                    com.yunke.home.ui.timbre.SystemSpeakListFragment.z(this.this$0).z(0);
                    com.yunke.home.ui.timbre.SystemSpeakListFragment.z(this.this$0).submitList(v4_3);
                    com.yunke.home.ui.timbre.SystemSpeakListFragment v3_1 = this.this$0;
                    if (!v4_3.isEmpty()) {
                        com.yunke.home.ui.timbre.SystemSpeakListFragment.G(v3_1);
                        return;
                    } else {
                        com.yunke.home.ui.timbre.SystemSpeakListFragment.F(v3_1);
                        return;
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                int v1_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                com.yunke.home.ui.timbre.SystemSpeakListFragment v4_7 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a());
                if (v4_7 == null) {
                    v4_7 = "";
                }
                com.android.lib.base.utils.l.a.d(v1_2, v4_7);
                com.yunke.home.ui.timbre.SystemSpeakListFragment.F(this.this$0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
