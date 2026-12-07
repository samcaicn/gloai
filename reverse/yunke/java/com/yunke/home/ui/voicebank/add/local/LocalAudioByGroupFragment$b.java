package com.yunke.home.ui.voicebank.add.local;
public final class LocalAudioByGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.vo.ChooseAudioLibraryVO c;

    public LocalAudioByGroupFragment$b(com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment p1, int p2, com.yunke.home.model.vo.ChooseAudioLibraryVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.a).getItemCount() != 1) {
            com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.P(this.a).h(Long.parseLong(this.c.getVideo().getId()), this.c.getVideo().getUrl());
        return;
    }
}
