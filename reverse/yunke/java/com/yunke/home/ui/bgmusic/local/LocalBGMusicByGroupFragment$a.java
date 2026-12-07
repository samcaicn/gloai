package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicByGroupFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.vo.ChooseAudioLibraryVO a;
    public final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment b;
    public final synthetic int c;

    public LocalBGMusicByGroupFragment$a(com.yunke.home.model.vo.ChooseAudioLibraryVO p1, com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a.getVideo().setName(p4);
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.M(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.P(this.b).p(Long.parseLong(this.a.getVideo().getId()), p4);
        return;
    }
}
