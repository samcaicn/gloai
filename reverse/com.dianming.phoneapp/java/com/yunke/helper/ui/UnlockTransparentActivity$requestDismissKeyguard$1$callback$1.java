package com.yunke.helper.ui;
public final class UnlockTransparentActivity$requestDismissKeyguard$1$callback$1 extends android.app.KeyguardManager$KeyguardDismissCallback {
    final synthetic com.yunke.helper.ui.UnlockTransparentActivity a;

    UnlockTransparentActivity$requestDismissKeyguard$1$callback$1(com.yunke.helper.ui.UnlockTransparentActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onDismissCancelled()
    {
        super.onDismissCancelled();
        com.yunke.util.j.a("UnlockTransparentActivity", "---KeyguardDismissCallback onDismissCancelled---");
        return;
    }

    public void onDismissError()
    {
        super.onDismissError();
        com.yunke.util.j.a("UnlockTransparentActivity", "---KeyguardDismissCallback onDismissError---");
        return;
    }

    public void onDismissSucceeded()
    {
        super.onDismissSucceeded();
        com.yunke.util.j.a("UnlockTransparentActivity", "---KeyguardDismissCallback onDismissSucceeded---");
        this.a.finish();
        return;
    }
}
