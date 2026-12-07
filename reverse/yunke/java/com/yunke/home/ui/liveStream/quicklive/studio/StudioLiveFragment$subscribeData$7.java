package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$subscribeData$7 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$subscribeData$7(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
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
        if (!(p4 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.android.lib.base.data.a.a)) {
                if (!(p4 instanceof p.a)) {
                    if ((p4 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    int v0_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_2, "剧本已清空");
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p0(this.this$0);
                    if (v4_4 != null) {
                        v4_4.o();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.W0(this.this$0, 0);
                    this.this$0.L3();
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_8 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a());
            String v1_5 = new StringBuilder();
            v1_5.append("清空失败: ");
            v1_5.append(v4_8);
            v1_5.append(" ");
            com.android.lib.base.utils.l.a.d(v3_5, v1_5.toString());
            return;
        }
    }
}
