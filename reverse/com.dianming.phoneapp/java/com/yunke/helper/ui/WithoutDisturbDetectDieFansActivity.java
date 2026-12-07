package com.yunke.helper.ui;
public class WithoutDisturbDetectDieFansActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.Button a;
    private android.widget.TextView b;
    private int c;
    private int d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private java.util.ArrayList h;
    private android.widget.EditText i;
    private com.kyleduo.switchbutton.SwitchButton j;
    private com.kyleduo.switchbutton.SwitchButton k;
    private android.widget.RelativeLayout l;
    private android.widget.TextView m;
    private android.widget.TextView n;
    private android.widget.TextView o;
    private android.widget.TextView p;
    private android.widget.LinearLayout q;
    private com.google.android.material.appbar.AppBarLayout r;
    private android.widget.RelativeLayout s;
    private com.yunke.helper.ui.navigation.AppBarUi t;
    private int u;
    private com.lihang.ShadowLayout v;
    private com.lihang.ShadowLayout w;
    private com.lihang.ShadowLayout x;
    private android.widget.TextView y;
    private android.widget.TextView z;

    public WithoutDisturbDetectDieFansActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == 0) {
            p0.l.setVisibility(8);
            return;
        } else {
            p0.l.setVisibility(0);
            if (android.text.TextUtils.isEmpty(p0.m.getText().toString())) {
                p0.d0();
            }
            return;
        }
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.t;
    }

    static bridge synthetic android.widget.EditText L(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic int M(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.RelativeLayout N(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic com.kyleduo.switchbutton.SwitchButton O(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic com.yunke.view.TitlebarUI R(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView S(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.z;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        return p0.y;
    }

    static bridge synthetic void U(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0, int p1)
    {
        p0.u = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void X(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p0)
    {
        p0.d0();
        return;
    }

    private void Y(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(31)).enqueue(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$4(this, p4));
        return;
    }

    private void Z(android.app.Activity p3)
    {
        this.r.addOnOffsetChangedListener(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$5(this, p3));
        return;
    }

    private void a0()
    {
        this.e.d();
        this.e.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.e.setLeftIvResId(2131232111);
        return;
    }

    private String b0()
    {
        String v0_3 = this.h.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private static void c0(android.widget.EditText p2, String p3)
    {
        android.text.Editable v0 = p2.getText();
        int v1_0 = p2.getSelectionStart();
        if (v0 != null) {
            v0.insert(v1_0, p3);
        }
        p2.setSelection((v1_0 + p3.length()));
        return;
    }

    private void d0()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!android.text.TextUtils.isEmpty(this.m.getText().toString())) {
            v4_1.addAll(java.util.Arrays.asList(this.m.getText().toString().split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$7(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$8(this)).show();
        return;
    }

    public static void e0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity));
        return;
    }

    protected void initView()
    {
        retrofit2.Call v0_50 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.e = v0_50;
        v0_50.a(this, "智能清死粉");
        this.a = ((android.widget.Button) this.findViewById(2131361952));
        this.i = ((android.widget.EditText) this.findViewById(2131363120));
        this.j = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.k = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364739));
        this.l = ((android.widget.RelativeLayout) this.findViewById(2131364354));
        this.f = ((android.widget.TextView) this.findViewById(2131365333));
        this.g = ((android.widget.TextView) this.findViewById(2131365334));
        this.r = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.s = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.t = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.m = ((android.widget.TextView) this.findViewById(2131364846));
        this.n = ((android.widget.TextView) this.findViewById(2131365628));
        this.o = ((android.widget.TextView) this.findViewById(2131365624));
        this.p = ((android.widget.TextView) this.findViewById(2131364822));
        this.q = ((android.widget.LinearLayout) this.findViewById(2131364009));
        this.v = ((com.lihang.ShadowLayout) this.findViewById(2131364618));
        this.w = ((com.lihang.ShadowLayout) this.findViewById(2131364616));
        this.x = ((com.lihang.ShadowLayout) this.findViewById(2131364621));
        this.y = ((android.widget.TextView) this.findViewById(2131365616));
        this.z = ((android.widget.TextView) this.findViewById(2131365503));
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.f.setSelected(1);
        retrofit2.Call v0_11 = new java.util.ArrayList();
        this.h = v0_11;
        v0_11.add(this.f);
        this.h.add(this.g);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.l.setVisibility(8);
        retrofit2.Call v0_20 = ((android.widget.TextView) this.findViewById(2131364832));
        this.b = v0_20;
        v0_20.setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        retrofit2.Call v0_28 = com.yunke.common.utils.b0.e("key_quick_detection_start_count", 0);
        if (v0_28 > null) {
            retrofit2.Call v0_29 = (v0_28 + 1);
            this.c = v0_29;
            this.b.setText(String.format("从第%s个微信好友开始检测", new Object[] {Integer.valueOf(v0_29)})));
        }
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.a0();
        this.Z(this);
        this.Y(this);
        this.k.setOnCheckedChangeListener(new com.yunke.helper.ui.sa(this));
        this.l.setOnClickListener(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$1(this));
        this.i.addTextChangedListener(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$2(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(31).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$3(this));
        }
        return;
    }

    public void onClick(android.view.View p13)
    {
        String v2_0 = "";
        int v3 = 0;
        switch (p13.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        int v13_5 = this.d;
                        if (v13_5 != 1) {
                            if (v13_5 != 2) {
                                if (v13_5 != 0) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 31).show();
                                return;
                            }
                        }
                    }
                    String v7 = this.b0();
                    if ((!"0".equals(v7)) || (!android.text.TextUtils.isEmpty(this.i.getText()))) {
                        com.kyleduo.switchbutton.SwitchButton v1_7 = this.c;
                        if (v1_7 > null) {
                            v3 = (v1_7 - 1);
                        }
                        int v9;
                        int v6 = v3;
                        boolean v8 = this.j.isChecked();
                        if (!"0".equals(v7)) {
                            v9 = "";
                        } else {
                            v9 = this.i.getText().toString();
                        }
                        if (this.k.isChecked()) {
                            v2_0 = this.m.getText().toString();
                        }
                        if (!com.yunke.helper.task.m4.l3(this, v6, v7, v8, v9, v2_0, 0)) {
                        } else {
                            if ((!com.yunke.common.utils.b0.n()) && (this.d == 1)) {
                                com.yunke.helper.task.data.b0.b(31, this.u);
                            }
                            this.finish();
                        }
                    } else {
                        com.yunke.helper.util.f.a("请填写需要发送的文字");
                        return;
                    }
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次检测到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_quick_detection_start_count", 0))}))).f(new com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity$6(this)).show();
                return;
            case 2131364616:
                if (!this.y.isSelected()) {
                    this.z.setSelected(1);
                    com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.c0(this.i, "{特殊备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364618:
                if (!this.z.isSelected()) {
                    this.y.setSelected(1);
                    com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.c0(this.i, "{备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364621:
                String v0_14 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).S(v0_14).F(this.x).e0(1).Z(1).S(v0_14).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(this, "", 1)).P();
                return;
            case 2131365333:
            case 2131365334:
                String v0_20 = this.h.iterator();
                while (v0_20.hasNext()) {
                    String v2_1;
                    com.kyleduo.switchbutton.SwitchButton v1_12 = ((android.widget.TextView) v0_20.next());
                    if (v1_12 != p13) {
                        v2_1 = 0;
                    } else {
                        v2_1 = 1;
                    }
                    v1_12.setSelected(v2_1);
                }
                if (p13 != this.f) {
                    this.q.setVisibility(8);
                    this.o.setText("自动删除被屏蔽");
                    this.n.setText("如果不删除，自动备注为A00被屏蔽_昵称");
                    this.p.setText("仅朋友圈是否被屏蔽，被屏蔽不一定代表被拉黑删除");
                    return;
                } else {
                    this.q.setVisibility(0);
                    this.o.setText("自动删除僵尸粉");
                    this.n.setText("如果不删除，自动备注为A00非好友_昵称");
                    this.p.setText("首先查朋友圈是否被屏蔽，若被屏蔽则向该好友发一条消息，进一步验证是否已被拉黑删除");
                    return;
                }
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
        return 2131558713;
    }
}
