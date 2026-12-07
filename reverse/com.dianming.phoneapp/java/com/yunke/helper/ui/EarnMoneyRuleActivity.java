package com.yunke.helper.ui;
public class EarnMoneyRuleActivity extends com.yunke.view.YunkeBaseActivity {

    public EarnMoneyRuleActivity()
    {
        return;
    }

    public static void J(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.EarnMoneyRuleActivity));
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "规则说明");
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558547;
    }
}
