package com.yunke.helper.ui;
public class AutoVerifyFriendApplySettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private android.widget.Button a;
    private android.widget.EditText b;
    private android.widget.EditText c;
    private android.widget.EditText d;
    private com.kyleduo.switchbutton.SwitchButton e;
    private com.kyleduo.switchbutton.SwitchButton f;
    private int g;
    private com.yunke.view.TitlebarUI h;
    private com.google.android.material.appbar.AppBarLayout i;
    private android.widget.RelativeLayout j;
    private com.yunke.helper.ui.navigation.AppBarUi k;

    public AutoVerifyFriendApplySettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p2, int p3, android.view.View p4)
    {
        p2.getClass();
        new com.yunke.helper.ui.SelectAddCountDialog(p2, "数量设置", 0).f(new com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity$1(p2, p3)).show();
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "验证消息", String.valueOf(30));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi L(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic com.yunke.view.TitlebarUI M(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic void N(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    private void O(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(30)).enqueue(new com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity$4(this, p4, p5));
        return;
    }

    private void P(android.app.Activity p3)
    {
        this.i.addOnOffsetChangedListener(new com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity$3(this, p3));
        return;
    }

    private void Q()
    {
        this.h.d();
        this.h.a(this, "验证消息");
        this.h.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.h.setLeftIvResId(2131232111);
        this.h.setRightText("视频教程");
        this.h.setTitleClickListener(new com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity$2(this));
        return;
    }

    public static void R(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity));
        return;
    }

    private void S()
    {
        if (com.yunke.helper.task.m4.B2(this, this.d.getText().toString(), this.b.getText().toString(), this.c.getText().toString(), this.e.isChecked(), this.g, this.f.isChecked())) {
            com.yunke.common.utils.b0.p("key_boolean_verify_firend_apply", this.e.isChecked());
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        this.e = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364741));
        int v0_40 = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364742));
        this.f = v0_40;
        v0_40.setChecked(0);
        this.a = ((android.widget.Button) this.findViewById(2131361952));
        this.i = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.j = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.h = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a.setOnClickListener(this);
        this.k = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        if (!com.yunke.common.utils.b0.b("key_boolean_verify_firend_apply", 1)) {
            this.e.setChecked(0);
        } else {
            this.e.setChecked(1);
        }
        this.b = ((android.widget.EditText) this.findViewById(2131363102));
        this.c = ((android.widget.EditText) this.findViewById(2131363077));
        this.d = ((android.widget.EditText) this.findViewById(2131363120));
        this.b.setText(com.yunke.common.utils.b0.h("key_auto_verify_friend_remark_prefix", ""));
        this.c.setText(com.yunke.common.utils.b0.h("key_auto_verify_friend_label_setting", ""));
        this.d.setText(com.yunke.common.utils.b0.h("key_auto_verify_friend_say_hello", ""));
        if (!com.yunke.common.utils.b0.b("key_auto_verify_friend_need_verify", 1)) {
            this.e.setChecked(0);
        } else {
            this.e.setChecked(1);
        }
        int v0_2;
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.y(this));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.Q();
        this.P(this);
        int v0_1 = com.yunke.util.FunctionalFrequencyUtil.a;
        android.view.View v1_2 = v0_1.o(this, com.yunke.common.utils.b0.d());
        if (!com.yunke.helper.o0.e()) {
            v0_2 = v0_1.o(this, "");
        } else {
            v0_2 = 2147483647;
        }
        android.view.View v1_3;
        if (!com.yunke.helper.o0.e()) {
            v1_3 = String.valueOf(v1_2);
        } else {
            v1_3 = "无限制";
        }
        android.view.View v1_5;
        this.O(this, v1_3);
        if (!com.yunke.helper.o0.e()) {
            v1_5 = v0_2;
        } else {
            v1_5 = 100;
        }
        this.g = v1_5;
        if (!com.yunke.helper.o0.e()) {
            ((android.widget.TextView) this.findViewById(2131365225)).setText(String.format("1-%s个", new Object[] {Integer.valueOf(v0_2)})));
        }
        this.findViewById(2131363928).setOnClickListener(new com.yunke.helper.ui.z(this, v0_2));
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() == 2131361952) {
            this.S();
            return;
        } else {
            return;
        }
    }

    protected void onPause()
    {
        super.onPause();
        com.yunke.common.utils.b0.s("key_auto_verify_friend_remark_prefix", this.b.getText().toString());
        com.yunke.common.utils.b0.s("key_auto_verify_friend_label_setting", this.c.getText().toString());
        com.yunke.common.utils.b0.s("key_auto_verify_friend_say_hello", this.d.getText().toString());
        com.yunke.common.utils.b0.p("key_auto_verify_friend_need_verify", this.e.isChecked());
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558508;
    }
}
