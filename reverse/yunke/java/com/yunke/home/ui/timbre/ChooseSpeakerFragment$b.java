package com.yunke.home.ui.timbre;
public final class ChooseSpeakerFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.timbre.ChooseSpeakerFragment a;

    public ChooseSpeakerFragment$b(com.yunke.home.ui.timbre.ChooseSpeakerFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p2)
    {
        this.a.requireActivity().setResult(0);
        this.a.requireActivity().finish();
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFragment.D(this.a);
        return;
    }

    public void onTitleClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
