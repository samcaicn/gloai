package com.yunke.yunxiaozhi.ui;
public final class AuthSessionNavigator {
    private static final String TAG = "会话路由";

    private AuthSessionNavigator()
    {
        return;
    }

    public static void navigateOnAuthExpired(android.app.Activity p5, String p6)
    {
        if ((p5 != null) && ((!p5.isFinishing()) && (!p5.isDestroyed()))) {
            String v1;
            boolean v0_6 = com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p5);
            if (!v0_6) {
                v1 = "";
            } else {
                v1 = com.yunke.yunxiaozhi.data.AuthStore.getToken(p5);
            }
            com.yunke.yunxiaozhi.data.AuthStore.clearPreservingEnvironment(p5, v0_6);
            boolean v0_0 = com.yunke.yunxiaozhi.ui.AuthSessionNavigator.resolveAuthExpiredTarget(v0_6);
            android.content.Intent v2_1 = new android.content.Intent(p5, v0_0);
            if (v0_0 != com.yunke.yunxiaozhi.ui.SplashActivity) {
                com.yunke.yunxiaozhi.common.XzLog.i("会话路由", "非工作机登录态失效，退回 LoginActivity");
                if (!android.text.TextUtils.isEmpty(p6)) {
                    com.yunke.yunxiaozhi.common.XzLog.toast(p5, p6);
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("会话路由", "工作机登录态失效，退回 SplashActivity 重拉工作台凭证");
                v2_1.putExtra("extra_from_sso_token_invalid", 1);
                v2_1.putExtra("extra_sso_rejected_token", v1);
            }
            v2_1.addFlags(268468224);
            p5.startActivity(v2_1);
            p5.finish();
        }
        return;
    }

    public static void navigateOnLogout(android.app.Activity p2)
    {
        if ((p2 != null) && ((!p2.isFinishing()) && (!p2.isDestroyed()))) {
            com.yunke.yunxiaozhi.data.AuthStore.clearPreservingEnvironment(p2, com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p2));
            com.yunke.yunxiaozhi.common.XzLog.i("会话路由", "退出登录，退回 LoginActivity");
            android.content.Intent v0_2 = new android.content.Intent(p2, com.yunke.yunxiaozhi.ui.LoginActivity);
            v0_2.addFlags(268468224);
            p2.startActivity(v0_2);
            p2.finish();
        }
        return;
    }

    public static Class resolveAuthExpiredTarget(boolean p0)
    {
        Class v0_1;
        if (p0 == null) {
            v0_1 = com.yunke.yunxiaozhi.ui.LoginActivity;
        } else {
            v0_1 = com.yunke.yunxiaozhi.ui.SplashActivity;
        }
        return v0_1;
    }
}
