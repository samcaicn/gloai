package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoByGroupFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.vo.ChooseVideoLibraryVO a;
    public final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment b;
    public final synthetic int c;

    public LocalVideoByGroupFragment$a(com.yunke.home.model.vo.ChooseVideoLibraryVO p1, com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.getVideo().setName(p3);
        com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.O(this.b).n(Integer.parseInt(this.a.getVideo().getId()), p3);
        return;
    }
}
