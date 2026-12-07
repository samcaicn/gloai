package com.yunke.helper.ui;
public class WindowToast extends android.widget.FrameLayout {
    private static final long e = 4000;
    private static final long f = 1000;
    private android.view.View a;
    private android.widget.TextView b;
    private String c;
    private android.os.CountDownTimer d;

    public WindowToast(android.content.Context p1)
    {
        super(p1);
        super.h(p1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.WindowToast p0, android.view.View p1)
    {
        p0.g();
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_toast");
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowToast p0, android.view.View p1)
    {
        p0.g();
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_toast");
        return;
    }

    static bridge synthetic String c(com.yunke.helper.ui.WindowToast p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.TextView d(com.yunke.helper.ui.WindowToast p0)
    {
        return p0.b;
    }

    static bridge synthetic void e(com.yunke.helper.ui.WindowToast p0)
    {
        p0.g();
        return;
    }

    static synthetic void f(com.yunke.helper.ui.WindowToast p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void g()
    {
        android.widget.TextView v0_0 = this.d;
        if (v0_0 != null) {
            v0_0.cancel();
            this.d = 0;
        }
        android.widget.TextView v0_2 = this.b;
        if (v0_2 != null) {
            String v1 = this.c;
            if (v1 != null) {
                v0_2.setText(v1);
            }
        }
        return;
    }

    private void h(android.content.Context p4)
    {
        android.view.LayoutInflater.from(p4).inflate(2131560562, this);
        this.a = this.findViewById(2131364356);
        android.widget.TextView v0_2 = ((android.widget.TextView) this.findViewById(2131365801));
        this.b = v0_2;
        this.c = v0_2.getText().toString();
        this.b.setOnClickListener(new com.yunke.helper.ui.la(this));
        this.findViewById(2131365649).setOnClickListener(new com.yunke.helper.ui.ma(this));
        this.findViewById(2131365769).setOnClickListener(new com.yunke.helper.ui.WindowToast$1(this));
        this.findViewById(2131365468).setOnClickListener(new com.yunke.helper.ui.WindowToast$2(this, ((android.widget.TextView) this.findViewById(2131365517)), p4));
        return;
    }

    private void i()
    {
        this.g();
        android.os.CountDownTimer v0_0 = this.b;
        if ((v0_0 != null) && (v0_0.getVisibility() == 0)) {
            this.d = new com.yunke.helper.ui.WindowToast$4(this, 4000, 1000).start();
        }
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
        super.onDetachedFromWindow();
        this.g();
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 != null) {
            this.g();
        } else {
            super.setVisibility(p3);
            this.i();
        }
        com.yunke.helper.ui.WindowToast$3 v1_2;
        android.view.animation.Animation v0_1 = this.getContext();
        if (p3 != null) {
            v1_2 = 2130772006;
        } else {
            v1_2 = 2130772004;
        }
        android.view.animation.Animation v0_0 = android.view.animation.AnimationUtils.loadAnimation(v0_1, v1_2);
        v0_0.setAnimationListener(new com.yunke.helper.ui.WindowToast$3(this, p3));
        this.a.startAnimation(v0_0);
        return;
    }
}
