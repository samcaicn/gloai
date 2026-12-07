package com.yunke.helper.ui;
public class WindowSelectCustomerLable extends android.widget.FrameLayout implements android.view.View$OnClickListener, com.yunke.helper.ui.CustomerLableContainer$OnItemClickListener {
    private android.view.View a;
    private com.liuguangqiang.swipeback.SwipeBackLayout b;
    private android.view.View c;
    private android.view.View d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private int g;
    private com.yunke.helper.ui.CustomerLableContainer h;
    private String i;
    private String j;
    private String k;
    private android.view.View l;

    public WindowSelectCustomerLable(android.content.Context p1)
    {
        super(p1);
        super.j(p1);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowSelectCustomerLable p1)
    {
        p1.setVisibility(0);
        return;
    }

    public static synthetic boolean c(com.yunke.helper.ui.WindowSelectCustomerLable p3, String p4, String p5, android.view.MenuItem p6)
    {
        String v0_2 = p3.h.getSelectedLables();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        String v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            v1_1.add(((com.yunke.common.net.entity.CustomerLableEntity) v0_3.next()).getTag());
        }
        p3.l();
        if (!android.text.TextUtils.equals(p4, p6.getTitle())) {
            if (android.text.TextUtils.equals(p5, p6.getTitle())) {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
                com.yunke.helper.ui.FloatWindowUtils.Q().R(" function_contact_info");
                com.yunke.helper.task.m4.K4(v1_1, 1);
            }
            return 1;
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
            com.yunke.helper.ui.FloatWindowUtils.Q().R(" function_contact_info");
            com.yunke.helper.task.m4.K4(v1_1, 0);
            return 1;
        }
    }

    public static synthetic boolean d(android.view.View p0, android.view.DragEvent p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
        return 0;
    }

    public static synthetic void e(com.yunke.helper.ui.WindowSelectCustomerLable p2, android.content.Context p3, android.view.View p4)
    {
        p2.getClass();
        android.widget.PopupMenu v4_1 = new android.widget.PopupMenu(p3, p2.l, 8388613);
        v4_1.getMenu().add("仅添加(保留微信原有)");
        v4_1.getMenu().add("完全同步(删除微信原有)");
        v4_1.setOnMenuItemClickListener(new com.yunke.helper.ui.aa(p2, "仅添加(保留微信原有)", "完全同步(删除微信原有)"));
        v4_1.show();
        return;
    }

    public static synthetic void f(android.content.Context p1, android.view.View p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_select_customer_label", p1);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.CustomerLableContainer g(com.yunke.helper.ui.WindowSelectCustomerLable p0)
    {
        return p0.h;
    }

    static bridge synthetic android.view.View h(com.yunke.helper.ui.WindowSelectCustomerLable p0)
    {
        return p0.a;
    }

    static synthetic void i(com.yunke.helper.ui.WindowSelectCustomerLable p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void j(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560551, this);
        this.g = (com.yunke.helper.ui.DpUtil.b(this.getContext()) - com.yunke.helper.ui.DpUtil.a(p3, 70));
        this.h = new com.yunke.helper.ui.CustomerLableContainer(p3);
        ((android.widget.FrameLayout) this.findViewById(2131363202)).addView(this.h);
        this.h.setItemClickListener(this);
        android.view.View v0_10 = ((android.widget.TextView) this.findViewById(2131365789));
        this.f = v0_10;
        v0_10.setOnClickListener(this);
        android.view.View v0_13 = ((android.widget.TextView) this.findViewById(2131365199));
        this.e = v0_13;
        v0_13.setOnClickListener(this);
        android.view.View v0_15 = this.findViewById(2131364363);
        this.a = v0_15;
        v0_15.setOnClickListener(new com.yunke.helper.ui.x9(p3));
        android.view.View v0_17 = this.findViewById(2131364013);
        this.l = v0_17;
        v0_17.setOnClickListener(new com.yunke.helper.ui.y9(this, p3));
        this.b = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.d = this.findViewById(2131363933);
        this.b.setOnSwipeBackListener(new com.yunke.helper.ui.WindowSelectCustomerLable$1(this));
        this.b.setOnLayoutDismissListener(new com.yunke.helper.ui.z9());
        com.liuguangqiang.swipeback.SwipeBackLayout v3_10 = ((android.view.ViewGroup$MarginLayoutParams) this.b.getLayoutParams());
        android.view.View v0_24 = this.g;
        v3_10.topMargin = v0_24;
        v3_10.height = v0_24;
        this.b.setLayoutParams(v3_10);
        this.b.setScrollChild(this.findViewById(2131364731));
        return;
    }

    private void l()
    {
        retrofit2.Call v0_2 = this.h.getSelectedLables();
        com.yunke.helper.ui.WindowSelectCustomerLable$2 v1_7 = new java.util.ArrayList();
        retrofit2.Call v0_4 = v0_2.iterator();
        while (v0_4.hasNext()) {
            v1_7.add(((com.yunke.common.net.entity.CustomerLableEntity) v0_4.next()).getId());
        }
        com.yunke.common.net.d.with().u(new com.yunke.common.net.request.SetCustomerLableBody().tagIds(v1_7).wechatAlias(this.j).customerWechatAlias(this.k).setAppType(1)).enqueue(new com.yunke.helper.ui.WindowSelectCustomerLable$2(this));
        return;
    }

    public void a(boolean p2)
    {
        this.f.setEnabled(p2);
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
            return 1;
        }
    }

    public void k(String p1, String p2, String p3, java.util.List p4)
    {
        this.i = p3;
        this.j = p2;
        this.k = p1;
        this.f.setEnabled((p4.isEmpty() ^ 1));
        com.yunke.common.net.d.with().C().enqueue(new com.yunke.helper.ui.WindowSelectCustomerLable$4(this, p3, p4));
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.ba(this), 200);
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.FloatWindowUtils v3_1 = p3.getId();
        if (v3_1 == 2131365199) {
            com.yunke.helper.ui.FloatWindowUtils v3_9 = this.h.getSelectedLables();
            String v0_11 = new java.util.ArrayList();
            com.yunke.helper.ui.FloatWindowUtils v3_2 = v3_9.iterator();
            while (v3_2.hasNext()) {
                v0_11.add(((com.yunke.common.net.entity.CustomerLableEntity) v3_2.next()).getId());
            }
            com.yunke.common.net.d.with().u(new com.yunke.common.net.request.SetCustomerLableBody().tagIds(v0_11).wechatAlias(this.j).customerWechatAlias(this.k).setAppType(1)).enqueue(new com.yunke.helper.ui.WindowSelectCustomerLable$5(this));
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
            return;
        } else {
            if (v3_1 == 2131365789) {
                this.h.a();
                this.f.setEnabled(0);
                return;
            } else {
                return;
            }
        }
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onHideThisWindow(com.yunke.common.event.HideQuickAnswerWindowEvent p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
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
        v0_5.addListener(new com.yunke.helper.ui.WindowSelectCustomerLable$3(this, p5));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_5);
        android.view.View v0_3 = ((android.view.ViewGroup$MarginLayoutParams) this.b.getLayoutParams());
        if (p5 != 0) {
            v1_0 = this.g;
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
