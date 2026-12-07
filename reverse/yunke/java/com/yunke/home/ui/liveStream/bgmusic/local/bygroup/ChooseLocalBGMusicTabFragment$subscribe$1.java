package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
final class ChooseLocalBGMusicTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment this$0;

    public ChooseLocalBGMusicTabFragment$subscribe$1(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p1)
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

    public final void invoke(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
        int v0_4 = p7.iterator();
        int v1_5 = 0;
        while (v0_4.hasNext()) {
            v1_5 += ((com.yunke.home.model.vo.ChooseAudioLibraryVO) v0_4.next()).getVideo().getDuration();
        }
        String v7_2;
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.I(this.this$0, p7.size(), ((int) (v1_5 / ((long) 1000))));
        int v0_3 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.this$0.getVb()).tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "tvCount");
        x.c.s(v0_3, (p7.isEmpty() ^ 1));
        android.widget.TextView v6_4 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.this$0.getVb()).tvCount;
        if (p7.size() <= 99) {
            v7_2 = String.valueOf(p7.size());
        } else {
            v7_2 = "99+";
        }
        v6_4.setText(v7_2);
        return;
    }
}
