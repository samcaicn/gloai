package com.yunke.helper.ui;
public class CardMassSendFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.TextView A;
    private com.yunke.view.TitlebarUI a;
    private android.widget.EditText b;
    private android.widget.Button c;
    private android.widget.EditText d;
    private android.widget.TextView e;
    private int f;
    private android.widget.RelativeLayout g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.LinearLayout k;
    private android.widget.LinearLayout l;
    private android.widget.LinearLayout m;
    private java.util.ArrayList n;
    private android.widget.TextView o;
    private android.widget.ImageView p;
    private int q;
    private com.kyleduo.switchbutton.SwitchButton r;
    private com.google.android.material.appbar.AppBarLayout s;
    private android.widget.RelativeLayout t;
    private com.yunke.helper.ui.navigation.AppBarUi u;
    private int v;
    private com.lihang.ShadowLayout w;
    private com.lihang.ShadowLayout x;
    private com.lihang.ShadowLayout y;
    private android.widget.TextView z;

    public CardMassSendFriendSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.c);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.CardMassSendFriendSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "发名片到好友", String.valueOf(9));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.u;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic android.widget.EditText N(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic int O(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.RelativeLayout P(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView S(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic com.yunke.view.TitlebarUI U(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.TextView V(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.A;
    }

    static bridge synthetic android.widget.TextView W(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.z;
    }

    static bridge synthetic android.widget.LinearLayout X(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.LinearLayout Y(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.LinearLayout Z(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic void a0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0, int p1)
    {
        p0.v = p1;
        return;
    }

    static bridge synthetic void b0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    static bridge synthetic void c0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0, int p1)
    {
        p0.q = p1;
        return;
    }

    static bridge synthetic String d0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        return p0.k0();
    }

    static bridge synthetic void e0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0)
    {
        p0.n0();
        return;
    }

    static bridge synthetic void f0(com.yunke.helper.ui.CardMassSendFriendSettingActivity p0, java.util.List p1)
    {
        p0.p0(p1);
        return;
    }

    private void g0()
    {
        android.widget.TextView v1_0 = "";
        com.lxj.xpopup.core.BasePopupView v0_10 = com.yunke.common.utils.b0.h("key_card_to_friend_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            String v3_11;
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_10, com.yunke.common.net.entity.OperationCacheEntity));
            com.yunke.helper.dialog.OperationCacheDialog v2_0 = this.d;
            if (!android.text.TextUtils.isEmpty(v0_2.getKey())) {
                v3_11 = v0_2.getKey();
            } else {
                v3_11 = "";
            }
            v2_0.setText(v3_11);
            com.yunke.helper.dialog.OperationCacheDialog v2_4 = this.b;
            if (!android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                v1_0 = v0_2.getMessage();
            }
            v2_4.setText(v1_0);
            if (!v0_2.getMessage().contains("{备注}")) {
                if (v0_2.getMessage().contains("{特殊备注}")) {
                    this.A.setSelected(1);
                }
            } else {
                this.z.setSelected(1);
            }
            this.r.setChecked(v0_2.isFirstPhoto());
            android.widget.TextView v1_18 = v0_2.getLabelType();
            if (!android.text.TextUtils.isEmpty(v1_18)) {
                String v3_18 = this.n.iterator();
                while (v3_18.hasNext()) {
                    int v5_2 = ((android.widget.LinearLayout) v3_18.next());
                    v5_2.setSelected(v5_2.getContentDescription().equals(v1_18));
                }
                int v5_5;
                if (!"0".equals(v1_18)) {
                    v5_5 = 0;
                } else {
                    v5_5 = 8;
                }
                this.g.setVisibility(v5_5);
                this.j.setVisibility(8);
                if (!"1".equals(v1_18)) {
                    if ("2".equals(v1_18)) {
                        this.i.setVisibility(8);
                        this.h.setVisibility(0);
                        this.h.setText(v0_2.getSplit());
                    }
                } else {
                    this.i.setVisibility(0);
                    this.h.setVisibility(8);
                    this.i.setText(v0_2.getSplit());
                }
            }
            android.widget.TextView v1_1 = v0_2.getAddStartIndex();
            if (!android.text.TextUtils.isEmpty(v1_1)) {
                if ("0".equals(v1_1)) {
                    this.f = 1;
                } else {
                    android.widget.TextView v1_3 = (Integer.parseInt(v1_1) + 1);
                    this.f = v1_3;
                    this.e.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(v1_3)})));
                }
            }
            android.widget.TextView v1_7 = v0_2.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v1_7)) && (!"0".equals(v1_7))) {
                this.o.setText(v1_7);
                this.o.setSelected(1);
            }
            android.widget.TextView v1_9 = v0_2.getmSendList();
            if ((!android.text.TextUtils.isEmpty(v0_2.getKey())) && ((v1_9 != null) && (v1_9.size() > 0))) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$11(this, v1_9))).P();
            }
        }
        return;
    }

    private void h0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(9)).enqueue(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$5(this, p5, p4));
        return;
    }

    private void i0(android.app.Activity p3)
    {
        this.s.addOnOffsetChangedListener(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$6(this, p3));
        return;
    }

    private void j0()
    {
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setRightText("视频教程");
        this.a.setTitleClickListener(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$4(this));
        return;
    }

    private String k0()
    {
        String v0_3 = this.n.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void l0()
    {
        String v2_9;
        String v0_0 = this.k0();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setKey(this.d.getText().toString());
        v1_1.setMessage(this.b.getText().toString());
        v1_1.setFirstPhoto(this.r.isChecked());
        if ("从第1个微信好友开始群发".equals(this.e.getText().toString())) {
            v2_9 = 0;
        } else {
            v2_9 = (this.f - 1);
        }
        String v0_2;
        v1_1.setAddStartIndex(String.valueOf(v2_9));
        v1_1.setIntervalTime(this.o.getText().toString());
        v1_1.setLabelType(v0_0);
        if (!"1".equals(v0_0)) {
            if (!"2".equals(v0_0)) {
                v0_2 = "";
            } else {
                v0_2 = this.h.getText().toString();
            }
        } else {
            v0_2 = this.i.getText().toString();
        }
        v1_1.setSplit(v0_2);
        com.yunke.common.utils.b0.s("key_card_to_friend_cache", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private static void m0(android.widget.EditText p2, String p3)
    {
        android.text.Editable v0 = p2.getText();
        int v1_0 = p2.getSelectionStart();
        if (v0 != null) {
            v0.insert(v1_0, p3);
        }
        p2.setSelection((v1_0 + p3.length()));
        return;
    }

    private void n0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.k0())) {
            v0_1 = this.h.getText().toString();
        } else {
            v0_1 = this.i.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.CardMassSendFriendSettingActivity$9(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$10(this)).show();
        return;
    }

    public static void o0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.CardMassSendFriendSettingActivity));
        return;
    }

    private void p0(java.util.List p11)
    {
        com.yunke.helper.ui.CardMassSendFriendSettingActivity v0_5;
        String v4 = this.k0();
        int v1_0 = this.d.getText().toString();
        if (!"0".equals(v4)) {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity v0_2;
            if (!"1".equals(v4)) {
                v0_2 = this.h;
            } else {
                v0_2 = this.i;
            }
            v0_5 = v0_2.getText().toString();
        } else {
            v0_5 = "";
        }
        com.yunke.helper.ui.CardMassSendFriendSettingActivity v0_10;
        if ("从第1个微信好友开始群发".equals(this.e.getText().toString())) {
            v0_10 = 0;
        } else {
            v0_10 = (this.f - 1);
        }
        if (com.yunke.helper.task.m4.H2(this, v1_0, v0_5, v0_10, v4, Integer.parseInt(this.o.getText().toString()), this.b.getText().toString().trim(), this.r.isChecked(), p11)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.q == 1)) {
                com.yunke.helper.task.data.b0.b(9, this.v);
            }
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        android.widget.EditText v0_52;
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "发名片到好友");
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.s = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.t = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.u = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.b = ((android.widget.EditText) this.findViewById(2131363120));
        this.d = ((android.widget.EditText) this.findViewById(2131362947));
        this.p = ((android.widget.ImageView) this.findViewById(2131363351));
        this.r = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364743));
        this.g = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.h = ((android.widget.TextView) this.findViewById(2131364836));
        this.i = ((android.widget.TextView) this.findViewById(2131364837));
        this.j = ((android.widget.TextView) this.findViewById(2131364838));
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.r0(this));
        this.n = new java.util.ArrayList();
        android.widget.EditText v0_93 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.k = v0_93;
        this.n.add(v0_93);
        this.k.setSelected(1);
        android.widget.EditText v0_98 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.l = v0_98;
        this.n.add(v0_98);
        android.widget.EditText v0_101 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.m = v0_101;
        this.n.add(v0_101);
        this.o = ((android.widget.TextView) this.findViewById(2131362948));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.w = ((com.lihang.ShadowLayout) this.findViewById(2131364618));
        this.x = ((com.lihang.ShadowLayout) this.findViewById(2131364616));
        this.y = ((com.lihang.ShadowLayout) this.findViewById(2131364621));
        this.z = ((android.widget.TextView) this.findViewById(2131365616));
        this.A = ((android.widget.TextView) this.findViewById(2131365503));
        this.w.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.g.setVisibility(8);
        this.c = ((android.widget.Button) this.findViewById(2131361952));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.j0();
        this.i0(this);
        if (!com.yunke.helper.o0.e()) {
            v0_52 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_52 = "无限制";
        }
        this.h0(this, v0_52);
        this.g0();
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(9).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$1(this));
        }
        this.c.setOnClickListener(this);
        this.g.setOnClickListener(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$2(this));
        this.b.addTextChangedListener(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$3(this));
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                        if (!com.yunke.common.utils.b0.n()) {
                            android.widget.TextView v6_14 = this.q;
                            if (v6_14 != 1) {
                                if (v6_14 != 2) {
                                    if (v6_14 != null) {
                                    } else {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 9).show();
                                    return;
                                }
                            }
                        }
                        if (!android.text.TextUtils.isEmpty(this.d.getText())) {
                            com.yunke.common.utils.f.c(this);
                            this.l0();
                            com.yunke.common.utils.f.a();
                            this.p0(0);
                        } else {
                            com.yunke.helper.util.f.a("请填写名片名称");
                            return;
                        }
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.q0(this)).show();
                        return;
                    }
                }
            case 2131362948:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$8(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(this.f)}))).f(new com.yunke.helper.ui.CardMassSendFriendSettingActivity$7(this)).show();
                return;
            case 2131364616:
                if (!this.z.isSelected()) {
                    this.A.setSelected(1);
                    com.yunke.helper.ui.CardMassSendFriendSettingActivity.m0(this.b, "{特殊备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364618:
                if (!this.A.isSelected()) {
                    this.z.setSelected(1);
                    com.yunke.helper.ui.CardMassSendFriendSettingActivity.m0(this.b, "{备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364621:
                int v0_20 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).S(v0_20).F(this.y).e0(1).Z(1).S(v0_20).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(this, "", 1)).P();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                int v0_21 = this.n.iterator();
                while (v0_21.hasNext()) {
                    int v4;
                    int v1_7 = ((android.widget.LinearLayout) v0_21.next());
                    if (v1_7 != p6) {
                        v4 = 0;
                    } else {
                        v4 = 1;
                    }
                    v1_7.setSelected(v4);
                }
                if (p6 != this.k) {
                    if (p6 != this.l) {
                        if (p6 != this.m) {
                        } else {
                            this.g.setVisibility(0);
                            this.h.setVisibility(0);
                            this.i.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.h.getText().toString())) {
                                this.j.setVisibility(8);
                                return;
                            } else {
                                this.n0();
                                return;
                            }
                        }
                    } else {
                        this.g.setVisibility(0);
                        this.i.setVisibility(0);
                        this.h.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.i.getText().toString().trim())) {
                            this.j.setVisibility(8);
                            return;
                        } else {
                            this.n0();
                            return;
                        }
                    }
                } else {
                    this.g.setVisibility(8);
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
        return 2131558524;
    }
}
