package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
final class ChooseLocalBGMusicTabFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment this$0;

    public ChooseLocalBGMusicTabFragment$setupViews$2(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p1)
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

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        int v4_2 = new java.util.ArrayList();
        if (!com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.z(this.this$0).c().isEmpty()) {
            int v0_5 = com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.z(this.this$0).c().iterator();
            while (v0_5.hasNext()) {
                v4_2.add(((com.yunke.home.model.vo.ChooseAudioLibraryVO) v0_5.next()).getVideo());
            }
        }
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.D(this.this$0).x0(v4_2, 0, com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.F(this.this$0));
        com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
        return;
    }
}
