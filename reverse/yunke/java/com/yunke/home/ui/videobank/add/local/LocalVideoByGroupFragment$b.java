package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoByGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.vo.ChooseVideoLibraryVO c;

    public LocalVideoByGroupFragment$b(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p1, int p2, com.yunke.home.model.vo.ChooseVideoLibraryVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.a).getItemCount() != 1) {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.O(this.a).f(Integer.parseInt(this.c.getVideo().getId()), this.c.getVideo().getUrl());
        return;
    }
}
