package com.yunke.helper.ui;
public class WxCustomerGenjinInfo extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private com.yunke.common.net.request.QueryGenjinBody A;
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.LinearLayout c;
    private android.widget.TextView d;
    private android.widget.LinearLayout e;
    private android.widget.TextView f;
    private android.widget.LinearLayout g;
    private android.widget.TextView h;
    private android.widget.LinearLayout i;
    private android.widget.TextView j;
    private android.widget.TextView k;
    private android.widget.LinearLayout l;
    private android.widget.LinearLayout m;
    private android.widget.LinearLayout n;
    private android.widget.LinearLayout o;
    private android.widget.LinearLayout p;
    private android.widget.TextView q;
    private android.widget.TextView r;
    private String s;
    private com.yunke.common.net.entity.GenjinEntity t;
    private androidx.recyclerview.widget.RecyclerView u;
    private com.yunke.helper.ui.TimeLineBaseRecyclerAdapter v;
    private com.zhy.view.flowlayout.TagFlowLayout w;
    private com.zhy.view.flowlayout.b x;
    private String y;
    private String z;

    public WxCustomerGenjinInfo(android.content.Context p1)
    {
        super(p1);
        super.u(p1);
        return;
    }

    static bridge synthetic com.zhy.view.flowlayout.TagFlowLayout a(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.w;
    }

    static bridge synthetic android.widget.LinearLayout b(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.o;
    }

    static bridge synthetic android.widget.LinearLayout c(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.m;
    }

    static bridge synthetic com.yunke.helper.ui.TimeLineBaseRecyclerAdapter d(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.v;
    }

    static bridge synthetic com.zhy.view.flowlayout.b e(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.x;
    }

    static bridge synthetic android.widget.LinearLayout f(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.LinearLayout g(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.LinearLayout h(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.LinearLayout i(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.LinearLayout j(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView k(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView l(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.TextView m(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView n(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.TextView o(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.TextView p(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView q(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.r;
    }

    static bridge synthetic android.widget.TextView r(com.yunke.helper.ui.WxCustomerGenjinInfo p0)
    {
        return p0.k;
    }

    static bridge synthetic void s(com.yunke.helper.ui.WxCustomerGenjinInfo p0, com.zhy.view.flowlayout.b p1)
    {
        p0.x = p1;
        return;
    }

    static bridge synthetic void t(com.yunke.helper.ui.WxCustomerGenjinInfo p0, com.yunke.common.net.entity.GenjinEntity p1)
    {
        p0.t = p1;
        return;
    }

    public void onCheckedChange(com.yunke.common.net.entity.SaleProgressEntity p3)
    {
        int v1_2;
        if (!android.text.TextUtils.isEmpty(p3.getName())) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        this.a.setVisibility(v1_2);
        this.a.setText(p3.getName());
        return;
    }

    public void onClick(android.view.View p5)
    {
        switch (p5.getId()) {
            case 2131363954:
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_select_customer_label", this.getContext());
                com.yunke.helper.ui.WindowSelectCustomerLable v5_15 = com.yhao.floatwindow.d.g("fl_window_select_customer_label");
                if (v5_15 == null) {
                } else {
                    java.util.List v0_10 = new java.util.ArrayList();
                    java.util.Iterator v1_8 = this.t;
                    if ((v1_8 != null) && (v1_8.getCutomerTags() != null)) {
                        java.util.Iterator v1_12 = this.t.getCutomerTags().iterator();
                        while (v1_12.hasNext()) {
                            v0_10.add(((com.yunke.common.net.entity.CustomerLableEntity) v1_12.next()).getId());
                        }
                    }
                    ((com.yunke.helper.ui.WindowSelectCustomerLable) v5_15.c()).k(this.z, this.y, this.s, v0_10);
                }
                break;
            case 2131363994:
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_multi_genjin", this.getContext());
                com.yunke.helper.ui.WindowSelectCustomerLable v5_11 = com.yhao.floatwindow.d.g("fl_window_multi_genjin");
                if (v5_11 == null) {
                } else {
                    java.util.List v0_5;
                    com.yunke.helper.ui.WindowSelectCustomerLable v5_13 = ((com.yunke.helper.ui.WindowMutiGenjin) v5_11.c());
                    java.util.List v0_4 = this.t;
                    if (v0_4 != null) {
                        v0_5 = v0_4.getSaleList();
                    } else {
                        v0_5 = new java.util.ArrayList();
                    }
                    v5_13.g(v0_5);
                    return;
                }
            case 2131364005:
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_select_sale_label", this.getContext());
                com.yunke.helper.ui.WindowSelectCustomerLable v5_6 = com.yhao.floatwindow.d.g("fl_window_select_sale_label");
                if (v5_6 == null) {
                } else {
                    ((com.yunke.helper.ui.WindowSelectSaleLable) v5_6.c()).h(this.s, this.b.getText());
                    return;
                }
            case 2131364006:
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_select_sale_progress", this.getContext());
                com.yunke.helper.ui.WindowSelectCustomerLable v5_2 = com.yhao.floatwindow.d.g("fl_window_select_sale_progress");
                if (v5_2 == null) {
                } else {
                    ((com.yunke.helper.ui.WindowSelectSaleProgress) v5_2.c()).h(this.s, this.a.getText());
                    return;
                }
            default:
        }
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onLableCheckedChange(com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean p3)
    {
        int v1_2;
        if (!android.text.TextUtils.isEmpty(p3.getTipName())) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        this.b.setVisibility(v1_2);
        this.b.setText(p3.getTipName());
        return;
    }

    public void onRefresh(com.yunke.helper.event.RefreshCustomerGenjinInfoEvent p1)
    {
        this.w(this.A);
        return;
    }

    void u(android.content.Context p3)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.LayoutInflater.from(p3).inflate(2131560522, this);
        this.findViewById(2131364006).setOnClickListener(this);
        this.findViewById(2131364005).setOnClickListener(this);
        this.findViewById(2131363994).setOnClickListener(this);
        this.findViewById(2131363954).setOnClickListener(this);
        this.r = ((android.widget.TextView) this.findViewById(2131365264));
        this.k = ((android.widget.TextView) this.findViewById(2131365587));
        this.m = ((android.widget.LinearLayout) this.findViewById(2131364018));
        this.n = ((android.widget.LinearLayout) this.findViewById(2131363965));
        this.o = ((android.widget.LinearLayout) this.findViewById(2131363938));
        this.p = ((android.widget.LinearLayout) this.findViewById(2131363994));
        this.a = ((android.widget.TextView) this.findViewById(2131365812));
        this.b = ((android.widget.TextView) this.findViewById(2131365810));
        this.c = ((android.widget.LinearLayout) this.findViewById(2131363966));
        this.d = ((android.widget.TextView) this.findViewById(2131365369));
        this.e = ((android.widget.LinearLayout) this.findViewById(2131363946));
        this.f = ((android.widget.TextView) this.findViewById(2131365138));
        this.g = ((android.widget.LinearLayout) this.findViewById(2131364032));
        this.h = ((android.widget.TextView) this.findViewById(2131366209));
        this.i = ((android.widget.LinearLayout) this.findViewById(2131363985));
        this.j = ((android.widget.TextView) this.findViewById(2131365464));
        this.l = ((android.widget.LinearLayout) this.findViewById(2131363968));
        this.q = ((android.widget.TextView) this.findViewById(2131365391));
        this.u = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364440));
        this.w = ((com.zhy.view.flowlayout.TagFlowLayout) this.findViewById(2131363199));
        this.u.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p3));
        com.yunke.helper.ui.WxCustomerGenjinInfo$1 v0_17 = new com.yunke.helper.ui.WxCustomerGenjinInfo$1(this, p3, p3);
        this.v = v0_17;
        this.u.setAdapter(v0_17);
        return;
    }

    public void v()
    {
        return;
    }

    public void w(com.yunke.common.net.request.QueryGenjinBody p3)
    {
        this.A = p3;
        this.s = p3.getCustomerId();
        this.y = p3.getSaleAlie();
        this.z = p3.getCustomerAlie();
        this.m.setVisibility(8);
        com.yunke.common.net.d.with().I(p3).enqueue(new com.yunke.helper.ui.WxCustomerGenjinInfo$2(this));
        com.yunke.common.net.d.with().l(this.s).enqueue(new com.yunke.helper.ui.WxCustomerGenjinInfo$3(this));
        return;
    }
}
