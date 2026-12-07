package com.yunke.home.ui.main.mine;
public final class MineFragment$initView$12$a implements com.yunke.home.ui.main.mine.SetPlayTypeDialog$a {
    public final synthetic com.yunke.home.ui.main.mine.MineFragment a;

    public MineFragment$initView$12$a(com.yunke.home.ui.main.mine.MineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(boolean p2)
    {
        String v0;
        if (p2 != 0) {
            v0 = "本地播放";
        } else {
            v0 = "在线播放";
        }
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.a.getVb()).tvPushTypeValue.setText(v0);
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().setPlayOnline((p2 ^ 1));
        return;
    }
}
