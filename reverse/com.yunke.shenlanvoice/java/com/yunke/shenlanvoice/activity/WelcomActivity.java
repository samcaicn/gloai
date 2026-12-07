package com.yunke.shenlanvoice.activity;
public class WelcomActivity extends com.yunke.shenlanvoice.activity.BaseImmActivity {

    public WelcomActivity()
    {
        return;
    }

    protected void initView()
    {
        super.initView();
        com.yunke.shenlanvoice.http.PhoneUtil.getInstance().grantRuntimePermission(this.getPackageName());
        com.yunke.shenlanvoice.http.PhoneUtil.getInstance().grantRuntimePermissionKeepAlive(this.getPackageName());
        this.startActivity(new android.content.Intent(this, com.yunke.shenlanvoice.activity.VoiceActivity));
        this.finish();
        return;
    }

    protected int setContentView()
    {
        return 2131427372;
    }
}
