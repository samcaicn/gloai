package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
final class ChooseBGMusicLocalByGroupFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment this$0;

    public ChooseBGMusicLocalByGroupFragment$adapter$2$1(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment p1)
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
        com.yunke.home.model.vo.ChooseAudioLibraryVO v0_3 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment.J(this.this$0).getItem(p4));
        if (v0_3 != null) {
            v0_3.setChoose((v0_3.isChoose() ^ 1));
            com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment.K(this.this$0).h(v0_3, v0_3.isChoose());
            com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment.J(this.this$0).notifyItemChanged(p4);
            return;
        } else {
            return;
        }
    }
}
