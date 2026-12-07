package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicByGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.vo.ChooseAudioLibraryVO c;

    public LocalBGMusicByGroupFragment$b(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p1, int p2, com.yunke.home.model.vo.ChooseAudioLibraryVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.M(this.a).getItemCount() != 1) {
            com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.M(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.M(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.P(this.a).h(Long.parseLong(this.c.getVideo().getId()), this.c.getVideo().getUrl());
        return;
    }
}
