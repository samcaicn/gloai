package com.yunke.helper.ui;
public class WeWorkGroupAddFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private com.kyleduo.switchbutton.SwitchButton e;
    private android.widget.LinearLayout f;
    private android.widget.EditText g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.TextView k;
    private int l;
    private int m;
    private int n;
    private android.widget.Button o;
    private int p;
    private android.widget.TextView q;
    private android.widget.TextView r;
    private String s;
    private android.widget.LinearLayout t;
    private String u;
    private com.google.android.material.appbar.AppBarLayout v;
    private android.widget.RelativeLayout w;
    private com.yunke.helper.ui.navigation.AppBarUi x;
    private int y;

    public WeWorkGroupAddFriendSettingActivity()
    {
        this.m = 0;
        this.n = 0;
        return;
    }

    public static synthetic Boolean J(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p8)
    {
        int v4_1;
        p8.getClass();
        boolean v1_0 = p8.b.getText().toString().trim().equals("添加所有好友");
        String v2_2 = p8.g.getText().toString();
        int v3_4 = Integer.valueOf(p8.c.getText().toString()).intValue();
        int v4_0 = p8.l;
        int v5 = 0;
        if (v4_0 <= 0) {
            v4_1 = 0;
        } else {
            v4_1 = (v4_0 - 1);
        }
        if (!p8.e.isChecked()) {
            if (!"无".equals(p8.q.getText().toString())) {
                v5 = Integer.valueOf(p8.s).intValue();
            }
        } else {
            v5 = -1;
        }
        return Boolean.valueOf(com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.a.e(v1_0, v2_2, v3_4, v4_1, v5));
    }

    public static synthetic void K(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == null) {
            p0.m = 0;
            p0.n = 0;
            p0.f.setVisibility(0);
            p0.r.setSelected(0);
            return;
        } else {
            p0.f.setVisibility(8);
            p0.r.setSelected(1);
            return;
        }
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi O(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.x;
    }

    static bridge synthetic String P(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.u;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.q;
    }

    static bridge synthetic android.widget.LinearLayout R(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.t;
    }

    static bridge synthetic int S(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic com.yunke.view.TitlebarUI T(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void U(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, String p1)
    {
        p0.u = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, int p1)
    {
        p0.y = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, int p1)
    {
        p0.l = p1;
        return;
    }

    static bridge synthetic void X(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, int p1)
    {
        p0.p = p1;
        return;
    }

    static bridge synthetic void Y(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, String p1)
    {
        p0.s = p1;
        return;
    }

    static bridge synthetic void Z(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p0, String p1)
    {
        p0.d0(p1);
        return;
    }

    private void a0(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(80)).enqueue(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$6(this, p4));
        return;
    }

    private void b0(android.app.Activity p3)
    {
        this.v.addOnOffsetChangedListener(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$7(this, p3));
        return;
    }

    private void c0()
    {
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        return;
    }

    private void d0(String p9)
    {
        android.graphics.drawable.ColorDrawable v0_1 = new androidx.appcompat.app.AlertDialog$Builder(this);
        int v1_3 = android.view.View.inflate(this, 2131559130, 0);
        android.widget.RelativeLayout v2_3 = ((android.widget.RelativeLayout) v1_3.findViewById(2131363932));
        android.widget.RelativeLayout v3_2 = ((android.widget.RelativeLayout) v1_3.findViewById(2131363995));
        android.widget.ImageView v4_2 = ((android.widget.ImageView) v1_3.findViewById(2131363396));
        android.widget.ImageView v5_2 = ((android.widget.ImageView) v1_3.findViewById(2131363397));
        v0_1.setView(v1_3);
        android.graphics.drawable.ColorDrawable v0_2 = v0_1.create();
        v0_2.show();
        if (!p9.equals("添加所有好友")) {
            v3_2.setSelected(1);
            v4_2.setVisibility(8);
            v5_2.setVisibility(0);
        } else {
            v2_3.setSelected(1);
            v4_2.setVisibility(0);
            v5_2.setVisibility(8);
        }
        v2_3.setOnClickListener(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$8(this, v4_2, v5_2, v0_2));
        v3_2.setOnClickListener(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$9(this, v4_2, v5_2, v0_2));
        v0_2.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        return;
    }

    protected void initView()
    {
        retrofit2.Call v0_38 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_38;
        v0_38.a(this, "群内加客户");
        this.b = ((android.widget.TextView) this.findViewById(2131361889));
        this.c = ((android.widget.TextView) this.findViewById(2131361887));
        this.d = ((android.widget.TextView) this.findViewById(2131361890));
        this.r = ((android.widget.TextView) this.findViewById(2131364877));
        this.v = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.x = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.w = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.e = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.f = ((android.widget.LinearLayout) this.findViewById(2131363931));
        this.r.setSelected(0);
        this.g = ((android.widget.EditText) this.findViewById(2131363120));
        this.h = ((android.widget.TextView) this.findViewById(2131364822));
        this.i = ((android.widget.TextView) this.findViewById(2131364828));
        this.j = ((android.widget.TextView) this.findViewById(2131364835));
        this.k = ((android.widget.TextView) this.findViewById(2131364839));
        this.o = ((android.widget.Button) this.findViewById(2131361952));
        this.t = ((android.widget.LinearLayout) this.findViewById(2131363993));
        this.q = ((android.widget.TextView) this.findViewById(2131362947));
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363953).setOnClickListener(this);
        this.findViewById(2131363355).setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.c0();
        this.b0(this);
        this.a0(this);
        retrofit2.Call v0_17 = com.yunke.common.utils.b0.e("key_wework_group_add_start_count", 0);
        if (v0_17 > null) {
            retrofit2.Call v0_19 = (v0_17 + 1);
            this.l = v0_19;
            this.d.setText(String.format("从第%s个开始", new Object[] {Integer.valueOf(v0_19)})));
            this.d.setSelected(1);
        }
        this.e.setOnCheckedChangeListener(new com.yunke.helper.ui.l8(this));
        this.b.setOnClickListener(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$4(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(80).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$5(this));
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        switch (p3.getId()) {
            case 2131361887:
            case 2131363355:
            case 2131363953:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "加人数量", "加人数量设置").f(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$1(this)).show();
                return;
            case 2131361890:
            case 2131363353:
            case 2131363928:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", "加人起点设置").f(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$3(this)).show();
                return;
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        com.yunke.helper.r0 v3_6 = this.p;
                        if (v3_6 != 1) {
                            if (v3_6 != 2) {
                                if (v3_6 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 80).show();
                                return;
                            }
                        }
                    }
                    if (!com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 0)) {
                    } else {
                        com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.k8(this), "添加群内好友");
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "添加间隔时间", "添加间隔时间设置").f(new com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity$2(this)).show();
                return;
            case 2131364822:
            case 2131364828:
            case 2131364835:
            case 2131364839:
            case 2131364840:
                this.g.setText(((android.widget.TextView) p3).getText().toString());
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
        return 2131558706;
    }
}
