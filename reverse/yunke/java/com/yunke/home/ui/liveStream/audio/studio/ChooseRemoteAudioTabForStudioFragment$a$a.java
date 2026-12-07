package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseRemoteAudioTabForStudioFragment$a$a implements net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b {
    public final synthetic android.widget.TextView a;
    public final synthetic android.widget.ImageView b;

    public ChooseRemoteAudioTabForStudioFragment$a$a(android.widget.TextView p1, android.widget.ImageView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p1, int p2)
    {
        this.a.setSelected(0);
        this.b.setVisibility(4);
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
        this.b.setVisibility(0);
        this.a.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        return;
    }

    public void d(int p1, int p2, float p3, boolean p4)
    {
        return;
    }
}
