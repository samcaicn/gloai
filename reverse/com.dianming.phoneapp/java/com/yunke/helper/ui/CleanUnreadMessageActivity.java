package com.yunke.helper.ui;
public class CleanUnreadMessageActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private com.yunke.helper.ui.navigation.AppBarUi b;

    public CleanUnreadMessageActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi J(com.yunke.helper.ui.CleanUnreadMessageActivity p0)
    {
        return p0.b;
    }

    private void K(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(21)).enqueue(new com.yunke.helper.ui.CleanUnreadMessageActivity$1(this, p4));
        return;
    }

    private void L()
    {
        this.a.a(this, "清理未读消息");
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.findViewById(2131361952).setOnClickListener(this);
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.L();
        this.K(this);
        return;
    }

    public void onClick(android.view.View p2)
    {
        if ((p2.getId() == 2131361952) && (com.yunke.helper.task.m4.R2(this))) {
            this.finish();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558534;
    }
}
