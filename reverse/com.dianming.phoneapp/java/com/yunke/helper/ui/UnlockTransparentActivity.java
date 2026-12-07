package com.yunke.helper.ui;
public final class UnlockTransparentActivity extends android.app.Activity {
    public static final int b = 8;
    private final kotlinx.coroutines.CoroutineScope a;

    static UnlockTransparentActivity()
    {
        return;
    }

    public UnlockTransparentActivity()
    {
        this.a = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain());
        return;
    }

    public static final synthetic Object a(com.yunke.helper.ui.UnlockTransparentActivity p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b(p1);
    }

    private final Object b(kotlin.coroutines.Continuation p4)
    {
        com.yunke.util.j.a("UnlockTransparentActivity", "---UnlockTransparentActivity 开始执行解锁---");
        try {
            com.yunke.util.j.a("UnlockTransparentActivity", "---UnlockTransparentActivity 解锁完成，准备关闭---");
            this.finish();
        } catch (kotlin.Unit v4_5) {
            com.yunke.util.LogUtils v0_3 = v4_5.getMessage();
            StringBuilder v1_0 = new StringBuilder();
            v1_0.append("---UnlockTransparentActivity 解锁异常--");
            v1_0.append(v0_3);
            com.yunke.util.j.d(v1_0.toString());
            kotlin.Unit v4_1 = v4_5.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("---UnlockTransparentActivity 解锁异常--");
            v1_2.append(v4_1);
            com.yunke.util.LogUtils.a.c(v1_2.toString());
            this.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void c()
    {
        if (android.os.Build$VERSION.SDK_INT >= 27) {
            String v1_1;
            String v1_8 = this.getSystemService("keyguard");
            if (!(v1_8 instanceof android.app.KeyguardManager)) {
                v1_1 = 0;
            } else {
                v1_1 = ((android.app.KeyguardManager) v1_8);
            }
            if (v1_1 != null) {
                String v2_4;
                v1_1.requestDismissKeyguard(this, new com.yunke.helper.ui.UnlockTransparentActivity$requestDismissKeyguard$1$callback$1(this));
                String v2_2 = v1_1.isKeyguardSecure();
                String v1_2 = v1_1.isKeyguardLocked();
                if (v2_2 == null) {
                    v2_4 = "设备未设置锁屏密码";
                } else {
                    v2_4 = "设备已设置锁屏密码";
                }
                String v1_3;
                com.yunke.util.j.a("UnlockTransparentActivity", v2_4);
                if (v1_2 == null) {
                    v1_3 = "界面未显示锁屏密码";
                } else {
                    v1_3 = "界面显示锁屏密码";
                }
                com.yunke.util.j.a("UnlockTransparentActivity", v1_3);
                return;
            }
        }
        return;
    }

    private final void d()
    {
        int v0_0 = this.getWindow();
        if (v0_0 != 0) {
            v0_0.addFlags(524288);
            if (android.os.Build$VERSION.SDK_INT >= 27) {
                v0_0.addFlags(4194304);
            }
            v0_0.addFlags(128);
            v0_0.setBackgroundDrawableResource(17170445);
        }
        this.setTheme(16973841);
        return;
    }

    protected void onCreate(android.os.Bundle p8)
    {
        super.onCreate(p8);
        com.yunke.util.j.a("UnlockTransparentActivity", "---UnlockTransparentActivity onCreate---");
        this.d();
        this.c();
        kotlinx.coroutines.BuildersKt.launch$default(this.a, 0, 0, new com.yunke.helper.ui.UnlockTransparentActivity$onCreate$1(this, 0), 3, 0);
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.util.j.a("UnlockTransparentActivity", "---UnlockTransparentActivity onDestroy---");
        return;
    }
}
