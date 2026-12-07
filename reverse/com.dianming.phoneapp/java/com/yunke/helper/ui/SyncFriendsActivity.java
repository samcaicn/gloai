package com.yunke.helper.ui;
public class SyncFriendsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private int a;
    private android.widget.TextView b;
    private int c;
    private com.yunke.view.TitlebarUI d;
    private com.yunke.helper.ui.navigation.AppBarUi e;
    private int f;

    public SyncFriendsActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi J(com.yunke.helper.ui.SyncFriendsActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic void K(com.yunke.helper.ui.SyncFriendsActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    private void L(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(78)).enqueue(new com.yunke.helper.ui.SyncFriendsActivity$1(this, p4));
        return;
    }

    private void M()
    {
        this.d.a(this, "客户同步");
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.d = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.M();
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558669;
    }
}
