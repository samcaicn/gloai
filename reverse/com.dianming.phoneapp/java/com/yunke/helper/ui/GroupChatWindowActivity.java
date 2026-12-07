package com.yunke.helper.ui;
public class GroupChatWindowActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.Button b;
    private com.yunke.helper.ui.navigation.AppBarUi c;

    public GroupChatWindowActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupChatWindowActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "聊天窗口转发", String.valueOf(68));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.GroupChatWindowActivity p0)
    {
        return p0.c;
    }

    private void L(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(68)).enqueue(new com.yunke.helper.ui.GroupChatWindowActivity$2(this, p4));
        return;
    }

    private void M()
    {
        this.a.a(this, "聊天窗口转发");
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        this.a.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        this.a.setRightText("视频教程");
        this.a.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setTitleClickListener(new com.yunke.helper.ui.GroupChatWindowActivity$1(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        android.view.View v0_1 = ((android.widget.Button) this.findViewById(2131361952));
        this.b = v0_1;
        v0_1.setOnClickListener(this);
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.c = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.M();
        this.L(this);
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.c4(this));
        return;
    }

    public void onClick(android.view.View p2)
    {
        if ((p2.getId() == 2131361952) && (com.yunke.helper.task.m4.L2(this))) {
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
        return 2131558528;
    }
}
