package com.yunke.login;
public class LoginStartActivity extends com.yunke.view.YunkeBaseActivity {

    public LoginStartActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.LoginStartActivity p1)
    {
        p1.getClass();
        com.yunke.login.l0.A().y(p1);
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void refresh()
    {
        new android.os.Handler().postDelayed(new com.yunke.login.n0(this), 2000);
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_login_start;
    }
}
