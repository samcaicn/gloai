package com.yunke.helper.ui;
public class WindowNewTaskDeletePhones extends android.widget.FrameLayout {
    private android.view.View a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private java.util.List d;
    private android.os.Handler e;

    public WindowNewTaskDeletePhones(android.content.Context p2)
    {
        super(p2);
        super.d = new java.util.ArrayList();
        super.e = new android.os.Handler();
        super.f(p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.WindowNewTaskDeletePhones p0, android.view.View p1)
    {
        p0.e();
        return;
    }

    static bridge synthetic java.util.List b(com.yunke.helper.ui.WindowNewTaskDeletePhones p0)
    {
        return p0.d;
    }

    static bridge synthetic void c(com.yunke.helper.ui.WindowNewTaskDeletePhones p0)
    {
        p0.e();
        return;
    }

    static synthetic void d(com.yunke.helper.ui.WindowNewTaskDeletePhones p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void e()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_new_task_delete_phones");
        return;
    }

    private void f(android.content.Context p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.LayoutInflater.from(p2).inflate(2131560546, this);
        this.a = this.findViewById(2131364356);
        this.b = ((android.widget.TextView) this.findViewById(2131365321));
        this.c = ((android.widget.TextView) this.findViewById(2131365322));
        this.setOnClickListener(new com.yunke.helper.ui.u9(this));
        this.b.setOnClickListener(new com.yunke.helper.ui.WindowNewTaskDeletePhones$1(this));
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            this.e();
            return 1;
        }
    }

    public void hideWindowEvent(com.yunke.common.event.HideNewTaskWindowEvent p1)
    {
        this.e();
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public void setVisibility(int p4)
    {
        if (p4 == null) {
            super.setVisibility(p4);
            this.d = ((java.util.List) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("delete_wx_phone", 0), new com.yunke.helper.ui.WindowNewTaskDeletePhones$2(this).getType()));
        }
        com.yunke.helper.ui.WindowNewTaskDeletePhones$3 v1_0;
        android.view.animation.Animation v0_2 = this.getContext();
        if (p4 != null) {
            v1_0 = 2130772006;
        } else {
            v1_0 = 2130772004;
        }
        android.view.animation.Animation v0_4 = android.view.animation.AnimationUtils.loadAnimation(v0_2, v1_0);
        v0_4.setAnimationListener(new com.yunke.helper.ui.WindowNewTaskDeletePhones$3(this, p4));
        this.a.startAnimation(v0_4);
        return;
    }
}
