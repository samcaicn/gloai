package com.yunke.helper.ui;
public class WindowSelectSaleLable extends android.widget.FrameLayout {
    private android.view.View a;
    private com.liuguangqiang.swipeback.SwipeBackLayout b;
    private android.view.View c;
    private android.view.View d;
    private int e;
    private com.yunke.helper.ui.YixiangLableContainer f;

    public WindowSelectSaleLable(android.content.Context p1)
    {
        super(p1);
        super.g(p1);
        return;
    }

    public static synthetic void a(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_label");
        return;
    }

    public static synthetic boolean b(android.view.View p0, android.view.DragEvent p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_label");
        return 0;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowSelectSaleLable p1)
    {
        p1.setVisibility(0);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.YixiangLableContainer d(com.yunke.helper.ui.WindowSelectSaleLable p0)
    {
        return p0.f;
    }

    static bridge synthetic android.view.View e(com.yunke.helper.ui.WindowSelectSaleLable p0)
    {
        return p0.a;
    }

    static synthetic void f(com.yunke.helper.ui.WindowSelectSaleLable p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void g(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560552, this);
        this.e = (com.yunke.helper.ui.DpUtil.b(this.getContext()) - com.yunke.helper.ui.DpUtil.a(p3, 70));
        this.f = new com.yunke.helper.ui.YixiangLableContainer(p3);
        ((android.widget.FrameLayout) this.findViewById(2131363202)).addView(this.f);
        com.liuguangqiang.swipeback.SwipeBackLayout v3_5 = this.findViewById(2131364363);
        this.a = v3_5;
        v3_5.setOnClickListener(new com.yunke.helper.ui.da());
        this.b = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.d = this.findViewById(2131363933);
        this.b.setOnSwipeBackListener(new com.yunke.helper.ui.WindowSelectSaleLable$1(this));
        this.b.setOnLayoutDismissListener(new com.yunke.helper.ui.ea());
        com.liuguangqiang.swipeback.SwipeBackLayout v3_15 = ((android.view.ViewGroup$MarginLayoutParams) this.b.getLayoutParams());
        android.view.View v0_12 = this.e;
        v3_15.topMargin = v0_12;
        v3_15.height = v0_12;
        this.b.setLayoutParams(v3_15);
        this.b.setScrollChild(this.findViewById(2131364731));
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_label");
            return 1;
        }
    }

    public void h(String p3, CharSequence p4)
    {
        com.yunke.common.net.d.with().P0().enqueue(new com.yunke.helper.ui.WindowSelectSaleLable$3(this, p3, p4));
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.ca(this), 200);
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onHideThisWindow(com.yunke.common.event.HideQuickAnswerWindowEvent p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_label");
        return;
    }

    public void setVisibility(int p5)
    {
        if (p5 == 0) {
            super.setVisibility(p5);
        }
        android.view.View v0_5 = new android.transition.AutoTransition();
        int v1_0 = 0;
        v0_5.setOrdering(0);
        if (p5 == 4) {
            v0_5.setDuration(200);
        }
        v0_5.setInterpolator(new android.view.animation.DecelerateInterpolator());
        v0_5.addListener(new com.yunke.helper.ui.WindowSelectSaleLable$2(this, p5));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_5);
        android.view.View v0_3 = ((android.view.ViewGroup$MarginLayoutParams) this.b.getLayoutParams());
        if (p5 != 0) {
            v1_0 = this.e;
        }
        v0_3.topMargin = v1_0;
        this.b.setLayoutParams(v0_3);
        if (p5 == 0) {
            this.a.setAlpha(1065353216);
        }
        this.a.setVisibility(p5);
        return;
    }
}
