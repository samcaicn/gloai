package com.yunke.helper.ui;
public class AutomaticCommentSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.EditText b;
    private android.widget.Button c;
    private android.widget.TextView d;
    private int e;
    private String f;
    private com.yunke.helper.ui.navigation.AppBarUi g;
    private int h;
    private com.kyleduo.switchbutton.SwitchButton i;

    public AutomaticCommentSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AutomaticCommentSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "评论", String.valueOf(19));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.AutomaticCommentSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.AutomaticCommentSettingActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic void M(com.yunke.helper.ui.AutomaticCommentSettingActivity p0, String p1)
    {
        p0.f = p1;
        return;
    }

    static bridge synthetic void N(com.yunke.helper.ui.AutomaticCommentSettingActivity p0, int p1)
    {
        p0.h = p1;
        return;
    }

    static bridge synthetic void O(com.yunke.helper.ui.AutomaticCommentSettingActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    private void P(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(19)).enqueue(new com.yunke.helper.ui.AutomaticCommentSettingActivity$3(this, p4));
        return;
    }

    private void Q()
    {
        this.a.a(this, "评论");
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        this.a.setRightText("视频教程");
        this.a.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setTitleClickListener(new com.yunke.helper.ui.AutomaticCommentSettingActivity$2(this));
        return;
    }

    public static void R(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.AutomaticCommentSettingActivity));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.b = ((android.widget.EditText) this.findViewById(2131363120));
        android.view.View v0_4 = ((android.widget.Button) this.findViewById(2131361952));
        this.c = v0_4;
        v0_4.setOnClickListener(this);
        this.d = ((android.widget.TextView) this.findViewById(2131364832));
        android.view.View v0_10 = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.i = v0_10;
        v0_10.setChecked(1);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.g = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.Q();
        this.P(this);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(19).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.AutomaticCommentSettingActivity$1(this));
        }
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.a0(this));
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        int v6_5 = this.e;
                        if (v6_5 != 1) {
                            if (v6_5 != 2) {
                                if (v6_5 != 0) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 19).show();
                                return;
                            }
                        }
                    }
                    if (android.text.TextUtils.isEmpty(this.b.getText())) {
                        com.yunke.helper.util.f.a("请输入评论内容");
                    } else {
                        int v6_15;
                        if ("不限制".equals(this.d.getText().toString())) {
                            v6_15 = -1;
                        } else {
                            v6_15 = Integer.parseInt(this.f);
                        }
                        if (!com.yunke.helper.task.m4.M3(this, v6_15, this.i.isChecked(), "2", this.b.getText().toString())) {
                        } else {
                            if ((!com.yunke.common.utils.b0.n()) && (this.e == 1)) {
                                com.yunke.helper.task.data.b0.b(19, this.h);
                            }
                            this.finish();
                            return;
                        }
                    }
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "评论数量", "设置评论数量").f(new com.yunke.helper.ui.AutomaticCommentSettingActivity$4(this)).show();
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
        return 2131558509;
    }
}
