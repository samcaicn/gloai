package com.yunke.yunxiaozhi.ui;
public class SplashActivity extends androidx.appcompat.app.AppCompatActivity {
    private static final long DELAY_MS = 400;
    public static final String EXTRA_FROM_SSO_TOKEN_INVALID = "extra_from_sso_token_invalid";
    public static final String EXTRA_SSO_REJECTED_TOKEN = "extra_sso_rejected_token";
    private static final String TAG = "启动";

    public SplashActivity()
    {
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-SplashActivity(boolean p2, boolean p3, String p4)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            if (p2 != null) {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_token_invalid));
            }
            Class v0_1;
            if (p3 == null) {
                v0_1 = com.yunke.yunxiaozhi.ui.LoginActivity;
            } else {
                v0_1 = com.yunke.yunxiaozhi.ui.H5Activity;
            }
            android.content.Intent v2_2 = new android.content.Intent(this, v0_1);
            if ((p3 != null) && ("com.yunke.yunxiaozhi.TEST_SELECT".equals(p4))) {
                v2_2.setAction("com.yunke.yunxiaozhi.TEST_SELECT");
            }
            this.startActivity(v2_2);
            this.finish();
        }
        return;
    }

    synthetic void lambda$onCreate$1$com-yunke-yunxiaozhi-ui-SplashActivity(boolean p6, String p7, android.content.Intent p8)
    {
        String v1_0 = com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(this);
        String v2 = 0;
        try {
            int v3_0 = com.yunke.yunxiaozhi.sso.WorkbenchSso.fetchAndSave(this);
        } catch (int v3_1) {
            com.yunke.yunxiaozhi.common.XzLog.e("启动", "工作台登录数据读取异常，按失败处理", v3_1);
            com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(this);
            v3_0 = 0;
        }
        if ((v3_0 != 0) && ((p6 != 0) && ((!android.text.TextUtils.isEmpty(p7)) && (android.text.TextUtils.equals(p7, com.yunke.yunxiaozhi.data.AuthStore.getToken(this)))))) {
            com.yunke.yunxiaozhi.common.XzLog.i("启动", "工作台返回 token 与刚失效凭证一致，降级回登录页避免循环");
            com.yunke.yunxiaozhi.data.AuthStore.clearPreservingEnvironment(this, v1_0);
            v3_0 = 0;
        }
        int v4_2;
        android.os.Handler v7_3 = com.yunke.yunxiaozhi.data.AuthStore.isLoggedIn(this);
        if ((v3_0 == 0) && (v7_3 == null)) {
            v4_2 = 0;
        } else {
            v4_2 = 1;
        }
        if ((p6 != 0) && (v4_2 == 0)) {
            v2 = 1;
        }
        android.os.Handler v7_7;
        StringBuilder vtmp14 = new StringBuilder("工作台读取=").append(v3_0).append(" 本地登录态=").append(v7_3).append(" 当前地址=").append(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this)).append(" -> 跳转=");
        if (v4_2 == 0) {
            v7_7 = "LoginActivity";
        } else {
            v7_7 = "H5Activity";
        }
        int v6_11;
        com.yunke.yunxiaozhi.common.XzLog.i("启动", vtmp14.append(v7_7).toString());
        if (p8 == null) {
            v6_11 = 0;
        } else {
            v6_11 = p8.getAction();
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.yunxiaozhi.ui.SplashActivity$$ExternalSyntheticLambda0(this, v2, v4_2, v6_11), 400);
        return;
    }

    protected void onCreate(android.os.Bundle p5)
    {
        super.onCreate(p5);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_splash);
        String v5_3 = this.getIntent();
        int v0 = 0;
        if ((v5_3 != null) && (v5_3.getBooleanExtra("extra_from_sso_token_invalid", 0))) {
            v0 = 1;
        }
        int v1_0;
        if (v5_3 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v5_3.getStringExtra("extra_sso_rejected_token");
        }
        new Thread(new com.yunke.yunxiaozhi.ui.SplashActivity$$ExternalSyntheticLambda1(this, v0, v1_0, v5_3), "sso-fetch").start();
        return;
    }
}
