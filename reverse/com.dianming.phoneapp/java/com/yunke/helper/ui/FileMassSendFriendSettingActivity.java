package com.yunke.helper.ui;
public class FileMassSendFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.Button a;
    private android.widget.TextView b;
    private int c;
    private android.widget.RelativeLayout d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.LinearLayout i;
    private android.widget.LinearLayout j;
    private android.widget.LinearLayout k;
    private java.util.ArrayList l;
    private android.widget.TextView m;
    private android.widget.EditText n;
    private android.widget.ImageView o;
    private int p;
    private com.kyleduo.switchbutton.SwitchButton q;
    private com.google.android.material.appbar.AppBarLayout r;
    private android.widget.RelativeLayout s;
    private com.yunke.helper.ui.navigation.AppBarUi t;
    private int u;
    private com.lihang.ShadowLayout v;
    private com.lihang.ShadowLayout w;
    private com.lihang.ShadowLayout x;
    private android.widget.TextView y;
    private android.widget.TextView z;

    public FileMassSendFriendSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.FileMassSendFriendSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "文件分享", String.valueOf(10));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.a);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.t;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic android.widget.EditText N(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic int O(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.RelativeLayout P(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView S(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic com.yunke.view.TitlebarUI U(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView V(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.z;
    }

    static bridge synthetic android.widget.TextView W(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.y;
    }

    static bridge synthetic android.widget.LinearLayout X(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.LinearLayout Y(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.LinearLayout Z(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic void a0(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0, int p1)
    {
        p0.u = p1;
        return;
    }

    static bridge synthetic void b0(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic void c0(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0, int p1)
    {
        p0.p = p1;
        return;
    }

    static bridge synthetic String d0(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        return p0.i0();
    }

    static bridge synthetic void e0(com.yunke.helper.ui.FileMassSendFriendSettingActivity p0)
    {
        p0.k0();
        return;
    }

    private void f0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(10)).enqueue(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$5(this, p5, p4));
        return;
    }

    private void g0(android.app.Activity p3)
    {
        this.r.addOnOffsetChangedListener(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$6(this, p3));
        return;
    }

    private void h0()
    {
        this.e.d();
        this.e.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.e.setLeftIvResId(2131232111);
        this.e.setRightText("视频教程");
        this.e.setTitleClickListener(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$4(this));
        return;
    }

    private String i0()
    {
        String v0_3 = this.l.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private static void j0(android.widget.EditText p2, String p3)
    {
        android.text.Editable v0 = p2.getText();
        int v1_0 = p2.getSelectionStart();
        if (v0 != null) {
            v0.insert(v1_0, p3);
        }
        p2.setSelection((v1_0 + p3.length()));
        return;
    }

    private void k0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.i0())) {
            v0_1 = this.f.getText().toString();
        } else {
            v0_1 = this.g.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.FileMassSendFriendSettingActivity$9(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$10(this)).show();
        return;
    }

    public static void l0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.FileMassSendFriendSettingActivity));
        return;
    }

    protected void initView()
    {
        android.widget.EditText v0_44;
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "文件分享");
        this.o = ((android.widget.ImageView) this.findViewById(2131363351));
        this.e = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.t = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.d = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.f = ((android.widget.TextView) this.findViewById(2131364836));
        this.g = ((android.widget.TextView) this.findViewById(2131364837));
        this.h = ((android.widget.TextView) this.findViewById(2131364838));
        this.q = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364743));
        this.l = new java.util.ArrayList();
        android.widget.EditText v0_78 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.i = v0_78;
        this.l.add(v0_78);
        this.i.setSelected(1);
        android.widget.EditText v0_82 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.j = v0_82;
        this.l.add(v0_82);
        android.widget.EditText v0_85 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.k = v0_85;
        this.l.add(v0_85);
        this.m = ((android.widget.TextView) this.findViewById(2131362947));
        this.n = ((android.widget.EditText) this.findViewById(2131363120));
        this.b = ((android.widget.TextView) this.findViewById(2131364832));
        this.v = ((com.lihang.ShadowLayout) this.findViewById(2131364618));
        this.w = ((com.lihang.ShadowLayout) this.findViewById(2131364616));
        this.x = ((com.lihang.ShadowLayout) this.findViewById(2131364621));
        this.y = ((android.widget.TextView) this.findViewById(2131365616));
        this.z = ((android.widget.TextView) this.findViewById(2131365503));
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.d.setVisibility(8);
        android.widget.EditText v0_30 = ((android.widget.Button) this.findViewById(2131361952));
        this.a = v0_30;
        v0_30.setOnClickListener(this);
        this.r = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.s = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.h0();
        this.g0(this);
        if (!com.yunke.helper.o0.e()) {
            v0_44 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_44 = "无限制";
        }
        this.f0(this, v0_44);
        android.widget.EditText v0_46 = com.yunke.common.utils.b0.e("key_file_send_friend_start_count", 0);
        if (v0_46 > null) {
            android.widget.EditText v0_47 = (v0_46 + 1);
            this.c = v0_47;
            this.b.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(v0_47)})));
            this.b.setSelected(1);
        }
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(10).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$1(this));
        }
        this.d.setOnClickListener(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$2(this));
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.d2(this));
        this.n.addTextChangedListener(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$3(this));
        return;
    }

    public void onClick(android.view.View p14)
    {
        String v2_0 = "";
        int v3 = 0;
        switch (p14.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                        if (!com.yunke.common.utils.b0.n()) {
                            int v14_14 = this.p;
                            if (v14_14 != 1) {
                                if (v14_14 != 2) {
                                    if (v14_14 != 0) {
                                    } else {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 10).show();
                                    return;
                                }
                            }
                        }
                        String v6;
                        com.yunke.common.utils.f.c(this);
                        String v8 = this.i0();
                        if (!"0".equals(v8)) {
                            int v14_18;
                            if (!"1".equals(v8)) {
                                v14_18 = this.f;
                            } else {
                                v14_18 = this.g;
                            }
                            v6 = v14_18.getText().toString();
                        } else {
                            v6 = "";
                        }
                        if (!"从第1个微信好友开始群发".equals(this.b.getText().toString())) {
                            v3 = (this.c - 1);
                        }
                        int v7 = v3;
                        int v9 = Integer.parseInt(this.m.getText().toString());
                        String v10 = this.n.getText().toString().trim();
                        if ("1".equals(v8)) {
                            v2_0 = this.g.getText().toString();
                        }
                        if (!com.yunke.helper.task.m4.o3(this, v6, v7, v8, v9, v10, v2_0, this.q.isChecked())) {
                        } else {
                            if ((!com.yunke.common.utils.b0.n()) && (this.p == 1)) {
                                com.yunke.helper.task.data.b0.b(10, this.u);
                            }
                            com.yunke.common.utils.f.a();
                            this.finish();
                        }
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.c2(this)).show();
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$8(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_file_send_friend_start_count", 1))}))).f(new com.yunke.helper.ui.FileMassSendFriendSettingActivity$7(this)).show();
                return;
            case 2131364616:
                if (!this.y.isSelected()) {
                    this.z.setSelected(1);
                    com.yunke.helper.ui.FileMassSendFriendSettingActivity.j0(this.n, "{特殊备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364618:
                if (!this.z.isSelected()) {
                    this.y.setSelected(1);
                    com.yunke.helper.ui.FileMassSendFriendSettingActivity.j0(this.n, "{备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364621:
                android.widget.LinearLayout v0_20 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).S(v0_20).F(this.x).e0(1).Z(1).S(v0_20).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(this, "", 1)).P();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                android.widget.LinearLayout v0_23 = this.l.iterator();
                while (v0_23.hasNext()) {
                    String v2_1;
                    int v1_9 = ((android.widget.LinearLayout) v0_23.next());
                    if (v1_9 != p14) {
                        v2_1 = 0;
                    } else {
                        v2_1 = 1;
                    }
                    v1_9.setSelected(v2_1);
                }
                if (p14 != this.i) {
                    if (p14 != this.j) {
                        if (p14 != this.k) {
                        } else {
                            this.d.setVisibility(0);
                            this.f.setVisibility(0);
                            this.g.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.f.getText().toString())) {
                                this.h.setVisibility(8);
                                return;
                            } else {
                                this.k0();
                                return;
                            }
                        }
                    } else {
                        this.d.setVisibility(0);
                        this.g.setVisibility(0);
                        this.f.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.g.getText().toString().trim())) {
                            this.h.setVisibility(8);
                            return;
                        } else {
                            this.k0();
                            return;
                        }
                    }
                } else {
                    this.d.setVisibility(8);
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
        return 2131558552;
    }
}
