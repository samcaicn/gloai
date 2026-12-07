package com.yunke.helper.ui;
public class MessageDetectDieFansActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private com.kyleduo.switchbutton.SwitchButton b;
    private com.kyleduo.switchbutton.SwitchButton c;
    private android.widget.Button d;
    private android.widget.TextView e;
    private int f;
    private android.widget.EditText g;
    private int h;
    private android.widget.RelativeLayout i;
    private com.yunke.view.TitlebarUI j;
    private com.google.android.material.appbar.AppBarLayout k;
    private android.widget.RelativeLayout l;
    private com.yunke.helper.ui.navigation.AppBarUi m;
    private com.lihang.ShadowLayout n;
    private com.lihang.ShadowLayout o;
    private com.lihang.ShadowLayout p;
    private android.widget.TextView q;
    private android.widget.TextView r;

    public MessageDetectDieFansActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.MessageDetectDieFansActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == 0) {
            p0.i.setVisibility(8);
            return;
        } else {
            p0.i.setVisibility(0);
            if (android.text.TextUtils.isEmpty(p0.a.getText().toString())) {
                p0.g0();
            }
            return;
        }
    }

    public static synthetic void K(com.yunke.helper.ui.MessageDetectDieFansActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "消息检测死粉", String.valueOf(11));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic android.widget.EditText M(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic int N(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.RelativeLayout O(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic com.kyleduo.switchbutton.SwitchButton P(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.TextView Q(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic com.yunke.view.TitlebarUI S(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.r;
    }

    static bridge synthetic android.widget.TextView U(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        return p0.q;
    }

    static bridge synthetic void V(com.yunke.helper.ui.MessageDetectDieFansActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.MessageDetectDieFansActivity p0, android.widget.TextView p1)
    {
        p0.f0(p1);
        return;
    }

    static bridge synthetic void X(com.yunke.helper.ui.MessageDetectDieFansActivity p0)
    {
        p0.g0();
        return;
    }

    static bridge synthetic void Y(com.yunke.helper.ui.MessageDetectDieFansActivity p0, java.util.List p1)
    {
        p0.i0(p1);
        return;
    }

    private void Z()
    {
        com.lxj.xpopup.core.BasePopupView v0_5 = com.yunke.common.utils.b0.h("key_message_detection_dead_powder_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.lxj.xpopup.core.BasePopupView v0_4 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.OperationCacheEntity));
            if (!android.text.TextUtils.isEmpty(v0_4.getMessage())) {
                this.g.setText(v0_4.getMessage());
                if (!v0_4.getMessage().contains("{备注}")) {
                    if (v0_4.getMessage().contains("{特殊备注}")) {
                        this.r.setSelected(1);
                    }
                } else {
                    this.q.setSelected(1);
                }
            }
            this.b.setChecked(v0_4.isFirstPhoto());
            if (!android.text.TextUtils.isEmpty(v0_4.getLabel())) {
                this.a.setText(v0_4.getLabel());
            }
            this.c.setChecked((android.text.TextUtils.isEmpty(v0_4.getLabel()) ^ 1));
            android.widget.TextView v1_16 = v0_4.getAddStartIndex();
            if (!android.text.TextUtils.isEmpty(v1_16)) {
                if ("0".equals(v1_16)) {
                    this.f = 1;
                } else {
                    this.f = (Integer.parseInt(v1_16) + 1);
                }
                this.e.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(this.f)})));
            }
            android.widget.TextView v1_22 = v0_4.getmSendList();
            if ((v1_22 != null) && (v1_22.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.MessageDetectDieFansActivity$3(this, v0_4, v1_22))).P();
            }
        }
        return;
    }

    private void a0(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(11)).enqueue(new com.yunke.helper.ui.MessageDetectDieFansActivity$5(this, p4));
        return;
    }

    private void b0(android.app.Activity p3)
    {
        this.k.addOnOffsetChangedListener(new com.yunke.helper.ui.MessageDetectDieFansActivity$6(this, p3));
        return;
    }

    private void c0()
    {
        this.j.d();
        this.j.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.j.setLeftIvResId(2131232111);
        this.j.setRightText("视频教程");
        this.j.setTitleClickListener(new com.yunke.helper.ui.MessageDetectDieFansActivity$4(this));
        return;
    }

    private void d0()
    {
        String v1_6;
        String v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(this.g.getText().toString());
        v0_1.setFirstPhoto(this.b.isChecked());
        if ("从第1个微信好友开始群发".equals(this.e.getText().toString())) {
            v1_6 = 0;
        } else {
            v1_6 = (this.f - 1);
        }
        v0_1.setAddStartIndex(String.valueOf(v1_6));
        v0_1.setLabel(this.a.getText().toString());
        com.yunke.common.utils.b0.s("key_message_detection_dead_powder_cache", new com.google.gson.Gson().toJson(v0_1));
        String v1_17 = new StringBuilder();
        v1_17.append("检测死粉数据： ");
        v1_17.append(new com.google.gson.Gson().toJson(v0_1));
        com.yunke.util.j.c("wxz", v1_17.toString());
        return;
    }

    private static void e0(android.widget.EditText p2, String p3)
    {
        android.text.Editable v0 = p2.getText();
        int v1_0 = p2.getSelectionStart();
        if (v0 != null) {
            v0.insert(v1_0, p3);
        }
        p2.setSelection((v1_0 + p3.length()));
        return;
    }

    private void f0(android.widget.TextView p6)
    {
        android.text.style.ForegroundColorSpan v0_1 = new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#6FD8CB"));
        android.text.SpannableStringBuilder v1_1 = new android.text.SpannableStringBuilder(p6.getText().toString());
        v1_1.setSpan(v0_1, 2, p6.getText().toString().indexOf("个"), 34);
        p6.setText(v1_1);
        return;
    }

    private void g0()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!android.text.TextUtils.isEmpty(this.a.getText().toString())) {
            v4_1.addAll(java.util.Arrays.asList(this.a.getText().toString().split(",")));
        }
        new java.util.HashSet();
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.MessageDetectDieFansActivity$8(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.MessageDetectDieFansActivity$9(this)).show();
        return;
    }

    public static void h0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.MessageDetectDieFansActivity));
        return;
    }

    private void i0(java.util.List p9)
    {
        int v0_1 = this.a.getText().toString();
        String v3 = this.g.getText().toString();
        boolean v4 = this.b.isChecked();
        if (!this.c.isChecked()) {
            v0_1 = 0;
        }
        int v0_4;
        int v0_2 = this.f;
        if (v0_2 <= 0) {
            v0_4 = 0;
        } else {
            v0_4 = (v0_2 - 1);
        }
        if (com.yunke.helper.task.m4.a4(this, v3, v4, v0_1, v0_4, p9)) {
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "消息检测死粉");
        this.a = ((android.widget.TextView) this.findViewById(2131364846));
        this.j = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.m = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.b = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.c = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364739));
        this.g = ((android.widget.EditText) this.findViewById(2131363120));
        this.i = ((android.widget.RelativeLayout) this.findViewById(2131364354));
        this.d = ((android.widget.Button) this.findViewById(2131361952));
        this.k = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.l = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.e = ((android.widget.TextView) this.findViewById(2131364832));
        this.d.setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.b.setChecked(1);
        this.i.setVisibility(8);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.c0();
        this.b0(this);
        this.a0(this);
        this.n = ((com.lihang.ShadowLayout) this.findViewById(2131364618));
        this.o = ((com.lihang.ShadowLayout) this.findViewById(2131364616));
        this.p = ((com.lihang.ShadowLayout) this.findViewById(2131364621));
        this.q = ((android.widget.TextView) this.findViewById(2131365616));
        this.r = ((android.widget.TextView) this.findViewById(2131365503));
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.b5(this));
        this.c.setOnCheckedChangeListener(new com.yunke.helper.ui.c5(this));
        this.i.setOnClickListener(new com.yunke.helper.ui.MessageDetectDieFansActivity$1(this));
        this.g.addTextChangedListener(new com.yunke.helper.ui.MessageDetectDieFansActivity$2(this));
        this.Z();
        return;
    }

    public void onClick(android.view.View p4)
    {
        switch (p4.getId()) {
            case 2131361952:
                if (android.text.TextUtils.isEmpty(this.g.getText().toString().trim())) {
                    com.yunke.helper.util.f.a("请填写自定义检测信息");
                    return;
                } else {
                    this.d0();
                    this.i0(0);
                    return;
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次检测到第%s个好友", new Object[] {Integer.valueOf(this.f)}))).f(new com.yunke.helper.ui.MessageDetectDieFansActivity$7(this)).show();
                return;
            case 2131364616:
                if (!this.q.isSelected()) {
                    this.r.setSelected(1);
                    com.yunke.helper.ui.MessageDetectDieFansActivity.e0(this.g, "{特殊备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364618:
                if (!this.r.isSelected()) {
                    this.q.setSelected(1);
                    com.yunke.helper.ui.MessageDetectDieFansActivity.e0(this.g, "{备注}");
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364621:
                String v0_12 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).S(v0_12).F(this.p).e0(1).Z(1).S(v0_12).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(this, "", 1)).P();
                return;
            default:
                return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558608;
    }
}
