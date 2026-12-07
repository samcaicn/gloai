package com.yunke.helper.ui;
public class WindowLookVideo extends android.widget.FrameLayout {
    private boolean a;
    private int b;
    private long c;

    public WindowLookVideo(android.content.Context p1)
    {
        super(p1);
        super.c(p1);
        return;
    }

    public static synthetic void a(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_look_video");
        return;
    }

    private void b()
    {
        return;
    }

    private void c(android.content.Context p2)
    {
        android.view.LayoutInflater.from(p2).inflate(2131560543, this);
        this.b();
        this.findViewById(2131363490).setOnClickListener(new com.yunke.helper.ui.q9());
        return;
    }

    private void e()
    {
        return;
    }

    private void f()
    {
        return;
    }

    protected void d()
    {
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    public void setVisibility(int p2)
    {
        if (p2 == 0) {
            this.setAlpha(1065353216);
            this.e();
            this.b();
        }
        super.setVisibility(p2);
        return;
    }
}
