package com.yunke.lib_call.window;
public final class NotificationWindow$countDownTimer$1 extends android.os.CountDownTimer {
    final synthetic com.yunke.lib_call.window.NotificationWindow this$0;

    public NotificationWindow$countDownTimer$1(com.yunke.lib_call.window.NotificationWindow p5)
    {
        this.this$0 = p5;
        super(9223372036854775807, 1000);
        return;
    }

    public void onFinish()
    {
        return;
    }

    public void onTick(long p1)
    {
        if (com.yunke.lib_call.window.NotificationWindow.access$getCountDown$p(this.this$0) < 0) {
            com.yunke.lib_call.window.NotificationWindow.access$close(this.this$0);
        }
        com.yunke.lib_call.window.NotificationWindow.access$setCountDown$p(this.this$0, (com.yunke.lib_call.window.NotificationWindow.access$getCountDown$p(this.this$0) - 1));
        return;
    }
}
