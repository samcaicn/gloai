package com.yunke.helper.ui;
public class WechatVersionSupportActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.GridView a;
    private android.widget.GridView b;
    private android.widget.BaseAdapter c;
    private android.widget.BaseAdapter d;
    private String[] e;
    private String[] f;
    private java.util.ArrayList g;
    private java.util.ArrayList h;

    public WechatVersionSupportActivity()
    {
        com.yunke.helper.ui.WechatVersionSupportActivity v0_1 = ;
String v3 = "8.0.42";
        String v5 = "8.0.40";
        String v7 = "8.0.37";
        String v9 = "8.0.34";
        String v11 = "8.0.32";
        String v13 = "8.0.30";
        String v15 = "8.0.27";
        String v17 = "8.0.24";
        String v19 = "8.0.22";
        String v21 = "8.0.20";
        String v23 = "8.0.18";
        String v25 = "8.0.15";
        String v27 = "8.0.11";
        String v29 = "8.0.9";
        String v31 = "8.0.6";
        String v33 = "8.0.2";
        v0_1.e = new String[] {"8.0.44", "8.0.0"});
        String v4 = "4.0.10";
        String v6 = "4.0.3";
        v0_1.f = new String[] {"4.1.13", "4.0.3"});
        return;
    }

    private void J()
    {
        com.yunke.helper.ui.WechatVersionSupportActivity$2 v0_1 = new java.util.ArrayList();
        this.g = v0_1;
        v0_1.addAll(java.util.Arrays.asList(this.e));
        this.a = ((android.widget.GridView) this.findViewById(2131363255));
        com.yunke.helper.ui.WechatVersionSupportActivity$2 v0_4 = new com.yunke.helper.ui.WechatVersionSupportActivity$1(this, this.g, 2131559741);
        this.c = v0_4;
        this.a.setAdapter(v0_4);
        com.yunke.helper.ui.WechatVersionSupportActivity$2 v0_6 = new java.util.ArrayList();
        this.h = v0_6;
        v0_6.addAll(java.util.Arrays.asList(this.f));
        this.b = ((android.widget.GridView) this.findViewById(2131363256));
        com.yunke.helper.ui.WechatVersionSupportActivity$2 v0_11 = new com.yunke.helper.ui.WechatVersionSupportActivity$2(this, this.h, 2131559741);
        this.d = v0_11;
        this.b.setAdapter(v0_11);
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "适配版本");
        this.J();
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558704;
    }
}
