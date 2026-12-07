package com.yunke.helper.ui;
public class WindowSelectSaleProgress extends android.widget.FrameLayout {
    private android.view.View a;
    private com.liuguangqiang.swipeback.SwipeBackLayout b;
    private android.view.View c;
    private android.view.View d;
    private int e;
    private androidx.recyclerview.widget.RecyclerView f;
    private com.yunke.helper.ui.SaleProgressBaseRecyclerAdapter g;

    public WindowSelectSaleProgress(android.content.Context p1)
    {
        super(p1);
        super.g(p1);
        return;
    }

    public static synthetic boolean a(android.view.View p0, android.view.DragEvent p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_progress");
        return 0;
    }

    public static synthetic void b(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_progress");
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowSelectSaleProgress p1)
    {
        p1.setVisibility(0);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.SaleProgressBaseRecyclerAdapter d(com.yunke.helper.ui.WindowSelectSaleProgress p0)
    {
        return p0.g;
    }

    static bridge synthetic android.view.View e(com.yunke.helper.ui.WindowSelectSaleProgress p0)
    {
        return p0.a;
    }

    static synthetic void f(com.yunke.helper.ui.WindowSelectSaleProgress p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void g(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560553, this);
        androidx.recyclerview.widget.RecyclerView v0_19 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.f = v0_19;
        v0_19.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p3));
        androidx.recyclerview.widget.RecyclerView v0_2 = new com.yunke.view.DividerLine(1);
        v0_2.b(1);
        v0_2.a(-1118482);
        this.f.addItemDecoration(v0_2);
        androidx.recyclerview.widget.RecyclerView v0_4 = new com.yunke.helper.ui.WindowSelectSaleProgress$1(this, p3);
        this.g = v0_4;
        this.f.setAdapter(v0_4);
        this.e = (com.yunke.helper.ui.DpUtil.b(this.getContext()) - com.yunke.helper.ui.DpUtil.a(p3, 70));
        com.liuguangqiang.swipeback.SwipeBackLayout v3_3 = this.findViewById(2131364363);
        this.a = v3_3;
        v3_3.setOnClickListener(new com.yunke.helper.ui.fa());
        this.b = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.d = this.findViewById(2131363933);
        this.b.setOnSwipeBackListener(new com.yunke.helper.ui.WindowSelectSaleProgress$2(this));
        this.b.setOnLayoutDismissListener(new com.yunke.helper.ui.ga());
        com.liuguangqiang.swipeback.SwipeBackLayout v3_13 = ((android.view.ViewGroup$MarginLayoutParams) this.b.getLayoutParams());
        androidx.recyclerview.widget.RecyclerView v0_16 = this.e;
        v3_13.topMargin = v0_16;
        v3_13.height = v0_16;
        this.b.setLayoutParams(v3_13);
        this.b.setScrollChild(this.f);
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_progress");
            return 1;
        }
    }

    public void h(String p3, CharSequence p4)
    {
        com.yunke.common.net.d.with().G0().enqueue(new com.yunke.helper.ui.WindowSelectSaleProgress$4(this, p3, p4));
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.ha(this), 200);
        return;
    }

    public void onCheckedChange(com.yunke.common.net.entity.SaleProgressEntity p5)
    {
        java.util.Iterator v0_2 = this.g.b().iterator();
        while (v0_2.hasNext()) {
            int v2_1;
            com.yunke.common.net.entity.SaleProgressEntity v1_1 = ((com.yunke.common.net.entity.SaleProgressEntity) v0_2.next());
            if (v1_1.getId() != p5.getId()) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            v1_1.setChecked(v2_1);
        }
        this.g.notifyDataSetChanged();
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
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_progress");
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
        v0_5.addListener(new com.yunke.helper.ui.WindowSelectSaleProgress$3(this, p5));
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
