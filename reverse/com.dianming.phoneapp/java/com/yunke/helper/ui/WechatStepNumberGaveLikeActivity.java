package com.yunke.helper.ui;
public class WechatStepNumberGaveLikeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.Button c;
    private com.kyleduo.switchbutton.SwitchButton d;
    private android.widget.TextView e;
    private android.widget.RelativeLayout f;
    private com.yunke.helper.ui.navigation.AppBarUi g;

    public WechatStepNumberGaveLikeActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "微信运动点赞", String.valueOf(52));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == 0) {
            p0.f.setVisibility(8);
            return;
        } else {
            p0.f.setVisibility(0);
            p0.S();
            return;
        }
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.RelativeLayout N(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic com.kyleduo.switchbutton.SwitchButton O(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p0)
    {
        return p0.e;
    }

    private void Q(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(52)).enqueue(new com.yunke.helper.ui.WechatStepNumberGaveLikeActivity$3(this, p4));
        return;
    }

    private void R()
    {
        this.a.a(this, "微信运动点赞");
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        this.a.setRightText("视频教程");
        this.a.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setTitleClickListener(new com.yunke.helper.ui.WechatStepNumberGaveLikeActivity$2(this));
        return;
    }

    private void S()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!android.text.TextUtils.isEmpty(this.e.getText().toString())) {
            v4_1.addAll(java.util.Arrays.asList(this.e.getText().toString().split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.WechatStepNumberGaveLikeActivity$4(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.WechatStepNumberGaveLikeActivity$5(this)).show();
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.b = ((android.widget.TextView) this.findViewById(2131362947));
        this.c = ((android.widget.Button) this.findViewById(2131361952));
        this.d = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.e = ((android.widget.TextView) this.findViewById(2131364846));
        android.view.View v0_13 = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.f = v0_13;
        v0_13.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363351).setOnClickListener(this);
        this.f.setVisibility(8);
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.g = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.R();
        this.Q(this);
        this.d.setOnCheckedChangeListener(new com.yunke.helper.ui.p8(this));
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.q8(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        switch (p3.getId()) {
            case 2131361952:
                boolean v3_9;
                boolean v3_7 = this.b.getText().toString().trim();
                if ((!android.text.TextUtils.isEmpty(v3_7)) && (!"不限制".equals(v3_7))) {
                    v3_9 = Integer.parseInt(v3_7);
                } else {
                    v3_9 = 0;
                }
                String v0_8;
                if (!this.d.isChecked()) {
                    v0_8 = "";
                } else {
                    v0_8 = this.e.getText().toString().trim();
                }
                if (!com.yunke.helper.task.m4.Z4(this, v3_9, v0_8)) {
                } else {
                    this.finish();
                }
                break;
            case 2131362947:
            case 2131363351:
            case 2131363928:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "设置步数下限", "步数下限设置").f(new com.yunke.helper.ui.WechatStepNumberGaveLikeActivity$1(this)).show();
                return;
            case 2131364540:
            case 2131364846:
                if (!this.d.isChecked()) {
                } else {
                    this.S();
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
        return 2131558702;
    }
}
