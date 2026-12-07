package com.yunke.helper.ui;
public class GroupMiniProgramActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.Button a;
    private com.yunke.view.TitlebarUI b;
    private android.widget.EditText c;
    private int d;
    private android.widget.TextView e;
    private android.widget.RelativeLayout f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.LinearLayout i;
    private android.widget.LinearLayout j;
    private android.widget.LinearLayout k;
    private java.util.ArrayList l;
    private android.widget.TextView m;
    private int n;
    private android.widget.TextView o;
    private com.google.android.material.appbar.AppBarLayout p;
    private android.widget.RelativeLayout q;
    private com.yunke.helper.ui.navigation.AppBarUi r;
    private int s;

    public GroupMiniProgramActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupMiniProgramActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "小程序到好友", String.valueOf(53));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.GroupMiniProgramActivity p0, android.view.View p1)
    {
        p0.onClick(p0.a);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.r;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic int N(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.RelativeLayout O(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView S(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic com.yunke.view.TitlebarUI T(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.LinearLayout U(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.LinearLayout V(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.LinearLayout W(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic void X(com.yunke.helper.ui.GroupMiniProgramActivity p0, int p1)
    {
        p0.s = p1;
        return;
    }

    static bridge synthetic void Y(com.yunke.helper.ui.GroupMiniProgramActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void Z(com.yunke.helper.ui.GroupMiniProgramActivity p0, int p1)
    {
        p0.n = p1;
        return;
    }

    static bridge synthetic String a0(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        return p0.f0();
    }

    static bridge synthetic void b0(com.yunke.helper.ui.GroupMiniProgramActivity p0)
    {
        p0.g0();
        return;
    }

    private void c0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(53)).enqueue(new com.yunke.helper.ui.GroupMiniProgramActivity$6(this, p5, p4));
        return;
    }

    private void d0(android.app.Activity p3)
    {
        this.p.addOnOffsetChangedListener(new com.yunke.helper.ui.GroupMiniProgramActivity$7(this, p3));
        return;
    }

    private void e0()
    {
        this.b.d();
        this.b.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.b.setLeftIvResId(2131232111);
        this.b.setRightText("视频教程");
        this.b.setTitleClickListener(new com.yunke.helper.ui.GroupMiniProgramActivity$5(this));
        return;
    }

    private String f0()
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

    private void g0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.f0())) {
            v0_1 = this.o.getText().toString();
        } else {
            v0_1 = this.g.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.GroupMiniProgramActivity$8(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.GroupMiniProgramActivity$9(this)).show();
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_41 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = v0_41;
        v0_41.a(this, "小程序到好友");
        this.c = ((android.widget.EditText) this.findViewById(2131363120));
        this.a = ((android.widget.Button) this.findViewById(2131361952));
        this.p = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.r = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.q = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.f = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.o = ((android.widget.TextView) this.findViewById(2131364836));
        this.g = ((android.widget.TextView) this.findViewById(2131364837));
        this.h = ((android.widget.TextView) this.findViewById(2131364838));
        this.l = new java.util.ArrayList();
        com.yunke.helper.ui.GroupMiniProgramActivity$4 v1_34 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.i = v1_34;
        this.l.add(v1_34);
        this.i.setSelected(1);
        com.yunke.helper.ui.GroupMiniProgramActivity$4 v1_38 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.j = v1_38;
        this.l.add(v1_38);
        com.yunke.helper.ui.GroupMiniProgramActivity$4 v1_41 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.k = v1_41;
        this.l.add(v1_41);
        this.m = ((android.widget.TextView) this.findViewById(2131362947));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.f.setVisibility(8);
        this.a.setOnClickListener(this);
        android.widget.RelativeLayout v0_15 = com.yunke.common.utils.b0.e("key_mini_program_send_friend_start_count", 0);
        if (v0_15 > null) {
            android.widget.RelativeLayout v0_16 = (v0_15 + 1);
            this.d = v0_16;
            this.e.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(v0_16)})));
            this.e.setSelected(1);
        }
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.e0();
        this.d0(this);
        this.c0(this, "无限制");
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.d4(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(53).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.GroupMiniProgramActivity$3(this));
        }
        this.f.setOnClickListener(new com.yunke.helper.ui.GroupMiniProgramActivity$4(this));
        return;
    }

    public void onClick(android.view.View p11)
    {
        int v2 = 0;
        switch (p11.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                        if (!com.yunke.common.utils.b0.n()) {
                            String v11_3 = this.n;
                            if (v11_3 != 1) {
                                if (v11_3 != 2) {
                                    if (v11_3 != null) {
                                    } else {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 53).show();
                                    return;
                                }
                            }
                        }
                        if ((!com.yunke.common.utils.b0.n()) && (this.n == 1)) {
                            com.yunke.helper.task.data.b0.b(53, this.s);
                        }
                        String v7 = this.f0();
                        String v4_0 = this.c.getText().toString().trim();
                        if (!"从第1个微信好友开始群发".equals(this.e.getText().toString())) {
                            v2 = (this.d - 1);
                        }
                        String v11_21;
                        int v5 = v2;
                        if (!"0".equals(v7)) {
                            String v11_19;
                            if (!"1".equals(v7)) {
                                v11_19 = this.o;
                            } else {
                                v11_19 = this.g;
                            }
                            v11_21 = v11_19.getText().toString();
                        } else {
                            v11_21 = "";
                        }
                        if (!com.yunke.helper.task.m4.D3(this, v4_0, v5, v11_21, v7, Integer.parseInt(this.m.getText().toString()), 0)) {
                        } else {
                            this.finish();
                        }
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.e4(this)).show();
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.GroupMiniProgramActivity$2(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_mini_program_send_friend_start_count", 1))}))).f(new com.yunke.helper.ui.GroupMiniProgramActivity$1(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                android.widget.LinearLayout v0_11 = this.l.iterator();
                while (v0_11.hasNext()) {
                    String v4_1;
                    com.yunke.helper.ui.GroupMiniProgramActivity v3_2 = ((android.widget.LinearLayout) v0_11.next());
                    if (v3_2 != p11) {
                        v4_1 = 0;
                    } else {
                        v4_1 = 1;
                    }
                    v3_2.setSelected(v4_1);
                }
                if (p11 != this.i) {
                    if (p11 != this.j) {
                        if (p11 != this.k) {
                        } else {
                            this.f.setVisibility(0);
                            this.o.setVisibility(0);
                            this.g.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.o.getText().toString())) {
                                this.h.setVisibility(8);
                                return;
                            } else {
                                this.g0();
                                return;
                            }
                        }
                    } else {
                        this.f.setVisibility(0);
                        this.g.setVisibility(0);
                        this.o.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.g.getText().toString().trim())) {
                            this.h.setVisibility(8);
                            return;
                        } else {
                            this.g0();
                            return;
                        }
                    }
                } else {
                    this.f.setVisibility(8);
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
        return 2131558566;
    }
}
