package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTypeFragment$a$a implements net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b {
    public final synthetic android.widget.TextView a;
    public final synthetic android.view.View b;

    public ChooseRemoteInteractionTypeFragment$a$a(android.widget.TextView p1, android.view.View p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p1, int p2)
    {
        this.a.setSelected(0);
        this.b.setBackgroundResource(com.yunke.base.R$color.translate);
        this.a.setTypeface(android.graphics.Typeface.DEFAULT);
        return;
    }

    public void b(int p1, int p2, float p3, boolean p4)
    {
        return;
    }

    public void c(int p1, int p2)
    {
        this.a.setSelected(1);
        this.b.setBackgroundResource(com.yunke.home.R$drawable.bg_ff_5);
        this.a.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        return;
    }

    public void d(int p1, int p2, float p3, boolean p4)
    {
        return;
    }
}
