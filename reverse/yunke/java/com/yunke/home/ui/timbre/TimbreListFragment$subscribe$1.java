package com.yunke.home.ui.timbre;
final class TimbreListFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.TimbreListFragment this$0;

    public TimbreListFragment$subscribe$1(com.yunke.home.ui.timbre.TimbreListFragment p1)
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
                    ((com.yunke.home.databinding.FragmentTimbreListBinding) this.this$0.getVb()).baseRefreshLayout.setRefreshing(0);
                    com.yunke.home.ui.timbre.TimbreListFragment.H(this.this$0);
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    ((com.yunke.home.databinding.FragmentTimbreListBinding) this.this$0.getVb()).baseRefreshLayout.setRefreshing(0);
                    com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v4_6 = ((java.util.List) ((p.a) p4).c());
                    com.yunke.home.ui.timbre.TimbreListFragment.M(this.this$0);
                    com.yunke.home.ui.timbre.TimbreListFragment.A(this.this$0).u(0);
                    com.yunke.home.ui.timbre.TimbreListFragment.A(this.this$0).submitList(v4_6);
                    com.yunke.home.ui.timbre.TimbreListFragment v3_2 = this.this$0;
                    if (!v4_6.isEmpty()) {
                        com.yunke.home.ui.timbre.TimbreListFragment.J(v3_2);
                        return;
                    } else {
                        com.yunke.home.ui.timbre.TimbreListFragment.H(v3_2);
                        return;
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                ((com.yunke.home.databinding.FragmentTimbreListBinding) this.this$0.getVb()).baseRefreshLayout.setRefreshing(0);
                int v1_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v1_3, com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a()));
                com.yunke.home.ui.timbre.TimbreListFragment.H(this.this$0);
                return;
            }
        } else {
            if (!((com.yunke.home.databinding.FragmentTimbreListBinding) this.this$0.getVb()).baseRefreshLayout.isRefreshing()) {
                this.this$0.showLoadingDialog();
            }
            return;
        }
    }
}
