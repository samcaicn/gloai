package com.yunke.home.ui.liveStream.video.local;
final class ChooseLocalVideoTabFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment this$0;

    public ChooseLocalVideoTabFragment$setupViews$2(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "it");
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (!com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.z(this.this$0).e().isEmpty()) {
            int v10_5 = com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.z(this.this$0).e().iterator();
            while (v10_5.hasNext()) {
                v2_1.add(((com.yunke.home.model.vo.ChooseVideoLibraryVO) v10_5.next()).getVideo());
            }
        }
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.E(this.this$0).G0(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.z(this.this$0).d());
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.E(this.this$0).I0(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.z(this.this$0).c());
        com.yunke.home.ui.liveStream.QuickLiveViewModel.E0(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.E(this.this$0), v2_1, 0, com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.H(this.this$0), 0, 0, 24, 0);
        com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
        return;
    }
}
