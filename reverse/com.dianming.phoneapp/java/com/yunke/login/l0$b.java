package com.yunke.login;
public abstract class l0$b {

    public l0$b()
    {
        return;
    }

    public abstract boolean addImeiHeader();

    public abstract String getChannelCode();

    public void loginOk(android.app.Activity p1)
    {
        this.loginSuccess(p1);
        if (p1 != null) {
            com.yunke.common.utils.a.c(p1.getClass().getName());
        }
        return;
    }

    public abstract void loginSuccess(android.app.Activity p0);

    public android.content.Context provideContext()
    {
        return com.yunke.login.l0.w(com.yunke.login.l0.A());
    }

    public abstract String provideFlashLoginKey();

    public abstract android.graphics.drawable.Drawable provideLoginLogo();

    public abstract String provideLoginType();

    public abstract String providePrivacy();

    public abstract android.graphics.drawable.Drawable provideSlogaDrawable();

    public abstract android.graphics.drawable.Drawable provideUniverseBg();

    public abstract String provideUserAgreement();

    public void startCheckEntityActivity(android.app.Activity p5, java.util.List p6, String p7)
    {
        if (p5 != null) {
            android.content.Intent v0_1 = new android.content.Intent();
            v0_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.ui.login.ChooseIdentityActivity"));
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(p6));
            v0_1.putExtra("type", 1);
            v0_1.putExtra("userId", p7);
            p5.startActivity(v0_1);
        }
        return;
    }

    public void startChooseIdentity(android.app.Activity p5, String p6, String p7)
    {
        if (p5 != null) {
            android.content.Intent v0_1 = new android.content.Intent();
            v0_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.ui.login.ChooseIdentityActivity"));
            v0_1.putExtra("userId", p7);
            v0_1.putExtra("phone", p6);
            p5.startActivity(v0_1);
        }
        return;
    }

    public void startChooseIdentityActivity(android.app.Activity p5, java.util.List p6, String p7, String p8, String p9)
    {
        if (p5 != null) {
            android.content.Intent v0_1 = new android.content.Intent();
            v0_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.ui.login.ChooseIdentityActivity"));
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(p6));
            v0_1.putExtra("phone", p7);
            v0_1.putExtra("yCode", p8);
            v0_1.putExtra("password", p9);
            p5.startActivity(v0_1);
        }
        return;
    }
}
