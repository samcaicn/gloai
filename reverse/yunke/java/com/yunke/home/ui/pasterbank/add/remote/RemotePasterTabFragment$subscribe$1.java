package com.yunke.home.ui.pasterbank.add.remote;
final class RemotePasterTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment this$0;

    public RemotePasterTabFragment$subscribe$1(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    androidx.viewpager2.widget.ViewPager2 v0_5 = ((Iterable) ((p.a) p5).c());
                    int v1_4 = new java.util.ArrayList(kotlin.collections.p.t(v0_5, 10));
                    androidx.viewpager2.widget.ViewPager2 v0_7 = v0_5.iterator();
                    while (v0_7.hasNext()) {
                        v1_4.add(((com.yunke.home.model.vo.GroupVO) v0_7.next()).getGroupId());
                    }
                    androidx.viewpager2.widget.ViewPager2 v0_9 = com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.z(this.this$0);
                    com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.A(this.this$0).clear();
                    if (((java.util.Collection) ((p.a) p5).c()).isEmpty()) {
                        int v5_9 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "getRoot(...)");
                        x.c.r(v5_9);
                    } else {
                        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.A(this.this$0).addAll(((java.util.Collection) ((p.a) p5).c()));
                        int v5_16 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_16, "getRoot(...)");
                        x.c.e(v5_16);
                    }
                    com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.C(this.this$0);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_4, com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.B(this.this$0))) {
                        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.F(this.this$0, v1_4);
                        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.D(this.this$0);
                    }
                    if (!com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.A(this.this$0).isEmpty()) {
                        int v5_30 = kotlin.ranges.a.l(v0_9, 0, kotlin.collections.o.l(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment.A(this.this$0)));
                        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.this$0.getVb()).vp.setCurrentItem(v5_30);
                        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.this$0.getVb()).magicIndicator.c(v5_30);
                        return;
                    }
                }
                return;
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            net.lucode.hackware.magicindicator.MagicIndicator v4_8 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "requireContext(...)");
            int v5_3 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p5).a());
            if (v5_3 == 0) {
                v5_3 = "";
            }
            com.android.lib.base.utils.l.a.d(v4_8, v5_3);
            return;
        }
    }
}
