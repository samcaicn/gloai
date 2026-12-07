package com.yunke.guitask.service;
final class GuiTaskService$notificationManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.guitask.service.GuiTaskService this$0;

    public GuiTaskService$notificationManager$2(com.yunke.guitask.service.GuiTaskService p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final android.app.NotificationManager invoke()
    {
        android.app.NotificationManager v1_2 = this.this$0.getSystemService("notification");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((android.app.NotificationManager) v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
