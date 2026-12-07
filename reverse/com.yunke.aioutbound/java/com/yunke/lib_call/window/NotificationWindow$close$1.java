package com.yunke.lib_call.window;
public final class NotificationWindow$close$1 implements com.yunke.lib_common.animation.AnimationUtil$AnimationListener {
    final synthetic com.yunke.lib_call.window.NotificationWindow this$0;

    public NotificationWindow$close$1(com.yunke.lib_call.window.NotificationWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p1)
    {
        this.this$0.dismiss();
        return;
    }
}
