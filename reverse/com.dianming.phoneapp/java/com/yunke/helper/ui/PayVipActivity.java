package com.yunke.helper.ui;
public class PayVipActivity extends com.yunke.view.YunkeBaseActivity {
    private android.widget.Button a;
    private com.yunke.view.TitlebarUI b;
    private android.widget.TextView c;
    private com.yunke.helper.ui.VipListView d;
    private com.yunke.common.net.entity.VipInfoEntity e;

    public PayVipActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.PayVipActivity p6, com.yunke.common.net.entity.VipProductEntity p7)
    {
        String v7_3;
        p6.getClass();
        if ((p7.getFee() % 100) != 0) {
            v7_3 = String.valueOf((((float) p7.getFee()) / 1120403456));
        } else {
            v7_3 = String.valueOf((p7.getFee() / 100));
        }
        p6.c.setText(String.format("¥%s", new Object[] {v7_3})));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.PayVipActivity p0, android.view.View p1)
    {
        p0.O();
        return;
    }

    static bridge synthetic void L(com.yunke.helper.ui.PayVipActivity p0, String p1)
    {
        p0.N(p1);
        return;
    }

    private void M()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.PayVipActivity$4(this));
        return;
    }

    private void N(String p3)
    {
        com.yunke.common.net.d.with().z0(new com.yunke.common.net.request.OrderBody().orderId(p3)).enqueue(new com.yunke.helper.ui.PayVipActivity$3(this));
        return;
    }

    private void O()
    {
        retrofit2.Call v0_4 = this.d.getSelectedVipProduct();
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            com.yunke.common.utils.f.c(this);
            com.yunke.common.net.d.with().m1(new com.yunke.common.net.request.SimpleBody().id(v0_4)).enqueue(new com.yunke.helper.ui.PayVipActivity$2(this));
            return;
        } else {
            com.yunke.helper.util.f.a("请选择一款会员");
            return;
        }
    }

    private void P(java.util.List p3)
    {
        int v1_1;
        com.yunke.helper.ui.VipListView v0 = this.d;
        int v1_0 = this.e;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getVipType();
        }
        v0.b(p3, v1_1);
        return;
    }

    public static void Q(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.PayVipActivity));
        return;
    }

    public static void R(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.PayVipActivity));
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "会员支付");
        this.c = ((android.widget.TextView) this.findViewById(2131365549));
        this.a = ((android.widget.Button) this.findViewById(2131361993));
        this.d = ((com.yunke.helper.ui.VipListView) this.findViewById(2131366356));
        this.a.setOnClickListener(new com.yunke.helper.ui.l5(this));
        this.d.setSpriteSelectListener(new com.yunke.helper.ui.m5(this));
        android.widget.Button v0_13 = com.yunke.common.utils.b0.h("key_vip_info", "");
        if (!android.text.TextUtils.isEmpty(v0_13)) {
            android.widget.Button v0_15 = ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v0_13, com.yunke.common.net.entity.VipInfoEntity));
            this.e = v0_15;
            if (("1".equals(v0_15.getIsVip())) && (android.text.TextUtils.isEmpty(this.e.getVipType()))) {
                this.findViewById(2131364355).setSelected(1);
                this.d.a();
                this.a.setEnabled(0);
            }
        }
        android.widget.Button v0_28 = com.yunke.common.utils.b0.h("key_vip_product_list", "");
        if (!android.text.TextUtils.isEmpty(v0_28)) {
            this.P(((java.util.List) new com.google.gson.Gson().fromJson(v0_28, new com.yunke.helper.ui.PayVipActivity$1(this).getType())));
        }
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onPayOver(com.yunke.helper.event.OnPayOverEvent p1)
    {
        com.yunke.common.utils.f.a();
        this.M();
        if (p1.isSuccess()) {
            this.finish();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558625;
    }
}
