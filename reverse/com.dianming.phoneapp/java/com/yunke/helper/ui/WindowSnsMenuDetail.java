package com.yunke.helper.ui;
public class WindowSnsMenuDetail extends android.widget.FrameLayout {
    private android.view.View a;

    public WindowSnsMenuDetail(android.content.Context p1)
    {
        super(p1);
        super.e(p1);
        return;
    }

    public static synthetic void a(android.view.View p4)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().D0();
        com.yunke.helper.ui.FloatWindowUtil.Q().Z("function_sns_menu_detail");
        com.yunke.helper.task.m4.M3(0, 30, 1, "1", "");
        return;
    }

    public static synthetic void b(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().Z("function_sns_menu_detail");
        return;
    }

    public static synthetic void c(android.content.Context p1, android.view.View p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("function_auto_comment_function_detail", p1);
        com.yunke.helper.ui.FloatWindowUtil.Q().Z("function_sns_menu_detail");
        return;
    }

    static synthetic void d(com.yunke.helper.ui.WindowSnsMenuDetail p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void e(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560535, this);
        this.a = this.findViewById(2131364356);
        this.findViewById(2131363935).setOnClickListener(new com.yunke.helper.ui.ia(p3));
        this.findViewById(2131363937).setOnClickListener(new com.yunke.helper.ui.ja());
        this.setOnClickListener(new com.yunke.helper.ui.ka());
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    public void setVisibility(int p6)
    {
        if (p6 != null) {
            android.view.animation.Animation v2_4 = android.view.animation.AnimationUtils.loadAnimation(this.getContext(), 2130772006);
            android.view.animation.Animation v3_0 = android.view.animation.AnimationUtils.loadAnimation(this.getContext(), 2130772007);
            v3_0.setAnimationListener(new com.yunke.helper.ui.WindowSnsMenuDetail$1(this, p6));
            this.a.startAnimation(v3_0);
            this.findViewById(2131363935).startAnimation(v2_4);
            this.findViewById(2131363937).startAnimation(v2_4);
            return;
        } else {
            super.setVisibility(p6);
            android.view.View v6_5 = android.view.animation.AnimationUtils.loadAnimation(this.getContext(), 2130772005);
            android.view.animation.Animation v2_2 = android.view.animation.AnimationUtils.loadAnimation(this.getContext(), 2130772004);
            v2_2.setStartOffset(((long) this.getResources().getInteger(2131427335)));
            this.findViewById(2131363935).startAnimation(v2_2);
            this.findViewById(2131363937).startAnimation(v2_2);
            this.a.startAnimation(v6_5);
            return;
        }
    }
}
