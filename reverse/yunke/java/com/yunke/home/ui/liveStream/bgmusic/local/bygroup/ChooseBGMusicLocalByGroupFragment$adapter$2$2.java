package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
final class ChooseBGMusicLocalByGroupFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment this$0;

    public ChooseBGMusicLocalByGroupFragment$adapter$2$2(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        String v4_5 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment.J(this.this$0).getItem(p4));
        if (v4_5 != null) {
            com.yunke.home.ui.videobank.play.VideoPlayFragment v0_3 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
            android.os.Bundle v1_0 = new android.os.Bundle();
            v1_0.putString("uri", v4_5.getVideo().getUrl());
            v0_3.setArguments(v1_0);
            v0_3.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
            return;
        } else {
            return;
        }
    }
}
