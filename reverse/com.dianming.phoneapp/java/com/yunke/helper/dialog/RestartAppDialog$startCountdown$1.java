package com.yunke.helper.dialog;
public final class RestartAppDialog$startCountdown$1 extends android.os.CountDownTimer {
    final synthetic com.yunke.helper.dialog.RestartAppDialog a;

    RestartAppDialog$startCountdown$1(com.yunke.helper.dialog.RestartAppDialog p3, long p4)
    {
        this.a = p3;
        super(p4, 1000);
        return;
    }

    public void onFinish()
    {
        com.yunke.helper.dialog.RestartAppDialog v0_3 = com.yunke.helper.dialog.RestartAppDialog.W(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("countdownTextView");
            v0_3 = 0;
        }
        v0_3.setText("应用即将重启...");
        com.yunke.helper.dialog.RestartAppDialog v0_1 = com.yunke.helper.dialog.RestartAppDialog.X(this.a);
        if (v0_1 != null) {
            v0_1.invoke();
        }
        this.a.t();
        return;
    }

    public void onTick(long p4)
    {
        String v4_4 = ((p4 / ((long) 1000)) + 1);
        int v0_2 = com.yunke.helper.dialog.RestartAppDialog.W(this.a);
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("countdownTextView");
            v0_2 = 0;
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("应用将在 ");
        v1_1.append(v4_4);
        v1_1.append(" 秒后重启");
        v0_2.setText(v1_1.toString());
        return;
    }
}
