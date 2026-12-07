package com.yunke.helper.ui;
public class GroupPublicSendFriendActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.Button a;
    private com.yunke.view.TitlebarUI b;
    private android.widget.EditText c;
    private int d;
    private android.widget.TextView e;
    private com.google.android.material.appbar.AppBarLayout f;
    private android.widget.RelativeLayout g;
    private android.widget.RelativeLayout h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.LinearLayout k;
    private android.widget.LinearLayout l;
    private android.widget.LinearLayout m;
    private java.util.ArrayList n;
    private android.widget.TextView o;
    private int p;
    private android.widget.TextView q;
    private com.yunke.helper.ui.navigation.AppBarUi r;
    private int s;

    public GroupPublicSendFriendActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupPublicSendFriendActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "公众号到好友", String.valueOf(55));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.GroupPublicSendFriendActivity p0, android.view.View p1)
    {
        p0.onClick(p0.a);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.r;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic int N(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.RelativeLayout O(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.q;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.TextView S(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic com.yunke.view.TitlebarUI T(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.LinearLayout U(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.LinearLayout V(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.LinearLayout W(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic void X(com.yunke.helper.ui.GroupPublicSendFriendActivity p0, int p1)
    {
        p0.s = p1;
        return;
    }

    static bridge synthetic void Y(com.yunke.helper.ui.GroupPublicSendFriendActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void Z(com.yunke.helper.ui.GroupPublicSendFriendActivity p0, int p1)
    {
        p0.p = p1;
        return;
    }

    static bridge synthetic String a0(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        return p0.h0();
    }

    static bridge synthetic void b0(com.yunke.helper.ui.GroupPublicSendFriendActivity p0)
    {
        p0.j0();
        return;
    }

    static bridge synthetic void c0(com.yunke.helper.ui.GroupPublicSendFriendActivity p0, java.util.List p1)
    {
        p0.k0(p1);
        return;
    }

    private void d0()
    {
        android.widget.TextView v1_0 = "";
        com.lxj.xpopup.core.BasePopupView v0_6 = com.yunke.common.utils.b0.h("key_public_to_friend_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.lxj.xpopup.core.BasePopupView v0_3 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_6, com.yunke.common.net.entity.OperationCacheEntity));
            String v2_4 = this.c;
            if (!android.text.TextUtils.isEmpty(v0_3.getMessage())) {
                v1_0 = v0_3.getMessage();
            }
            v2_4.setText(v1_0);
            android.widget.TextView v1_6 = v0_3.getLabelType();
            if (!android.text.TextUtils.isEmpty(v1_6)) {
                String v2_7 = this.n.iterator();
                while (v2_7.hasNext()) {
                    int v4_1 = ((android.widget.LinearLayout) v2_7.next());
                    v4_1.setSelected(v4_1.getContentDescription().equals(v1_6));
                }
                int v4_4;
                if (!"0".equals(v1_6)) {
                    v4_4 = 0;
                } else {
                    v4_4 = 8;
                }
                this.h.setVisibility(v4_4);
                this.j.setVisibility(8);
                if (!"1".equals(v1_6)) {
                    if ("2".equals(v1_6)) {
                        this.i.setVisibility(8);
                        this.q.setVisibility(0);
                        this.q.setText(v0_3.getSplit());
                    }
                } else {
                    this.i.setVisibility(0);
                    this.q.setVisibility(8);
                    this.i.setText(v0_3.getSplit());
                }
            }
            android.widget.TextView v1_14 = v0_3.getAddStartIndex();
            if (!android.text.TextUtils.isEmpty(v1_14)) {
                if ("0".equals(v1_14)) {
                    this.d = 1;
                } else {
                    this.d = (Integer.parseInt(v1_14) + 1);
                }
                this.e.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(this.d)})));
            }
            android.widget.TextView v1_18 = v0_3.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v1_18)) && (!"0".equals(v1_18))) {
                this.o.setText(v1_18);
                this.o.setSelected(1);
            }
            com.lxj.xpopup.core.BasePopupView v0_1 = v0_3.getmSendList();
            if ((v0_1 != null) && (v0_1.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.GroupPublicSendFriendActivity$10(this, v0_1))).P();
            }
        }
        return;
    }

    private void e0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(55)).enqueue(new com.yunke.helper.ui.GroupPublicSendFriendActivity$6(this, p5, p4));
        return;
    }

    private void f0(android.app.Activity p3)
    {
        this.f.addOnOffsetChangedListener(new com.yunke.helper.ui.GroupPublicSendFriendActivity$7(this, p3));
        return;
    }

    private void g0()
    {
        this.b.d();
        this.b.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.b.setLeftIvResId(2131232111);
        this.b.setRightText("视频教程");
        this.b.setTitleClickListener(new com.yunke.helper.ui.GroupPublicSendFriendActivity$5(this));
        return;
    }

    private String h0()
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

    private void i0()
    {
        String v2_4;
        String v0_0 = this.h0();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setMessage(this.c.getText().toString());
        if ("从第1个微信好友开始群发".equals(this.e.getText().toString())) {
            v2_4 = 0;
        } else {
            v2_4 = (this.d - 1);
        }
        String v0_2;
        v1_1.setAddStartIndex(String.valueOf(v2_4));
        v1_1.setIntervalTime(this.o.getText().toString());
        v1_1.setLabelType(v0_0);
        if (!"1".equals(v0_0)) {
            if (!"2".equals(v0_0)) {
                v0_2 = "";
            } else {
                v0_2 = this.q.getText().toString();
            }
        } else {
            v0_2 = this.i.getText().toString();
        }
        v1_1.setSplit(v0_2);
        com.yunke.common.utils.b0.s("key_public_to_friend_cache", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private void j0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.h0())) {
            v0_1 = this.q.getText().toString();
        } else {
            v0_1 = this.i.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.GroupPublicSendFriendActivity$8(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.GroupPublicSendFriendActivity$9(this)).show();
        return;
    }

    private void k0(java.util.List p9)
    {
        String v0_3;
        String v4 = this.h0();
        int v1_1 = this.c.getText().toString().trim();
        if ("从第1个微信好友开始群发".equals(this.e.getText().toString())) {
            v0_3 = 0;
        } else {
            v0_3 = (this.d - 1);
        }
        int v2_1 = v0_3;
        String v0_12;
        if (!"0".equals(v4)) {
            String v0_10;
            if (!"1".equals(v4)) {
                v0_10 = this.q;
            } else {
                v0_10 = this.i;
            }
            v0_12 = v0_10.getText().toString();
        } else {
            v0_12 = "";
        }
        if (com.yunke.helper.task.m4.E3(this, v1_1, v2_1, v0_12, v4, Integer.parseInt(this.o.getText().toString()), p9)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.p == 1)) {
                com.yunke.helper.task.data.b0.b(55, this.s);
            }
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_31 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = v0_31;
        v0_31.a(this, "公众号到好友");
        this.c = ((android.widget.EditText) this.findViewById(2131363120));
        this.a = ((android.widget.Button) this.findViewById(2131361952));
        this.r = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.h = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.q = ((android.widget.TextView) this.findViewById(2131364836));
        this.i = ((android.widget.TextView) this.findViewById(2131364837));
        this.j = ((android.widget.TextView) this.findViewById(2131364838));
        this.n = new java.util.ArrayList();
        com.yunke.helper.ui.GroupPublicSendFriendActivity$4 v1_32 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.k = v1_32;
        this.n.add(v1_32);
        this.k.setSelected(1);
        com.yunke.helper.ui.GroupPublicSendFriendActivity$4 v1_36 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.l = v1_36;
        this.n.add(v1_36);
        com.yunke.helper.ui.GroupPublicSendFriendActivity$4 v1_39 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.m = v1_39;
        this.n.add(v1_39);
        this.o = ((android.widget.TextView) this.findViewById(2131362947));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.f = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.g = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.h.setVisibility(8);
        this.a.setOnClickListener(this);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.g0();
        this.f0(this);
        this.e0(this, "无限制");
        this.d0();
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.i4(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(55).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.GroupPublicSendFriendActivity$3(this));
        }
        this.h.setOnClickListener(new com.yunke.helper.ui.GroupPublicSendFriendActivity$4(this));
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
                            android.widget.TextView v6_2 = this.p;
                            if (v6_2 != 1) {
                                if (v6_2 != 2) {
                                    if (v6_2 != null) {
                                    } else {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 55).show();
                                    return;
                                }
                            }
                        }
                        this.i0();
                        this.k0(0);
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.j4(this)).show();
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.GroupPublicSendFriendActivity$2(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(this.d)}))).f(new com.yunke.helper.ui.GroupPublicSendFriendActivity$1(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                int v0_11 = this.n.iterator();
                while (v0_11.hasNext()) {
                    int v4;
                    android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) v0_11.next());
                    if (v3_1 != p6) {
                        v4 = 0;
                    } else {
                        v4 = 1;
                    }
                    v3_1.setSelected(v4);
                }
                if (p6 != this.k) {
                    if (p6 != this.l) {
                        if (p6 != this.m) {
                        } else {
                            this.h.setVisibility(0);
                            this.q.setVisibility(0);
                            this.i.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.q.getText().toString())) {
                                this.j.setVisibility(8);
                                return;
                            } else {
                                this.j0();
                                return;
                            }
                        }
                    } else {
                        this.h.setVisibility(0);
                        this.i.setVisibility(0);
                        this.q.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.i.getText().toString().trim())) {
                            this.j.setVisibility(8);
                            return;
                        } else {
                            this.j0();
                            return;
                        }
                    }
                } else {
                    this.h.setVisibility(8);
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
        return 2131558567;
    }
}
