package com.yunke.home.ui.liveStream.bgmusic.studio;
final class ChooseLocalBGMusicTabForStudioFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment this$0;

    public ChooseLocalBGMusicTabForStudioFragment$subscribe$1(com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
        int v0_2 = p6.iterator();
        long v1_1 = 0;
        while (v0_2.hasNext()) {
            v1_1 += ((com.yunke.home.model.vo.ChooseAudioLibraryVO) v0_2.next()).getVideo().getDuration();
        }
        com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.G(this.this$0, p6.size(), ((int) (v1_1 / ((long) 1000))));
        return;
    }
}
