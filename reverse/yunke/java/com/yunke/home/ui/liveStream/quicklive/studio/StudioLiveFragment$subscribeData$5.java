package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$subscribeData$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$subscribeData$5(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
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
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.x0(this.this$0, ((com.yunke.api.live.model.LiveInfo) ((p.a) p4).c()));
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
            boolean v4_6 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a());
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("发布失败: ");
            v1_4.append(v4_6);
            v1_4.append(" ");
            com.android.lib.base.utils.l.a.d(v3_5, v1_4.toString());
            return;
        }
    }
}
