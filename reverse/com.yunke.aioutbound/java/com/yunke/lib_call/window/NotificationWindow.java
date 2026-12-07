package com.yunke.lib_call.window;
public final class NotificationWindow extends com.yunke.lib_call.window.BaseWindow {
    private int countDown;
    private final com.yunke.lib_call.window.NotificationWindow$countDownTimer$1 countDownTimer;
    private String pushTitle;
    private String taskId;
    private String taskName;

    public NotificationWindow(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.countDown = 4;
        super.countDownTimer = new com.yunke.lib_call.window.NotificationWindow$countDownTimer$1(super);
        return;
    }

    public static final synthetic void access$close(com.yunke.lib_call.window.NotificationWindow p0)
    {
        p0.close();
        return;
    }

    public static final synthetic int access$getCountDown$p(com.yunke.lib_call.window.NotificationWindow p0)
    {
        return p0.countDown;
    }

    public static final synthetic void access$setCountDown$p(com.yunke.lib_call.window.NotificationWindow p0, int p1)
    {
        p0.countDown = p1;
        return;
    }

    public static synthetic boolean c(com.yunke.lib_call.window.NotificationWindow p0, android.view.View p1)
    {
        return com.yunke.lib_call.window.NotificationWindow.setListener$lambda$1(p0, p1);
    }

    private final void close()
    {
        int v2_0;
        this.countDownTimer.cancel();
        com.yunke.lib_common.animation.AnimationUtil v0_2 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.module_call.databinding.WindowNotificationBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_2.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_top, new com.yunke.lib_call.window.NotificationWindow$close$1(this));
        return;
    }

    public static synthetic void d(com.yunke.lib_call.window.NotificationWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.NotificationWindow.setListener$lambda$0(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.NotificationWindow p3, android.view.View p4)
    {
        com.alibaba.android.arouter.facade.Postcard v4_0 = p3.taskId;
        if ((v4_0 == null) || ((kotlin.text.StringsKt.isBlank(v4_0)) || (kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "null")))) {
            v4_0 = 0;
        }
        if (v4_0 != null) {
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("通知栏点击");
            android.content.Context v0_4 = com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AITaskDetailActivity");
            android.os.Bundle v1_4 = new android.os.Bundle();
            v1_4.putString("taskId", v4_0);
            v1_4.putString("title", p3.taskName);
            v0_4.with(v1_4).navigation(p3.getContext());
            p3.close();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w(p3.getTAG(), "通知栏点不动，id为空啦");
            p3.close();
            return;
        }
    }

    private static final boolean setListener$lambda$1(com.yunke.lib_call.window.NotificationWindow p0, android.view.View p1)
    {
        p0.close();
        return 1;
    }

    public void initData()
    {
        android.content.Context v1 = this.getContext();
        v1.getClass();
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.notification(v1));
        return;
    }

    public void onDismiss()
    {
        this.countDownTimer.cancel();
        this.countDownTimer.onFinish();
        return;
    }

    public void onShow()
    {
        int v2_0;
        this.countDown = 4;
        com.yunke.lib_common.animation.AnimationUtil v0_2 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.module_call.databinding.WindowNotificationBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_2.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_in_from_up, 0);
        this.countDownTimer.start();
        return;
    }

    public final void setData(android.content.Intent p3)
    {
        int v1_1;
        String v0_0 = 0;
        if (p3 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p3.getStringExtra("taskId");
        }
        int v1_0;
        this.taskId = v1_1;
        if (p3 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p3.getStringExtra("name");
        }
        this.taskName = v1_0;
        if (p3 != null) {
            v0_0 = p3.getStringExtra("title");
        }
        this.pushTitle = v0_0;
        android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.WindowNotificationBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.tvContent;
            if (v3_3 != null) {
                v3_3.setText(this.pushTitle);
            }
        }
        return;
    }

    public void setListener()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.module_call.databinding.WindowNotificationBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = v0_4.contentLayout;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new t01(this, 13));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.module_call.databinding.WindowNotificationBinding) this.getMViewBinding());
        if (v0_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.contentLayout;
            if (v0_3 != null) {
                v0_3.setOnLongClickListener(new cu(this, 1));
            }
        }
        return;
    }
}
