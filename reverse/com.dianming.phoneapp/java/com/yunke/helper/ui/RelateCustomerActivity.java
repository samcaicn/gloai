package com.yunke.helper.ui;
public class RelateCustomerActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private int b;

    public RelateCustomerActivity()
    {
        return;
    }

    static bridge synthetic int J(com.yunke.helper.ui.RelateCustomerActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.RelateCustomerActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void L(com.yunke.helper.ui.RelateCustomerActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.findViewById(2131361952).setOnClickListener(this);
        this.a = ((android.widget.TextView) this.findViewById(2131364832));
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.a.setOnClickListener(this);
        android.widget.TextView v0_10 = com.yunke.common.utils.b0.e("key_cellphone_relate_wechat_start_count", 0);
        if (v0_10 > null) {
            android.widget.TextView v0_11 = (v0_10 + 1);
            this.b = v0_11;
            this.a.setText(String.format("从第%s个微信好友开始关联", new Object[] {Integer.valueOf(v0_11)})));
            this.a.setSelected(1);
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        switch (p3.getId()) {
            case 2131361952:
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.a0.n().o())) {
                    boolean v3_8;
                    boolean v3_7 = this.b;
                    if (v3_7) {
                        v3_8 = 0;
                    } else {
                        v3_8 = (v3_7 - 1);
                    }
                    if (!com.yunke.helper.task.m4.d4(this, v3_8)) {
                    } else {
                        this.finish();
                    }
                } else {
                    com.yunke.helper.util.g.S(this);
                    com.yunke.helper.task.m4.c4(this);
                    return;
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次关联到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_cellphone_relate_wechat_start_count", 1))}))).f(new com.yunke.helper.ui.RelateCustomerActivity$1(this)).show();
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
        return 2131558648;
    }
}
