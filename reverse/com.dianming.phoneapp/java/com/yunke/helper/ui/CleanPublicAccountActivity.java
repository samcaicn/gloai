package com.yunke.helper.ui;
public class CleanPublicAccountActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.EditText b;
    private com.yunke.helper.ui.navigation.AppBarUi c;

    public CleanPublicAccountActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CleanPublicAccountActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "清理公众号", String.valueOf(20));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.CleanPublicAccountActivity p0)
    {
        return p0.c;
    }

    private void L(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(20)).enqueue(new com.yunke.helper.ui.CleanPublicAccountActivity$2(this, p4));
        return;
    }

    private void M()
    {
        this.a.a(this, "清理公众号");
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        this.a.setRightText("视频教程");
        this.a.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setTitleClickListener(new com.yunke.helper.ui.CleanPublicAccountActivity$1(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.findViewById(2131361952).setOnClickListener(this);
        android.view.View v0_3 = ((android.widget.EditText) this.findViewById(2131363063));
        this.b = v0_3;
        v0_3.setHint("选填，设置不需要清理的公众号名称，多个用中文\"，\"隔开");
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.c = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.M();
        this.L(this);
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.d1(this));
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() == 2131361952) {
            boolean v2_4;
            if (android.text.TextUtils.isEmpty(this.b.getText().toString())) {
                v2_4 = new java.util.ArrayList();
            } else {
                v2_4 = java.util.Arrays.asList(this.b.getText().toString().split("，"));
            }
            if (com.yunke.helper.task.m4.T2(this, v2_4)) {
                this.finish();
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558533;
    }
}
