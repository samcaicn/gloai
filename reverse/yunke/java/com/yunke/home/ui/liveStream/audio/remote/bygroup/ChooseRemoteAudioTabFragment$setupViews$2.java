package com.yunke.home.ui.liveStream.audio.remote.bygroup;
final class ChooseRemoteAudioTabFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment this$0;

    public ChooseRemoteAudioTabFragment$setupViews$2(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p1)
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

    public final void invoke(android.view.View p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "it");
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (!com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment.z(this.this$0).c().isEmpty()) {
            int v8_5 = com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment.z(this.this$0).c().iterator();
            while (v8_5.hasNext()) {
                v2_1.add(((com.yunke.home.model.vo.ChooseAudioLibraryVO) v8_5.next()).getVideo());
            }
        }
        com.yunke.home.ui.liveStream.QuickLiveViewModel.y0(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment.B(this.this$0), v2_1, 1, 0, 4, 0);
        com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
        return;
    }
}
