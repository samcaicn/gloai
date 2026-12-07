package com.yunke.helper.ui.wxWindows;
public final class HostingReminderActivity$initView$1 extends android.os.CountDownTimer {
    final synthetic com.yunke.helper.ui.wxWindows.HostingReminderActivity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    HostingReminderActivity$initView$1(com.yunke.helper.ui.wxWindows.HostingReminderActivity p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        this.a = p3;
        this.b = p4;
        super(10000, 1000);
        return;
    }

    public void onFinish()
    {
        com.yunke.helper.ui.wxWindows.HostingReminderActivity v0_4 = com.yunke.helper.ui.wxWindows.HostingReminderActivity.K(this.a);
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvTime.setText("倒计时结束");
        com.yunke.helper.ui.wxWindows.HostingReminderActivity.L(this.a);
        com.yunke.helper.ui.wxWindows.HostingReminderActivity v1_0 = this.a;
        com.yunke.common.net.entity.TaskEntity v2 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
        com.yunke.helper.ui.task.TaskDataUtils.a.R(v1_0, v2, 1);
        this.a.finish();
        return;
    }

    public void onTick(long p3)
    {
        String v3_2 = (p3 / ((long) 1000));
        android.widget.TextView v0_4 = com.yunke.helper.ui.wxWindows.HostingReminderActivity.K(this.a);
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvTime.setText(String.valueOf(v3_2));
        return;
    }
}
