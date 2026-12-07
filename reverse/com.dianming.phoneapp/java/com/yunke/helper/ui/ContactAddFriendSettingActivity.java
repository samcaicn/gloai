package com.yunke.helper.ui;
public class ContactAddFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private int b;
    private android.widget.EditText c;
    private android.widget.Button d;
    private android.widget.TextView e;
    private com.kyleduo.switchbutton.SwitchButton f;
    private int g;
    private android.widget.ImageView h;
    private android.widget.ImageView i;
    private com.yunke.view.TitlebarUI j;
    private com.google.android.material.appbar.AppBarLayout k;
    private com.yunke.helper.ui.navigation.AppBarUi l;
    private android.widget.RelativeLayout m;
    private int n;

    public ContactAddFriendSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.ContactAddFriendSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "通讯录好友", String.valueOf(16));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.ContactAddFriendSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.ContactAddFriendSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic int M(com.yunke.helper.ui.ContactAddFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.ContactAddFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic com.yunke.view.TitlebarUI O(com.yunke.helper.ui.ContactAddFriendSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic void P(com.yunke.helper.ui.ContactAddFriendSettingActivity p0, int p1)
    {
        p0.n = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.ContactAddFriendSettingActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    static bridge synthetic void R(com.yunke.helper.ui.ContactAddFriendSettingActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    private void S(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(16)).enqueue(new com.yunke.helper.ui.ContactAddFriendSettingActivity$2(this, p5, p4));
        return;
    }

    private void T(android.app.Activity p3)
    {
        this.k.addOnOffsetChangedListener(new com.yunke.helper.ui.ContactAddFriendSettingActivity$4(this, p3));
        return;
    }

    private void U()
    {
        this.j.d();
        this.j.a(this, "通讯录好友");
        this.j.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.j.setLeftIvResId(2131232111);
        this.j.setRightText("视频教程");
        this.j.setTitleClickListener(new com.yunke.helper.ui.ContactAddFriendSettingActivity$3(this));
        return;
    }

    public static void V(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.ContactAddFriendSettingActivity));
        return;
    }

    protected void initView()
    {
        this.j = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.k = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.m = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.e = ((android.widget.TextView) this.findViewById(2131362947));
        this.l = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.f = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.a = ((android.widget.TextView) this.findViewById(2131364832));
        this.c = ((android.widget.EditText) this.findViewById(2131363120));
        this.d = ((android.widget.Button) this.findViewById(2131361952));
        this.h = ((android.widget.ImageView) this.findViewById(2131363351));
        this.i = ((android.widget.ImageView) this.findViewById(2131363353));
        this.findViewById(2131364822).setOnClickListener(this);
        this.findViewById(2131364828).setOnClickListener(this);
        this.findViewById(2131364835).setOnClickListener(this);
        this.findViewById(2131364839).setOnClickListener(this);
        this.findViewById(2131364839).setOnClickListener(this);
        this.findViewById(2131364840).setOnClickListener(this);
        this.findViewById(2131364842).setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        android.view.View v0_3 = com.yunke.common.utils.b0.e("key_contact_friends_start_count", 0);
        if (v0_3 > null) {
            android.view.View v0_4 = (v0_3 + 1);
            this.b = v0_4;
            this.a.setText(String.format("从第%s个微信好友开始添加", new Object[] {Integer.valueOf(v0_4)})));
            this.a.setSelected(1);
        }
        android.view.View v0_14;
        this.U();
        this.T(this);
        if (!com.yunke.helper.o0.e()) {
            v0_14 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.h(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_14 = "无限制";
        }
        this.S(this, v0_14);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(16).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.ContactAddFriendSettingActivity$1(this));
        }
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.j1(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        switch (p7.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    int v1_2 = 0;
                    if (!com.yunke.common.utils.b0.n()) {
                        int v7_10 = this.g;
                        if (v7_10 != 1) {
                            if (v7_10 != 2) {
                                if (v7_10 != 0) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 16).show();
                                return;
                            }
                        }
                    }
                    int v7_14 = this.c.getText().toString().trim();
                    int v3_3 = Integer.parseInt(this.e.getText().toString());
                    boolean vtmp16 = this.f.isChecked();
                    int v5 = this.b;
                    if (v5 > 0) {
                        v1_2 = (v5 - 1);
                    }
                    if (!com.yunke.helper.task.m4.j2(this, v7_14, v3_3, vtmp16, v1_2)) {
                    } else {
                        if ((!com.yunke.common.utils.b0.n()) && (this.g == 1)) {
                            com.yunke.helper.task.data.b0.b(16, this.n);
                        }
                        this.finish();
                    }
                }
            case 2131362947:
            case 2131363351:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "加人间隔时间", "设置加人间隔时间").f(new com.yunke.helper.ui.ContactAddFriendSettingActivity$5(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "设置加人起点", "加人起点设置").f(new com.yunke.helper.ui.ContactAddFriendSettingActivity$6(this)).show();
                return;
            case 2131364822:
            case 2131364828:
            case 2131364835:
            case 2131364839:
            case 2131364840:
            case 2131364842:
                this.c.setText(((android.widget.TextView) p7).getText().toString());
                return;
            default:
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558538;
    }
}
