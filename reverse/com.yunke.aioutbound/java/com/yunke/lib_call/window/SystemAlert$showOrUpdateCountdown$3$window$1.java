package com.yunke.lib_call.window;
public final class SystemAlert$showOrUpdateCountdown$3$window$1 implements com.yunke.lib_call.window.MessageWindow$OnMessageListener {
    final synthetic kotlin.jvm.functions.Function0 $onCancel;
    final synthetic kotlin.jvm.functions.Function0 $onConfirm;

    public SystemAlert$showOrUpdateCountdown$3$window$1(kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2)
    {
        this.$onConfirm = p1;
        this.$onCancel = p2;
        return;
    }

    public void onConfirm()
    {
        com.yunke.lib_call.window.SystemAlert.access$setCountdown$p(0);
        com.yunke.lib_call.window.SystemAlert.access$setCountdownUserDismissed$p(1);
        this.$onConfirm.invoke();
        return;
    }

    public void onReset()
    {
        com.yunke.lib_call.window.SystemAlert.access$setCountdown$p(0);
        com.yunke.lib_call.window.SystemAlert.access$setCountdownUserDismissed$p(1);
        this.$onCancel.invoke();
        return;
    }
}
