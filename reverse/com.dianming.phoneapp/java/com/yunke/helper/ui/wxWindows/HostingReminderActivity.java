package com.yunke.helper.ui.wxWindows;
public final class HostingReminderActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private android.os.CountDownTimer a;
    private android.os.PowerManager$WakeLock b;
    private com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding c;

    static HostingReminderActivity()
    {
        return;
    }

    public HostingReminderActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.HostingReminderActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.HostingReminderActivity.N(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding K(com.yunke.helper.ui.wxWindows.HostingReminderActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void L(com.yunke.helper.ui.wxWindows.HostingReminderActivity p0)
    {
        p0.O();
        return;
    }

    private final void M()
    {
        android.os.PowerManager$WakeLock v0 = this.b;
        if (v0 != null) {
            v0.acquire();
        }
        return;
    }

    private static final void N(com.yunke.helper.ui.wxWindows.HostingReminderActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.task.TaskId v2_3 = p1.a;
        if (v2_3 != null) {
            v2_3.cancel();
        }
        com.yunke.helper.task.TaskId v2_4 = p1.c;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        v2_4.tvTime.setText("倒计时结束");
        void v1_1 = p1.O();
        com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
        v1_1.finish();
        return;
    }

    private final void O()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.release();
        }
        this.b = 0;
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.wxWindows.i v1_0;
        android.widget.Button v0_1 = this.getSystemService("power");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.os.PowerManager");
        android.widget.Button v0_9 = ((android.os.PowerManager) v0_1);
        com.yunke.helper.ui.wxWindows.i v1_6 = this.getIntent();
        String v2 = 0;
        if (v1_6 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_6.getStringExtra("entity");
        }
        if (android.text.TextUtils.isEmpty(v1_0)) {
            com.yunke.util.LogUtils.a.c("----数据空");
        }
        com.yunke.helper.ui.wxWindows.i v1_2 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v1_0, com.yunke.common.net.entity.TaskEntity));
        if (v1_2 == null) {
            com.yunke.util.LogUtils.a.c("----taskEntity == null");
        }
        this.b = v0_9.newWakeLock(26, "HostingReminderActivity");
        this.a = new com.yunke.helper.ui.wxWindows.HostingReminderActivity$initView$1(this, v1_2);
        this.M();
        android.widget.Button v0_5 = this.a;
        if (v0_5 != null) {
            v0_5.start();
        }
        android.widget.Button v0_6 = this.c;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.btn.setOnClickListener(new com.yunke.helper.ui.wxWindows.i(this));
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.O();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…HostingReminderActivity))");
        this.c = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
