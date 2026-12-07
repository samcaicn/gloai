package com.yunke.helper.ui.window;
public class WindowWxCustomerSelectLableInfo extends android.widget.FrameLayout implements android.view.View$OnClickListener, com.yunke.helper.ui.CustomerLableContainer$OnItemClickListener {
    private com.yunke.helper.ui.CustomerLableContainer a;
    private com.yunke.common.net.request.WxCustomerBody b;
    private String c;
    private android.widget.RadioGroup d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private java.util.List g;
    private java.util.List h;
    private java.util.List i;
    private int j;
    private android.widget.RadioGroup$OnCheckedChangeListener k;

    public WindowWxCustomerSelectLableInfo(android.content.Context p2)
    {
        super(p2);
        super.g = new java.util.ArrayList();
        super.h = new java.util.ArrayList();
        super.i = new java.util.ArrayList();
        super.j = 0;
        super.k = new com.yunke.helper.ui.window.a(super);
        super.c(p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo p0, android.widget.RadioGroup p1, int p2)
    {
        if (p2 != 2131364316) {
            p0.j = 0;
            return;
        } else {
            p0.j = 1;
            return;
        }
    }

    private void c(android.content.Context p7)
    {
        android.view.LayoutInflater.from(p7).inflate(2131560523, this);
        this.a = new com.yunke.helper.ui.CustomerLableContainer(p7);
        this.d = ((android.widget.RadioGroup) this.findViewById(2131364334));
        this.e = ((android.widget.TextView) this.findViewById(2131365789));
        this.f = ((android.widget.TextView) this.findViewById(2131365199));
        ((android.widget.FrameLayout) this.findViewById(2131363202)).addView(this.a);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.d.setOnCheckedChangeListener(this.k);
        this.a.setItemClickListener(this);
        new com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo$1(this, 30000, 1000).start();
        return;
    }

    private void f()
    {
        java.util.Iterator v0_1 = this.a.getSelectedLables();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        this.h.clear();
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            com.yunke.common.net.entity.CustomerLableEntity v2_2 = ((com.yunke.common.net.entity.CustomerLableEntity) v0_2.next());
            v1_1.add(v2_2.getId());
            this.h.add(v2_2);
        }
        return;
    }

    private void g()
    {
        com.yunke.util.GsonUtils.a.d(this.b);
        if (this.b == null) {
            com.yunke.helper.util.f.a("标签保存失败！");
            return;
        } else {
            retrofit2.Call v0_1 = this.a.getSelectedLables();
            com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo$2 v1_2 = new java.util.ArrayList();
            retrofit2.Call v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                v1_2.add(((com.yunke.common.net.entity.CustomerLableEntity) v0_2.next()).getId());
            }
            com.yunke.common.net.d.with().u(new com.yunke.common.net.request.SetCustomerLableBody().tagIds(v1_2).wechatAlias(this.b.getWechatAlias()).customerWechatAlias(this.b.getCustomerWechatAlias()).setAppType(1)).enqueue(new com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo$2(this));
            return;
        }
    }

    public void a(boolean p2)
    {
        this.e.setEnabled(p2);
        this.f();
        return;
    }

    public boolean d()
    {
        if (this.b != null) {
            return 0;
        } else {
            return 1;
        }
    }

    public void e(com.yunke.common.net.request.WxCustomerBody p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        this.b = p2;
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        return;
    }

    public void onClick(android.view.View p4)
    {
        int v4_1 = p4.getId();
        if (v4_1 == 2131365199) {
            this.g();
            int v4_9 = this.a.getSelectedLables();
            java.util.ArrayList v0_0 = new java.util.ArrayList();
            int v4_2 = v4_9.iterator();
            while (v4_2.hasNext()) {
                v0_0.add(((com.yunke.common.net.entity.CustomerLableEntity) v4_2.next()).getTag());
            }
            com.yunke.helper.ui.FloatWindowUtils.Q().R(" function_contact_info");
            if (this.j != 0) {
                com.yunke.helper.task.m4.K4(v0_0, 0);
                return;
            } else {
                com.yunke.helper.task.m4.K4(v0_0, 1);
                return;
            }
        } else {
            if (v4_1 == 2131365789) {
                this.a.a();
                this.e.setEnabled(0);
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

    public void onGetLabels(java.util.List p4)
    {
        com.yunke.util.GsonUtils.a.d(p4);
        if (p4 != null) {
            this.g.clear();
            this.g.addAll(p4);
            this.a.b(this.g, "WXZ-F2786626EF874C90B4A5DD887ECBEB32", new java.util.ArrayList());
        }
        return;
    }

    public void onGetWeChatBody(com.yunke.common.net.request.WxCustomerBody p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        this.b = p2;
        return;
    }

    public void onSelectedLabels(com.yunke.helper.event.WxCustomerLabels p5)
    {
        com.yunke.helper.ui.CustomerLableContainer v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p5);
        java.util.List v2_1 = new StringBuilder();
        v2_1.append("-----获取客户标签资料---");
        v2_1.append(v0_0.d(p5));
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        if ((p5.getCutomerTags() != null) && (p5.getCutomerTags().size() > 0)) {
            this.h.clear();
            this.i.clear();
            this.e.setEnabled((this.i.isEmpty() ^ 1));
            this.h.addAll(p5.getCutomerTags());
            if (p5.getCutomerTags().size() > 0) {
                com.yunke.helper.ui.CustomerLableContainer v0_12 = p5.getCutomerTags().iterator();
                while (v0_12.hasNext()) {
                    this.i.add(((com.yunke.common.net.entity.CustomerLableEntity) v0_12.next()).getId());
                }
                this.a.b(this.g, p5.getCustomerId(), this.i);
            }
        }
        return;
    }
}
